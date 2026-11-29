package com.projects.manage.controller.HospitalRecordInh.VO;

import lombok.Data;

@Data
public class HospitalRecordInhVO {
    private Long inhId;

    private Long roomId;

    private Long bedId;

    private Long patientId;

    private String recordDate;

    private String inTime;

    private String outTime;

    private String patientName;

    /**
     * 1:男,0:女
     */
    private Integer gender;

    private String dept;

    private String location;

    private Integer bedNo;

    /**
     * 主治医生姓名（派生：本次住院最近一条治疗记录的医生）
     */
    private String docName;

    private Integer days;

    private Double fee;
}
