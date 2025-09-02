package com.example.job_platform.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    @Autowired
    private RecruiterService recruiterService;

    @PostMapping("/createOrUpdate")
    public ResponseEntity<Recruiter> createOrUpdateRecruiter(@Valid @RequestBody RecruiterDTO recruiterDTO) {
        Recruiter recruiter = recruiterService.createOrUpdateRecruiter(recruiterDTO);
        return new ResponseEntity<>(recruiter, HttpStatus.CREATED);
    }

    @GetMapping("/{email}")
    public ResponseEntity<Recruiter> getRecruiterByEmail(@PathVariable String email) {
        Recruiter recruiter = recruiterService.getRecruiterByEmail(email);
        return new ResponseEntity<>(recruiter, HttpStatus.OK);
    }
    
}
