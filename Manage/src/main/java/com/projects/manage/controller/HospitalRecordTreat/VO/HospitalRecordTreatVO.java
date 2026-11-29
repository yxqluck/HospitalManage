package com.projects.manage.controller.HospitalRecordTreat.VO;

import lombok.Data;

@Data
public class HospitalRecordTreatVO {
    private Long treatId;

    private Long patientId;

    private Long docId;

    private String treatTime;

    private String diagnosis;

    private String plan;

    private String patientName;

    /**
     * 1:男,0:女
     */
    private Integer gender;

    private String docName;

    private String dept;
}
