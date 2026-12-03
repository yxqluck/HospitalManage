package com.projects.manage.controller.HospitalStatistics.VO;

import lombok.Data;

@Data
public class HospitalDoctorWorkloadVO {
    Long docId;

    String docName;

    String dept;

    String title;

    Long treatCount;

    Long patientCount;
}
