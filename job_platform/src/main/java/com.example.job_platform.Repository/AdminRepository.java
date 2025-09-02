package com.example.job_platform.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.job_platform.Entity.Admin;
import com.example.job_platform.Entity.Role;
import java.util.List;
import com.example.job_platform.Entity.Admin;


@Pepository
public interface AdminRepository extends JpaRepository<Admin, Long> {
   
    List<Admin> findByRole(Role role);


    
}
