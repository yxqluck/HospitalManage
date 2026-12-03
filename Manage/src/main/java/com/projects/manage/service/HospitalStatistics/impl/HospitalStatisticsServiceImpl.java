package com.projects.manage.service.HospitalStatistics.impl;

import com.projects.manage.controller.HospitalStatistics.VO.HospitalBedUsageVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalDoctorWorkloadVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalOverviewVO;
import com.projects.manage.mapper.HospitalStatisticsMapper;
import com.projects.manage.service.HospitalStatistics.HospitalStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalStatisticsServiceImpl implements HospitalStatisticsService {

    @Autowired
    private HospitalStatisticsMapper hospitalStatisticsMapper;

    @Override
    public HospitalOverviewVO getOverview() {
        return new HospitalOverviewVO(
                hospitalStatisticsMapper.getInHospitalCount(),
                hospitalStatisticsMapper.getBedFree(),
                (int)(hospitalStatisticsMapper.getBedOccupied() * 100 / hospitalStatisticsMapper.getBedAll()),
                hospitalStatisticsMapper.getTodayAdmissionCount());
    }

    @Override
    public List<HospitalDoctorWorkloadVO> getDoctorWorkload(String beginTime, String endTime) {
        return hospitalStatisticsMapper.getDoctorWorkload(beginTime + " 00:00:00", endTime + " 00:00:00");
    }


    @Override
    public List<HospitalBedUsageVO> getBedUsage() {
        List<HospitalBedUsageVO> list = hospitalStatisticsMapper.getBedUsage();
        list.forEach( VO -> VO.setUsageRate((int) (100 * VO.getOccupied()/ VO.getTotal())));
        return list;
    }
}
