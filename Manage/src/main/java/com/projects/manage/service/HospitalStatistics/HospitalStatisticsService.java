package com.projects.manage.service.HospitalStatistics;

import com.projects.manage.controller.HospitalStatistics.VO.HospitalBedUsageVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalDoctorWorkloadVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalOverviewVO;

import java.util.List;

public interface HospitalStatisticsService {

    HospitalOverviewVO getOverview();

    List<HospitalDoctorWorkloadVO> getDoctorWorkload(String beginTime, String endTime);

    List<HospitalBedUsageVO> getBedUsage();
}
