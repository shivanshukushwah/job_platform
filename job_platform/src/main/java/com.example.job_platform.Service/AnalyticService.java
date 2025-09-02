package com.example.job_platform.Service;
import com.example.job_platform.DTO.DashBoardDTO;
import org.springframework.stereotype.Service;
import com.example.job_platform.DTO.ApplicationTrackDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;






public class AnalyticService {

    public DashBoardDTO getSummary() {

        DashBoardDTO dashBoardDTO = new DashBoardDTO();
        dashBoardDTO.setTotalJobPosts(400);
        dashBoardDTO.setTotalApplications(5000);
        dashBoardDTO.setTotalEmployees(1000);
        dashBoardDTO.setTotalRecruiters(500);
        return dashBoardDTO;
    }


    public List<ApplicationTrackDTO> getWeeklyApplicationTrends() {

        List<ApplicationTrackDTO> applicationTrends = new ArrayList<>();
        // Sample data for the past 7 days
        LocalDate today = LocalDate.now();
        for (int i = 6; i >= 0; i--) {
            ApplicationTrackDTO dto = new ApplicationTrackDTO();
            dto.setApplicationDate(today.minusDays(i));
            dto.setApplications((long) (Math.random() * 100)); // Random applications count
            applicationTrends.add(dto);
        }
        return applicationTrends;
    }
       
  }


