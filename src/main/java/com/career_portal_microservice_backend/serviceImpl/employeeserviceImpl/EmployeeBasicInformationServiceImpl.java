package com.career_portal_microservice_backend.serviceImpl.employeeserviceImpl;

import com.career_portal_microservice_backend.dto.employeedto.AddressDto;
import com.career_portal_microservice_backend.dto.employeedto.ContactInformationDto;
import com.career_portal_microservice_backend.dto.employeedto.EducationDto;
import com.career_portal_microservice_backend.dto.employeedto.EmployeeBasicInformationDto;
import com.career_portal_microservice_backend.dto.experiencedto.PreviousExperienceDto;
import com.career_portal_microservice_backend.dto.familydto.FamilyDto;
import com.career_portal_microservice_backend.dto.medicaldto.MedicalDto;
import com.career_portal_microservice_backend.dto.policeclearancedto.PoliceClearanceDto;
import com.career_portal_microservice_backend.model.education.Education;
import com.career_portal_microservice_backend.model.employee.Address;
import com.career_portal_microservice_backend.model.employee.ContactInformation;
import com.career_portal_microservice_backend.model.employee.EmployeeBasicInformation;
import com.career_portal_microservice_backend.model.experience.PreviousExperience;
import com.career_portal_microservice_backend.model.family.Family;
import com.career_portal_microservice_backend.model.medical.Medical;
import com.career_portal_microservice_backend.model.policeclearance.PoliceClearance;
import com.career_portal_microservice_backend.model.user_details.UserDtls;
import com.career_portal_microservice_backend.repository.UserDtlsRepository;
import com.career_portal_microservice_backend.repository.education.EducationRepository;
import com.career_portal_microservice_backend.repository.employee.AddressRepository;
import com.career_portal_microservice_backend.repository.employee.ContactInformationRepository;
import com.career_portal_microservice_backend.repository.employee.EmployeeBasicInformationRepository;
import com.career_portal_microservice_backend.repository.experience.PreviousExperienceRepository;
import com.career_portal_microservice_backend.repository.family.FamilyInformationRepository;
import com.career_portal_microservice_backend.repository.medical.MedicalInformationRepository;
import com.career_portal_microservice_backend.repository.policeclearance.PoliceClearenceRepository;
import com.career_portal_microservice_backend.service.employeeservice.EmployeeBasicInformationService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class EmployeeBasicInformationServiceImpl implements EmployeeBasicInformationService {

    private static final String UPLOAD_DIR_emp_photo = "src/main/resources/static/uploads/emp_photo/";
    private static final String UPLOAD_DIR_edu_docs = "src/main/resources/static/uploads/edu_docs/";
    private static final String UPLOAD_DIR_exp_docs = "src/main/resources/static/uploads/exp_docs/";

    private final ModelMapper modelMapper;
    private final EmployeeBasicInformationRepository employeeRepo;
    private final ContactInformationRepository contactInformationRepo;
    private final EducationRepository educationRepo;
    private final PreviousExperienceRepository experienceRepo;
    private final AddressRepository addressRepo;
    private final FamilyInformationRepository familyInformationRepository;
    private final PoliceClearenceRepository policeClearenceRepository;
    private final MedicalInformationRepository medicalInformationRepository;
    private final UserDtlsRepository userDtlsRepository;

    public EmployeeBasicInformationServiceImpl(ModelMapper modelMapper, EmployeeBasicInformationRepository employeeRepo, ContactInformationRepository contactInformationRepo, EducationRepository educationRepo, PreviousExperienceRepository experienceRepo, AddressRepository addressRepo, FamilyInformationRepository familyInformationRepository, PoliceClearenceRepository policeClearenceRepository, MedicalInformationRepository medicalInformationRepository, UserDtlsRepository userDtlsRepository) {
        this.modelMapper = modelMapper;
        this.employeeRepo = employeeRepo;
        this.contactInformationRepo = contactInformationRepo;
        this.educationRepo = educationRepo;
        this.experienceRepo = experienceRepo;
        this.addressRepo = addressRepo;
        this.familyInformationRepository = familyInformationRepository;
        this.policeClearenceRepository = policeClearenceRepository;
        this.medicalInformationRepository = medicalInformationRepository;
        this.userDtlsRepository = userDtlsRepository;
    }


    @Override
    public List<EmployeeBasicInformationDto> getAllEmployeesWithDetails() {
        List<EmployeeBasicInformation> all = employeeRepo.findAll();
        List<EmployeeBasicInformationDto> dtos = new ArrayList<>();

        for (EmployeeBasicInformation employee : all) {
            EmployeeBasicInformationDto dto = new EmployeeBasicInformationDto();

            dto.setPhotoUrl(employee.getPhotoUrl());
            dto.setFirstName(employee.getFirstName());
            dto.setLastName(employee.getLastName());
            dto.setFamilyName(employee.getFamilyName());
            dto.setFathersName(employee.getFathersName());
            dto.setMothersName(employee.getMothersName());
            dto.setDob(employee.getDob());
            dto.setReligion(employee.getReligion());
            dto.setGender(employee.getGender());
            dto.setBloodGroup(employee.getBloodGroup());
            dto.setNationality(employee.getNationality());
            dto.setMaritalStatus(employee.getMaritalStatus());
            dto.setJobType(employee.getJobType());
            dto.setDesignation(employee.getDesignation());
            dto.setCareerId(employee.getCareerId());
            dto.setCreatedOrUpdatedOn(employee.getCreatedOrUpdatedOn());
            dto.setCreatedOrUpdatedBy(employee.getCreatedOrUpdatedBy());
            dto.setActiveStatus(employee.getActiveStatus());
            dto.setDeactivatedOn(employee.getDeactivatedOn());
            dto.setDeactivatedBy(employee.getDeactivatedBy());

            // Contact Mapping
            List<ContactInformationDto> contactDtos = new ArrayList<>();
            for (ContactInformation contact : employee.getContactInformationList()) {
                ContactInformationDto c = new ContactInformationDto();
                c.setId(contact.getId());
                c.setIdType(contact.getIdType());
                c.setRefId(contact.getRefId());
                c.setIssDate(contact.getIssDate());
                c.setIssCountry(contact.getIssCountry());
                c.setIssPlace(contact.getIssPlace());
                c.setExpDate(contact.getExpDate());
                c.setEmail(contact.getEmail());
                c.setBusnEmail(contact.getBusnEmail());
                c.setPhNum(contact.getPhNum());
                c.setAltphNum(contact.getAltphNum());
                c.setSmediaLink(contact.getSmediaLink());
                c.setRefDocs(contact.getRefDocs());
                if (contact.getRefDocs() != null) {
                    c.setRefDocsBase64(Base64.getEncoder().encodeToString(contact.getRefDocs()));
                }
                contactDtos.add(c);
            }
            dto.setContactInformationList(contactDtos);

            // Education Mapping
            List<EducationDto> educationDtos = new ArrayList<>();
            for (Education education : employee.getEducationList()) {
                EducationDto e = new EducationDto();
                e.setId(education.getId());
                e.setLevelOfEducation(education.getLevelOfEducation());
                e.setExamDegreeTitle(education.getExamDegreeTitle());
                e.setBoardUniversity(education.getBoardUniversity());
                e.setDocumentPath(education.getDocumentPath());
                e.setSchoolCollege(education.getSchoolCollege());
                e.setPassingYear(education.getPassingYear());
                e.setGroupName(education.getGroupName());
                e.setResultType(education.getResultType());
                e.setMarks(education.getMarks());
                e.setDivision(education.getDivision());
                e.setGpa(education.getGpa());
                e.setCgpa(education.getCgpa());
                e.setRollNo(education.getRollNo());
                e.setRegNo(education.getRegNo());
                educationDtos.add(e);
            }
            dto.setEducationList(educationDtos);

            // Experience Mapping
            List<PreviousExperienceDto> experienceDtos = new ArrayList<>();
            for (PreviousExperience exp : employee.getPreviousExperienceList()) {
                PreviousExperienceDto p = new PreviousExperienceDto();
                p.setId(exp.getId());
                p.setCompanyName(exp.getCompanyName());
                p.setCompanyBusiness(exp.getCompanyBusiness());
                p.setCompanyBusiness2(exp.getCompanyBusiness2());
                p.setAreaDivision(exp.getAreaDivision());
                p.setAreaDivision2(exp.getAreaDivision2());
                p.setDeptFunction(exp.getDeptFunction());
                p.setBranchLocation(exp.getBranchLocation());
                p.setAreaExpertise(exp.getAreaExpertise());
                p.setDesignation(exp.getDesignation());
                p.setJobResponsibilities(exp.getJobResponsibilities());
                p.setStartDate(exp.getStartDate());
                p.setEndDate(exp.getEndDate());
                p.setDocumentPath(exp.getDocumentPath());
                experienceDtos.add(p);
            }
            dto.setPreviousExperienceList(experienceDtos);

            // Address Mapping
            List<AddressDto> addressDtos = new ArrayList<>();
            for (Address address : employee.getAddressList()) {
                AddressDto a = new AddressDto();
                a.setId(address.getId());
                a.setPrmVill(address.getPrmVill());
                a.setPrmAddr(address.getPrmAddr());
                a.setPrmDist(address.getPrmDist());
                a.setPrmPS(address.getPrmPS());
                a.setPrmPO(address.getPrmPO());
                a.setPrmDiv(address.getPrmDiv());


                a.setPrsVill(address.getPrsVill());
                a.setPrsAddr(address.getPrsAddr());
                a.setPrsDist(address.getPrsDist());
                a.setPrsPS(address.getPrsPS());
                a.setPrsPO(address.getPrsPO());
                a.setPrsDiv(address.getPrsDiv());


                a.setConVill(address.getConVill());
                a.setConAddr(address.getConAddr());
                a.setConDist(address.getConDist());
                a.setConPS(address.getConPS());
                a.setConPO(address.getConPO());
                a.setConDiv(address.getConDiv());
                addressDtos.add(a);
            }
            dto.setAddressList(addressDtos);

            dtos.add(dto);
        }

        return dtos;
    }



    @Override
    public EmployeeBasicInformationDto getLoggedInUserEmployeeInfo(String username) {
        UserDtls user = userDtlsRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        EmployeeBasicInformation employee = user.getEmployeeBasicInformation();
        if (employee == null) {
            throw new RuntimeException("Employee information not linked to user");
        }

        // EmployeeBasicInformationDto manually create
        EmployeeBasicInformationDto dto = new EmployeeBasicInformationDto();
//    dto.setId(employee.getId());
        dto.setPhotoUrl(employee.getPhotoUrl());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setFamilyName(employee.getFamilyName());
        dto.setFathersName(employee.getFathersName());
        dto.setMothersName(employee.getMothersName());
        dto.setDob(employee.getDob());
        dto.setReligion(employee.getReligion());
        dto.setGender(employee.getGender());
        dto.setBloodGroup(employee.getBloodGroup());
        dto.setNationality(employee.getNationality());
        dto.setMaritalStatus(employee.getMaritalStatus());
        dto.setJobType(employee.getJobType());
        dto.setDesignation(employee.getDesignation());
        dto.setCareerId(employee.getCareerId());
        dto.setCreatedOrUpdatedOn(employee.getCreatedOrUpdatedOn());
        dto.setCreatedOrUpdatedBy(employee.getCreatedOrUpdatedBy());
        dto.setActiveStatus(employee.getActiveStatus());
        dto.setDeactivatedOn(employee.getDeactivatedOn());
        dto.setDeactivatedBy(employee.getDeactivatedBy());

        // Manual list mapping (no ModelMapper to avoid cyclic issues)

        // Contact
        List<ContactInformationDto> contactDtos = new ArrayList<>();
        for (ContactInformation contact : employee.getContactInformationList()) {
            ContactInformationDto c = new ContactInformationDto();
            c.setId(contact.getId());
            c.setIdType(contact.getIdType());
            c.setRefId(contact.getRefId());
            c.setIssDate(contact.getIssDate());
            c.setIssCountry(contact.getIssCountry());
            c.setIssPlace(contact.getIssPlace());
            c.setExpDate(contact.getExpDate());
            c.setEmail(contact.getEmail());
            c.setBusnEmail(contact.getBusnEmail());
            c.setPhNum(contact.getPhNum());
            c.setAltphNum(contact.getAltphNum());
            c.setSmediaLink(contact.getSmediaLink());

            c.setRefDocs(contact.getRefDocs());
            // Optional: If you want to convert byte[] to Base64 string:
            if (contact.getRefDocs() != null) {
                c.setRefDocsBase64(Base64.getEncoder().encodeToString(contact.getRefDocs()));
            }
            contactDtos.add(c);
        }
        dto.setContactInformationList(contactDtos);

        // Education
        List<EducationDto> educationDtos = new ArrayList<>();
        for (Education education : employee.getEducationList()) {
            EducationDto e = new EducationDto();
            e.setId(education.getId());
            e.setLevelOfEducation(education.getLevelOfEducation());
            e.setExamDegreeTitle(education.getExamDegreeTitle());
            e.setBoardUniversity(education.getBoardUniversity());
            e.setDocumentPath(education.getDocumentPath());
            e.setSchoolCollege(education.getSchoolCollege());
            e.setPassingYear(education.getPassingYear());
            e.setGroupName(education.getGroupName());
            e.setResultType(education.getResultType());
            e.setMarks(education.getMarks());
            e.setDivision(education.getDivision());
            e.setGpa(education.getGpa());
            e.setCgpa(education.getCgpa());
            e.setRollNo(education.getRollNo());
            e.setRegNo(education.getRegNo());

            // uploadEducationFile transient, so don't set it here

            educationDtos.add(e);
        }
        dto.setEducationList(educationDtos);

        // Previous Experience
        List<PreviousExperienceDto> experienceDtos = new ArrayList<>();
        for (PreviousExperience exp : employee.getPreviousExperienceList()) {
            PreviousExperienceDto p = new PreviousExperienceDto();
            p.setId(exp.getId());
            p.setCompanyName(exp.getCompanyName());
            p.setCompanyBusiness(exp.getCompanyBusiness());
            p.setCompanyBusiness2(exp.getCompanyBusiness2());
            p.setAreaDivision(exp.getAreaDivision());
            p.setAreaDivision2(exp.getAreaDivision2());
            p.setDeptFunction(exp.getDeptFunction());
            p.setBranchLocation(exp.getBranchLocation());
            p.setAreaExpertise(exp.getAreaExpertise());
            p.setDesignation(exp.getDesignation());
            p.setJobResponsibilities(exp.getJobResponsibilities());
            p.setStartDate(exp.getStartDate());
            p.setEndDate(exp.getEndDate());
            p.setDocumentPath(exp.getDocumentPath());

            experienceDtos.add(p);
        }
        dto.setPreviousExperienceList(experienceDtos);

        // Address
        List<AddressDto> addressDtos = new ArrayList<>();
        for (Address address : employee.getAddressList()) {
            AddressDto a = new AddressDto();
            a.setId(address.getId());
            a.setPrmVill(address.getPrmVill());
            a.setPrmAddr(address.getPrmAddr());
            a.setPrmDist(address.getPrmDist());
            a.setPrmPS(address.getPrmPS());
            a.setPrmPO(address.getPrmPO());
            a.setPrmDiv(address.getPrmDiv());


            a.setPrsVill(address.getPrsVill());
            a.setPrsAddr(address.getPrsAddr());
            a.setPrsDist(address.getPrsDist());
            a.setPrsPS(address.getPrsPS());
            a.setPrsPO(address.getPrsPO());
            a.setPrsDiv(address.getPrsDiv());


            a.setConVill(address.getConVill());
            a.setConAddr(address.getConAddr());
            a.setConDist(address.getConDist());
            a.setConPS(address.getConPS());
            a.setConPO(address.getConPO());
            a.setConDiv(address.getConDiv());


            addressDtos.add(a);
        }
        dto.setAddressList(addressDtos);

        return dto;
    }


    @Override
    @Transactional
    public void saveEmployeeBasicInformationDto(EmployeeBasicInformationDto employeeDto,
                                                MultipartFile photo,
                                                MultipartFile contactInformationRefDocs,
                                                List<MultipartFile> uploadEducationDocuments,
                                                List<MultipartFile> uploadExperienceDocuments) {
        try {

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();
            UserDtls user = userDtlsRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));


            // 1. create EmployeeBasicInformation object and map dto through model mapper
            EmployeeBasicInformation employee = modelMapper.map(employeeDto, EmployeeBasicInformation.class);


            // Generate new unique Integer ID

            // Get the highest employee ID from the database
            Integer maxId = employeeRepo.findMaxCareerId(); // may return null if no employee exists
            // If no employee exists, start from 101; otherwise, add 1 to the highest ID
            Integer newId = (maxId != null) ? maxId + 1 : 101; // start from 101 if null
            employee.setCareerId(newId); // Set the generated ID


            if (photo != null && !photo.isEmpty()) { // Save photo if exists
                String path = saveEmpFileToStaticFolder(photo, employee.getCareerId() + "_emp_" + System.currentTimeMillis());
                employee.setPhotoUrl(path);
            }

            // setting default data of employee
            employee.setCreatedOrUpdatedBy("Developer");
            employee.setCreatedOrUpdatedOn(LocalDateTime.now());
            employee.setDeactivatedBy("Developer"); // need to pass session user
            employee.setDeactivatedOn(LocalDateTime.now());
            employee.setActiveStatus(1);

            //apatoto job type, rank and initial basic null set kortechi pore amra final selection e add ore dibo
            employee.setJobType("");
            employee.setRank("");
            employee.setInitialBasic("");

            /*at first setting the related entity null because we will add relation with employee id
             * because of cascade when we save employee it creates a row without employee id, to prevent this we set null at the beggining and then
             * set manually below*/
            employee.setContactInformationList(null);
            employee.setEducationList(null);
            employee.setPreviousExperienceList(null);
            employee.setAddressList(null);

            // Save employee with the generated ID
            EmployeeBasicInformation savedEmployee = employeeRepo.save(employee);

            // Now process all related entities like contact, education, experience, address, family, clearances etc

            if (employeeDto.getContactInformationList() != null && !employeeDto.getContactInformationList().isEmpty()) {
                ContactInformationDto contact = employeeDto.getContactInformationList().get(0);
                if (contactInformationRefDocs != null && !contactInformationRefDocs.isEmpty()) {
                    contact.setRefDocs(contactInformationRefDocs.getBytes());
                }
            }

            // Data table : contact_information, education, previous_experience, family_information, police_clearance, medical_information, address
            processContactInformation(savedEmployee, employeeDto.getContactInformationList());
            processEducation(savedEmployee, employeeDto.getEducationList(), uploadEducationDocuments);
            processExperience(savedEmployee, employeeDto.getPreviousExperienceList(), uploadExperienceDocuments);
            processFamilyInformation(savedEmployee, employeeDto.getFamilyList());
            processPoliceClearance(savedEmployee, employeeDto.getPoliceClearanceList());
            processMedicalClearance(savedEmployee, employeeDto.getMedicalList());
            processAddress(savedEmployee, employeeDto.getAddressList());

            user.setEmployeeBasicInformation(savedEmployee); // important line!
            user.setProfileFilled(true);
            userDtlsRepository.save(user); // update user with employee relation

        } catch (IOException e) {
            throw new RuntimeException("Failed to save employee data", e);
        }
    }

    // Update method inside EmployeeBasicInformationServiceImpl
    @Override
    @Transactional
    public void updateEmployeeBasicInformationDto(EmployeeBasicInformationDto employeeDto,
                                                  MultipartFile photo,
                                                  MultipartFile contactInformationRefDocs,
                                                  List<MultipartFile> uploadEducationDocuments,
                                                  List<MultipartFile> uploadExperienceDocuments) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            UserDtls user = userDtlsRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            EmployeeBasicInformation employee = user.getEmployeeBasicInformation();
            if (employee == null) {
                throw new RuntimeException("Employee data not found for update");
            }

            // Map basic fields only (excluding lists)
            employee.setFirstName(employeeDto.getFirstName());
            employee.setLastName(employeeDto.getLastName());
            employee.setFamilyName(employeeDto.getFamilyName());
            employee.setFathersName(employeeDto.getFathersName());
            employee.setMothersName(employeeDto.getMothersName());
            employee.setDob(employeeDto.getDob());
            employee.setReligion(employeeDto.getReligion());
            employee.setGender(employeeDto.getGender());
            employee.setBloodGroup(employeeDto.getBloodGroup());
            employee.setNationality(employeeDto.getNationality());
            employee.setMaritalStatus(employeeDto.getMaritalStatus());
//            employee.setJobType(employeeDto.getJobType());
            employee.setDesignation(employeeDto.getDesignation());

            //apatoto job type, rank and initial basic null set kortechi pore amra final selection e add ore dibo
            employee.setJobType("");
            employee.setRank("");
            employee.setInitialBasic("");

            // Update timestamp
            employee.setCreatedOrUpdatedBy("Developer");
            employee.setCreatedOrUpdatedOn(LocalDateTime.now());

            if (photo != null && !photo.isEmpty()) {
                String path = saveEmpFileToStaticFolder(photo, employee.getCareerId() + "_emp_updated_" + System.currentTimeMillis());
                employee.setPhotoUrl(path);
            }

            // Save updated basic info
            employeeRepo.save(employee);

            // Set file if uploaded for contact
            if (employeeDto.getContactInformationList() != null && !employeeDto.getContactInformationList().isEmpty()) {
                ContactInformationDto contact = employeeDto.getContactInformationList().get(0);
                if (contactInformationRefDocs != null && !contactInformationRefDocs.isEmpty()) {
                    contact.setRefDocs(contactInformationRefDocs.getBytes());
                }
            }

            // Append new data only (old data kept as-is)
            processContactInformation(employee, employeeDto.getContactInformationList());
            processEducation(employee, employeeDto.getEducationList(), uploadEducationDocuments);
            processExperience(employee, employeeDto.getPreviousExperienceList(), uploadExperienceDocuments);
            processAddress(employee, employeeDto.getAddressList());

            // Done
            employeeRepo.save(employee);

        } catch (IOException e) {
            throw new RuntimeException("Failed to update employee data", e);
        }
    }



    // Save Contact Information records with optional document uploads
    private void processContactInformation(EmployeeBasicInformation employee, List<ContactInformationDto> contactList) {
        // If the contact list is null, exit the method (nothing to process)
        if (contactList == null) return;

        // Loop through each contact information DTO in the list
        for (ContactInformationDto contactInformationDto : contactList) {
            // Convert the DTO to the ContactInformation entity using ModelMapper
            ContactInformation contact = modelMapper.map(contactInformationDto, ContactInformation.class);

            // Set the associated employee for this contact
            contact.setContactActiveStatus(1);
            contact.setEmployeeBasicInformation(employee);

            // Save the contact information to the database
            contactInformationRepo.save(contact);
        }
    }

    // Save education records with optional document uploads
    private void processEducation(EmployeeBasicInformation employee, List<EducationDto> educationList, List<MultipartFile> documents) throws IOException {
        if (educationList == null) return;

        int count = 0;
        for (EducationDto dto : educationList) {
            // Convert DTO to entity
            Education education = modelMapper.map(dto, Education.class);
            education.setEduActiveStatus(1);
            education.setEmployeeBasicInformation(employee);

            // Attach document file if provided
            if (documents != null && count < documents.size()) {
                MultipartFile file = documents.get(count);
                if (file != null && !file.isEmpty()) {
                    // Save the document and set its path in the entity
                    String path = saveEduFileToStaticFolder(file, employee.getCareerId() + "_edu_" + count);
                    education.setDocumentPath(path);
                }
            }

            // Save the education record to the database
            educationRepo.save(education);
            count++;
        }
    }

    // Save previous experience records with optional document uploads
    private void processExperience(EmployeeBasicInformation employee, List<PreviousExperienceDto> experienceList, List<MultipartFile> documents) throws IOException {
        if (experienceList == null) return;

        int count = 0;
        for (PreviousExperienceDto dto : experienceList) {
            // Convert DTO to entity
            PreviousExperience exp = modelMapper.map(dto, PreviousExperience.class);
            exp.setExpActiveStatus(1);
            exp.setEmployeeBasicInformation(employee);

            // Attach document file if provided
            if (documents != null && count < documents.size()) {
                MultipartFile file = documents.get(count);
                if (file != null && !file.isEmpty()) {
                    // Save the document and set its path in the entity
                    String path = saveExpFileToStaticFolder(file, employee.getCareerId() + "_exp_" + count);
                    exp.setDocumentPath(path);
                }
            }

            // Save the experience record to the database
            experienceRepo.save(exp);
            count++;
        }
    }

    // Save family information records
    private void processFamilyInformation(EmployeeBasicInformation employee, List<FamilyDto> familyList) {
        if (familyList == null || familyList.isEmpty()) {
            // If no family data is provided, save a default record with status 0
            Family emptyFamily = new Family();
            emptyFamily.setFamilyStatus(0);
            emptyFamily.setEmployeeBasicInformation(employee);
            familyInformationRepository.save(emptyFamily);
            return;
        }

        for (FamilyDto dto : familyList) {
            // Convert DTO to entity
            Family family = modelMapper.map(dto, Family.class);
            family.setEmployeeBasicInformation(employee);

            // Save the family record
            familyInformationRepository.save(family);
        }
    }

    // Save police clearance records
    private void processPoliceClearance(EmployeeBasicInformation employee, List<PoliceClearanceDto> policeClearanceList) {
        if (policeClearanceList == null || policeClearanceList.isEmpty()) {
            // If no data is provided, save a default record with status 0
            PoliceClearance clearance = new PoliceClearance();
            clearance.setPoliceClearanceStatus(0);
            clearance.setEmployeeBasicInformation(employee);
            policeClearenceRepository.save(clearance);
            return;
        }

        for (PoliceClearanceDto dto : policeClearanceList) {
            // Convert DTO to entity
            PoliceClearance policeClearance = modelMapper.map(dto, PoliceClearance.class);
            policeClearance.setEmployeeBasicInformation(employee);
            // Save the police clearance record
            policeClearenceRepository.save(policeClearance);
        }
    }

    // Save medical clearance records
    private void processMedicalClearance(EmployeeBasicInformation employee, List<MedicalDto> medicalList) {
        if (medicalList == null || medicalList.isEmpty()) {
            // If no data is provided, save a default record with status 0
            Medical medical = new Medical();
            medical.setMedicalStatus(0);
            medical.setEmployeeBasicInformation(employee);
            medicalInformationRepository.save(medical);
            return;
        }

        for (MedicalDto dto : medicalList) {
            // Convert DTO to entity
            Medical medical = modelMapper.map(dto, Medical.class);
            medical.setEmployeeBasicInformation(employee);

            // Save the medical record
            medicalInformationRepository.save(medical);
        }
    }

    // Save address records
    private void processAddress(EmployeeBasicInformation employee, List<AddressDto> addressList) {
        if (addressList == null || addressList.isEmpty()) return;

        for (AddressDto dto : addressList) {
            // Convert DTO to entity
            Address address = modelMapper.map(dto, Address.class);
            address.setEmployeeBasicInformation(employee);
            // Save the address to the database
            addressRepo.save(address);
        }
    }

    // Save employee photo to the static folder and return its relative path
    private String saveEmpFileToStaticFolder(MultipartFile file, String fileName) throws IOException {
        // Get the original file name and its extension
        String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);

        // Build the full file path (e.g., /static/uploads/emp_photo/emp123.jpg)
        String filePath = UPLOAD_DIR_emp_photo + fileName + "." + fileExtension;
        Path uploadPath = Paths.get(UPLOAD_DIR_emp_photo);

        // If the upload directory doesn't exist, create it
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Copy the uploaded file to the target path (overwrite if it already exists)
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        }

        // Return the relative URL path to access the file from the frontend
        return "/uploads/emp_photo/" + fileName + "." + fileExtension;
    }

    // Save education document to the static folder and return its relative path
    private String saveEduFileToStaticFolder(MultipartFile file, String fileName) throws IOException {
        // Get the original file name and its extension
        String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);

        // Build the full file path (e.g., /static/uploads/edu_docs/emp123_edu_0.pdf)
        String filePath = UPLOAD_DIR_edu_docs + fileName + "." + fileExtension;
        Path uploadPath = Paths.get(UPLOAD_DIR_edu_docs);

        // If the upload directory doesn't exist, create it
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Copy the uploaded file to the target path (overwrite if it already exists)
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        }

        // Return the relative URL path to access the file from the frontend
        return "/uploads/edu_docs/" + fileName + "." + fileExtension;
    }

    // Save experience document to the static folder and return its relative path
    private String saveExpFileToStaticFolder(MultipartFile file, String fileName) throws IOException {
        // Get the original file name and its extension
        String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);

        // Build the full file path (e.g., /static/uploads/exp_docs/emp123_exp_0.pdf)
        String filePath = UPLOAD_DIR_exp_docs + fileName + "." + fileExtension;
        Path uploadPath = Paths.get(UPLOAD_DIR_exp_docs);

        // If the upload directory doesn't exist, create it
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Copy the uploaded file to the target path (overwrite if it already exists)
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        }

        // Return the relative URL path to access the file from the frontend
        return "/uploads/exp_docs/" + fileName + "." + fileExtension;
    }

}