package com.projects.manage.DTO;

import lombok.Data;

@Data
public class HospitalRecordInhPageReq {
    private Integer pageNo = 1;

    private Integer pageSize = 10;

    private Long patientId;

    private String patientName;

    private String dept;

    private Long roomId;

    private Long bedId;

    /**
     * in:在院, out:已出院, 为空表示全部
     */
    private String status;

    private String beginTime;

    private String endTime;
}
