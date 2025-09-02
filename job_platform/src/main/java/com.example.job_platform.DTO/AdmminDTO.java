package com.example.job_platform.DTO;



public class AdmminDTO {
    

    private Long id;
    private String name;
    private String email;
    private String password;
    private String role;
    private boolean active;

    public AdmminDTO() {
    }

    public AdmminDTO(Long id, String name, String email, String password, String role, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.active = active;
    }

    
}
