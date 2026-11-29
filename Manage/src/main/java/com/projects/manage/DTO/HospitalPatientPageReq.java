package com.projects.manage.DTO;

import lombok.Data;

@Data
public class HospitalPatientPageReq {
    private Integer pageNo = 1;

    private Integer pageSize = 10;

    Long patientId;

    String patientName;

    String phone;

    Long roomId;

    Integer gender;
}
