package com.example.job_platform.Service;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.job_platform.Repository.EmployeeRepository;
import com.example.job_platform.DTO.EmployeeDTO;
import com.example.job_platform.Entity.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeDTO getEmployeeByEmail(String email) {
        Employee employee = employeeRepository.findByEmail(email);
        if (employee != null) {
            return new EmployeeDTO(
                employee.getId(),
                employee.getFirstname(),
                employee.getLastname(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getQualification(),
                employee.getCollegeName(),
                employee.getImageUrl(),
                employee.getResumeUrl()
            );
        }
        return null; // or throw an exception if preferred
   
    }

    public EmployeeDTO updateProfile(EmployeeDTO employeeDTO) {
        Employee employee = employeeRepository.findByEmail(employeeDTO.getEmail()).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        employee.setID(employeeDTO.getId());
        employee.setFirstname(employeeDTO.getFirstname());
        employee.setLastname(employeeDTO.getLastname());
        employee.setEmail(employeeDTO.getEmail());
        employee.setPhoneNumber(employeeDTO.getPhoneNumber());
        employee.setQualification(employeeDTO.getQualification());
        employee.setCollegeName(employeeDTO.getCollegeName());
        employee.setImageUrl(employeeDTO.getImageUrl());
        employee.setResumeUrl(employeeDTO.getResumeUrl());

        Employee updatedEmployee = employeeRepository.save(employee);
        
        return new EmployeeDTO(
            updatedEmployee.getId(),
            updatedEmployee.getFirstname(),
            updatedEmployee.getLastname(),
            updatedEmployee.getEmail(),
            updatedEmployee.getPhoneNumber(),
            updatedEmployee.getQualification(),
            updatedEmployee.getCollegeName(),
            updatedEmployee.getImageUrl(),
            updatedEmployee.getResumeUrl()
        );
    }
}
