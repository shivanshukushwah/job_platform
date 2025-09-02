package com.example.job_platform.Service;
import org.springframework.stereotype.Service;
import com.example.job_platform.Repository.AdminRepository;
import com.example.job_platform.Entity.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.job_platform.DTO.AdminDTO;
import com.example.job_platform.Entity.Role;    
import com.example.job_platform.DTO.SystemStatusDTO;
import java.util.List;

@Service
public class AdminService {


    @Autowired
    private AdminRepository adminRepository;



    public List<AdminDTO>getAllUsers() {
        return adminRepository.findAll().stream().map(admin -> new AdminDTO(admin.getId(), admin.getName(), admin.getEmail(), admin.getPassword(), admin.getRole(), admin.isActive()))
                .collect(Collectors.toList());

    }
    public List<AdminDTO>getUserByRole(Role role) {
        return adminRepository.findByRole(role).stream().map(admin -> new AdminDTO(admin.getId(), admin.getName(), admin.getEmail(), admin.getPassword(), admin.getRole(), admin.isActive()))
                .collect(Collectors.toList());
    }


    public AdminDTO updateUserStatus(SystemStatusDTO systemStatusDTO) {
        Admin admin = adminRepository.findById(systemStatusDTO.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + systemStatusDTO.getId()));
        admin.setActive(systemStatusDTO.isActive());
        adminRepository.save(admin);
        return new AdminDTO(admin.getId(), admin.getName(), admin.getEmail(), admin.getPassword(), admin.getRole(), admin.isActive());
    }



    
}
