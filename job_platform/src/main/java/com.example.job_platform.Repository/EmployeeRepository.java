package com.example.job_platform.Repository;
import org.springframework.stereotype.Repository;
import com.example.job_platform.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Additional query methods can be defined here if needed
   Employee findByEmail(String email);
}
