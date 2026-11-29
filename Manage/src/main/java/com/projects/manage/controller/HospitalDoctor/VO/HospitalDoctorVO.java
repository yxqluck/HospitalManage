package com.projects.manage.controller.HospitalDoctor.VO;

import lombok.Data;

@Data
public class HospitalDoctorVO {
    private Long docId;

    private String docName;

    /**
     * 1:男,0:女
     */
    private Integer gender;

    private String title;

    private String phone;

    private String dept;

    /**
     * 0:在岗,1:停用
     */
    private Integer status;
}
