package com.projects.manage.controller.HospitalStatistics;

import com.projects.manage.auth.RequirePermission;
import com.projects.manage.common.Result;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalBedUsageVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalDoctorWorkloadVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalOverviewVO;
import com.projects.manage.service.HospitalStatistics.HospitalStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital/statistics")
@RequirePermission("hospital:statistics:view")
public class HospitalStatisticsController {

    @Autowired
    private HospitalStatisticsService hospitalStatisticsService;

    @GetMapping("/overview")
    public Result<HospitalOverviewVO> getOverview(){
        return Result.success(hospitalStatisticsService.getOverview());
    }

    @GetMapping("/bed-usage")
    public Result<List<HospitalBedUsageVO>> getBedUsage(){
        return Result.success(hospitalStatisticsService.getBedUsage());
    }

    @GetMapping("/doctor-workload")
    public Result<List<HospitalDoctorWorkloadVO>> getDoctorWorkload(String beginTime, String endTime){
        return Result.success(hospitalStatisticsService.getDoctorWorkload(beginTime, endTime));
    }
}
