package com.example.job_platform.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.job_platform.Service.AnalyticService;
import com.example.job_platform.DTO.DashBoardDTO;
import com.example.job_platform.DTO.ApplicationTrackDTO;
import java.util.List;



@RestController
@RequestMapping("/api/analytics")

public class AnalyticController {


    @Autowired
    private AnalyticService analyticService;


    @GetMapping("/summary")
    public ResponseEntity<DashBoardDTO> getSummary() {
        return ResponseEntity.ok(analyticService.getSummary());
    
}
    @GetMapping("/applications
    /weekly-trends")
    public ResponseEntity<List<ApplicationTrackDTO>> getWeeklyApplicationTrends() {
        return ResponseEntity.ok(analyticService.getWeeklyApplicationTrends());
    }

    
}
