package com.projects.manage.DTO;

import lombok.Data;

@Data
public class HospitalDoctorPageReq {
    private Integer pageNo = 1;

    private Integer pageSize = 10;

    private Long docId;

    private String docName;

    private String dept;

    private String title;

    private Integer status;
}
