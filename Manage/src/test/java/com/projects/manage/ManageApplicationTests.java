package com.projects.manage;

import com.projects.manage.DO.HospitalBedDO;
import com.projects.manage.mapper.HospitalBedMapper;
import com.projects.manage.mapper.HospitalStatisticsMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootTest
class ManageApplicationTests {

    @Test
    void contextLoads() {
    }
    @Autowired
    private DataSource dataSource;

    @Autowired
    private HospitalBedMapper hospitalBedMapper;

    @Autowired
    private HospitalStatisticsMapper hospitalStatisticsMapper;

    @Test
    public void connectdb() throws Exception{
        try (Connection conn = dataSource.getConnection()) {
            System.out.println(" 数据库连接成功！");
            System.out.println("连接信息：" + conn.getMetaData().getURL());
        }

    }

    @Test
    public void getTodayAdmissionCountTest(){
        System.out.println(hospitalStatisticsMapper.getTodayAdmissionCount());
    }

    @Test
    public void getDoctorWorkloadTest(){
        System.out.println(hospitalStatisticsMapper.getDoctorWorkload("2025-12-01 10:10:00","2026-12-03 10:10:00"));
    }

    @Test
    public void getBedUsageTest(){
        System.out.println(hospitalStatisticsMapper.getBedUsage());
    }


//    @Test
//    public void insertTest(){
//        HospitalBedDO hospitalBedDO = new HospitalBedDO(1002L,101L,1,0);
//        hospitalBedMapper.insert(hospitalBedDO);
//    }

}
