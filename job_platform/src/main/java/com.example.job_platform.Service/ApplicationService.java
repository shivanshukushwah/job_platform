package com.example.job_platform.Service;
import org.springframework.stereotype.Service;
import com.example.job_platform.Repository.ApplicationRepository;
import com.example.job_platform.DTO.ApplicationRequestDTO;
import com.example.job_platform.Entity.Application;
import com.example.job_platform.DTO.ApplicationResponseDTO;
import com.example.job_platform.DTO.ApplicationStatusUpdate;



@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public void applyJob(ApplicationRequestDTO applicationRequest) {
        // Logic to apply for a job using applicationRequest
        // This might involve creating a new Application entity and saving it to the repository
        Application application = new Application();
        application.setJobPostId(applicationRequest.getJobPostId());
        application.setEmployeeEmail(applicationRequest.getEmployeeEmail());

        applicationRepository.save(application);
    }

    List<ApplicationResponseDTO> getByEmployeeEmail(String employeeEmail) {
        // Logic to retrieve applications by employee email
        List<Application> applications = applicationRepository.findByEmployeeEmail(employeeEmail);
        return applications.stream()
                .map(application -> new ApplicationDTO(application.getId(), application.getJobPostId(), application.getEmployeeEmail(), application.getStatus()))
                .collect(Collectors.toList());
    }

    List<ApplicationResponseDTO> getByJobPostId(Long jobPostId) {
        // Logic to retrieve applications by job post ID
        List<Application> applications = applicationRepository.findByJobPostId(jobPostId);
        return applications.stream()
                .map(application -> new ApplicationResponseDTO(application.getId(), application.getJobPostId(), application.getEmployeeEmail(), application.getStatus()))
                .collect(Collectors.toList());
    }

    public void updatedApplicationStatus(Long applicationId, Status status) {
        // Logic to update the status of an application
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + applicationId));
        application.setStatus(updatedStatus.name());
      
    }
    private ApplicationResponseDTO mapToDTO(Application application) {
       ApplicationResponseDTO dto = new ApplicationResponseDTO();
        dto.setId(application.getId());
        dto.setJobPostId(application.getJobPostId());
        dto.setEmployeeEmail(application.getEmployeeEmail());
        dto.setStatus(application.getStatus());
        return dto;
    }

}