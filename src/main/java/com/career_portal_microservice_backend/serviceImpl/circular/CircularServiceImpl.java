package com.career_portal_microservice_backend.serviceImpl.circular;

import com.career_portal_microservice_backend.model.circular.*;
import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.user_details.UserDtls;
import com.career_portal_microservice_backend.repository.UserDtlsRepository;
import com.career_portal_microservice_backend.repository.circular.*;
import com.career_portal_microservice_backend.repository.employee.EmployeeBasicInformationRepository;
import com.career_portal_microservice_backend.service.circular.CircularService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CircularServiceImpl implements CircularService {

    private final CircularRepository circularRepository;
    private final String UPLOAD_DIR = "src/main/resources/static/uploads/circular/";
    private final CircularApplicationRepository circularApplicationRepository;
    private final UserDtlsRepository userDtlsRepository;
    private final EmployeeBasicInformationRepository employeeBasicInformationRepository;
    private final PositionRepository positionRepository;
    private final ExperienceCategoryLookupRepository expCategoryLookupRepository;
    private final PostLookupRepository postLookupRepository;

    public CircularServiceImpl(CircularRepository circularRepository, CircularApplicationRepository circularApplicationRepository, UserDtlsRepository userDtlsRepository, EmployeeBasicInformationRepository employeeBasicInformationRepository, PositionRepository positionRepository, ExperienceCategoryLookupRepository expCategoryLookupRepository, PostLookupRepository postLookupRepository) {
        this.circularRepository = circularRepository;
        this.circularApplicationRepository = circularApplicationRepository;
        this.userDtlsRepository = userDtlsRepository;
        this.employeeBasicInformationRepository = employeeBasicInformationRepository;
        this.positionRepository = positionRepository;
        this.expCategoryLookupRepository = expCategoryLookupRepository;
        this.postLookupRepository = postLookupRepository;
    }

    @Override
    public List<Circular> getAll() {
        return circularRepository.findAllByActiveStatus(1);
    }

    @Override
    public List<CircularApplication> getAllApplications() {
        return circularApplicationRepository.findAll();
    }

    @Override
    public Circular saveCircular(Circular circular, MultipartFile refDoc, MultipartFile circularPdf) throws IOException {

        String folderPath = UPLOAD_DIR;
        Files.createDirectories(Paths.get(folderPath));

        String refDocExt = getExtension(refDoc.getOriginalFilename());
        String circularPdfExt = getExtension(circularPdf.getOriginalFilename());

        String refDocFilename = circular.getCircularName().replaceAll("\\s+", "_") + "_" + circular.getCircularNumber() + "_ref." + refDocExt;
        String circularPdfFilename = circular.getCircularName().replaceAll("\\s+", "_") + "_" + circular.getCircularNumber() + "_main." + circularPdfExt;

        Path refDocPath = Paths.get(folderPath + refDocFilename);
        Path circularPdfPath = Paths.get(folderPath + circularPdfFilename);

        refDoc.transferTo(refDocPath);
        circularPdf.transferTo(circularPdfPath);

        circular.setRefDocPath("/uploads/circular/" + refDocFilename);
        circular.setCircularPdfPath("/uploads/circular/" + circularPdfFilename);
        circular.setActiveStatus(1);

        Circular savedCircular = circularRepository.save(circular);

        if (circular.getPositions() != null){
            for(Position position:circular.getPositions()){
                position.setCircular(savedCircular);
                positionRepository.save(position);
            }
        }

        return savedCircular;
    }

    @Override
    public Circular updateCircular(Long id, Circular circular, MultipartFile refDoc, MultipartFile circularPdf) throws IOException {
        Circular getCircular = circularRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Circular not found"));

        getCircular.setCircularName(circular.getCircularName());
        getCircular.setJobType(circular.getJobType());
        getCircular.setCircularNumber(circular.getCircularNumber());

        String folderPath = UPLOAD_DIR;
        Files.createDirectories(Paths.get(folderPath));

        if (refDoc != null && !refDoc.isEmpty()) {
            String refDocExt = getExtension(refDoc.getOriginalFilename());
            String refDocFilename = circular.getCircularName().replaceAll("\\s+", "_") + "_" + circular.getCircularNumber() + "_ref." + refDocExt;
            Path refDocPath = Paths.get(folderPath + refDocFilename);
            refDoc.transferTo(refDocPath);
            circular.setRefDocPath("/uploads/circular/" + refDocFilename);
        }

        if (circularPdf != null && !circularPdf.isEmpty()) {
            String circularPdfExt = getExtension(circularPdf.getOriginalFilename());
            String circularPdfFilename = circular.getCircularNumber().replaceAll("\\s+", "_") + "_" + circular.getCircularNumber() + "_main." + circularPdfExt;
            Path circularPdfPath = Paths.get(folderPath + circularPdfFilename);
            circularPdf.transferTo(circularPdfPath);
            circular.setCircularPdfPath("/uploads/circular/" + circularPdfFilename);
        }

        circularRepository.save(getCircular);



        if (circular.getPositions() != null){
            List<Position> positionsDB = getCircular.getPositions();
            List<Position> updatePosition = circular.getPositions();


            if (positionsDB.size() != updatePosition.size()){
                List<Position> toDelete = positionsDB.stream()
                        .filter(dbPos -> updatePosition.stream()
                                .noneMatch(upPos -> upPos.getPostName().equals(dbPos.getPostName()))) // compare by unique field
                        .collect(Collectors.toList());

                toDelete.forEach(pos -> positionRepository.delete(pos));
                positionsDB.removeAll(toDelete);
            }


            if (positionsDB.size() == updatePosition.size()){
                for (int i =0; i < positionsDB.size(); i++){
                    positionsDB.get(i).setPostName(updatePosition.get(i).getPostName());
                    positionsDB.get(i).setNumberOfPost(updatePosition.get(i).getNumberOfPost());
                    positionsDB.get(i).setExperienceCategory(updatePosition.get(i).getExperienceCategory());
                    positionsDB.get(i).setNumberOfExperience(updatePosition.get(i).getNumberOfExperience());
                    positionsDB.get(i).setCircular(getCircular);
                    positionRepository.save(positionsDB.get(i));
                }
            }
        }

        return getCircular;
    }

    @Override
    public void deleteCircular(Long id) {
            Circular circular = circularRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Circular not found"));
            circular.setActiveStatus(0);
            circularRepository.save(circular);
    }


    @Override
    public String applyToCircular(String circularNumber, Integer careerId) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Optional<UserDtls> userOpt = userDtlsRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            return "User not found. Please login.";
        }

        UserDtls user = userOpt.get();
        if (!user.isProfileFilled()) {
            return "Please complete your profile before applying.";
        }

        boolean alreadyApplied = circularApplicationRepository.existsByCircularNumberAndCareerId(circularNumber, careerId);
        if (alreadyApplied) {
            return "Already applied";
        }

        //circular number diye circular khujlam
        Optional<Circular> circularOpt = circularRepository.findByCircularNumberIgnoreCase(circularNumber);
        if (circularOpt.isEmpty()) {
            return "Invalid circular number.";
        }
        Circular circular = circularOpt.get();
        String jobType = circular.getJobType();

        CircularApplication application = new CircularApplication();
        application.setCircularNumber(circularNumber);
        application.setCareerId(careerId);
        application.setJobType(jobType);
        circularApplicationRepository.save(application);

        EmployeeBasicInformation careerEmp = employeeBasicInformationRepository.findByCareerId(careerId);
        careerEmp.setJobType(jobType);
        employeeBasicInformationRepository.save(careerEmp);

        return "Applied successfully";
    }

    @Override
    public List<PostLookup> postLookups() {
        return postLookupRepository.findAll();
    }

    @Override
    public List<ExperienceCategoryLookup> experienceCategoryLookups() {
        return expCategoryLookupRepository.findAll();
    }


    private String getExtension(String filename) {
        return filename.substring(filename.lastIndexOf('.') + 1);
    }


//    @Override
//    public void saveCircular(Circular circular) {
//        circularRepository.save(circular);
//    }
//
//    @Override
//    public List<Circular> getAllCirculars() {
//        return circularRepository.findAll();
//    }
//
//
//    @Override
//    public Circular getCircularById(Long id) {
//        return circularRepository.findById(id).orElse(null);
//    }
//
//    @Override
//    public void deleteCircular(Long id) {
//        circularRepository.deleteById(id);
//    }

}