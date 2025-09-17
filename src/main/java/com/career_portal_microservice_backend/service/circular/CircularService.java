package com.career_portal_microservice_backend.service.circular;

import com.career_portal_microservice_backend.model.circular.Circular;
import com.career_portal_microservice_backend.model.circular.CircularApplication;
import com.career_portal_microservice_backend.model.circular.ExperienceCategoryLookup;
import com.career_portal_microservice_backend.model.circular.PostLookup;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CircularService {
//    void saveCircular(Circular circular);
//    List<Circular> getAllCirculars();
//    Circular getCircularById(Long id);
//    void deleteCircular(Long id);


    List<Circular> getAll();

    List<CircularApplication> getAllApplications();

    Circular saveCircular(Circular circular,
                          MultipartFile refDoc,
                          MultipartFile circularPdf) throws IOException;
    Circular updateCircular(Long id, Circular circular,
                            MultipartFile refDoc, MultipartFile circularPdf) throws IOException;

    void deleteCircular(Long id);

    String applyToCircular(String circularNumber, Integer careerId);


    List<PostLookup> postLookups();
    List<ExperienceCategoryLookup> experienceCategoryLookups();

}