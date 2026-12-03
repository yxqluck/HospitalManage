package com.projects.manage.mapper;

import com.projects.manage.controller.HospitalStatistics.VO.HospitalBedUsageVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalDoctorWorkloadVO;
import com.projects.manage.controller.HospitalStatistics.VO.HospitalOverviewVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HospitalStatisticsMapper {
    @Select("select count(*) from hospital_record_inh where out_time IS NULL")
    Long getInHospitalCount();

    @Select("select count(*) from hospital_bed where deleted = 0 and bed_status = 0")
    Long getBedFree();

    @Select("select count(*) from hospital_bed where deleted = 0 and bed_status = 1")
    Long getBedOccupied();

    @Select("select count(*) from hospital_bed where deleted = 0")
    Long getBedAll();

    @Select("select count(*) from hospital_record_inh WHERE DATEDIFF(in_time, NOW()) = 0")
    Long getTodayAdmissionCount();

    List<HospitalDoctorWorkloadVO> getDoctorWorkload(@Param("beginTime") String beginTime, @Param("endTime") String endTime);

    List<HospitalBedUsageVO> getBedUsage();
}
