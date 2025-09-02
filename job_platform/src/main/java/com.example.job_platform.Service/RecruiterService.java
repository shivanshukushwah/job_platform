package com.example.job_platform.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.job_platform.Repository.RecruiterRepository;
import com.example.job_platform.DTO.RecruiterDTO;


@Servive
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepository;


    public recruiter createOrUpdateRecruiter(RecruiterDTO recruiterDTO) {
        Optional<Recruiter> existing = recruiterRepository.findByRecruiterEmail(recruiterDTO.getEmail());
        Recruiter recruiter = existing.orElse(new Recruiter());

        recruiter.setId(recruiterDTO.getId());
        recruiter.setRecruiterEmail(recruiterDTO.getEmail());
        recruiter.setCompanyName(recruiterDTO.getCompanyName());
        recruiter.setCompanyDescription(recruiterDTO.getCompanyDescription());
        recruiter.setCompanyLogoUrl(recruiterDTO.getCompanyLogoUrl());
        recruiter.setPhoneNumber(recruiterDTO.getPhoneNumber());
        recruiter.setAddress(recruiterDTO.getAddress());
        recruiter.setWebsiteUrl(recruiterDTO.getWebsiteUrl());
        recruiter.setIndustry(recruiterDTO.getIndustry());
        

        return recruiterRepository.save(recruiter);

    }
    
    public Recruiter getRecruiterByEmail(String email) {
        return recruiterRepository.findByRecruiterEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found with email: " + email));
    }
}
