package com.projects.manage.controller.HospitalPatient.VO;

import lombok.Data;

@Data
public class HospitalPatientVO {
    Long patientId;

    Long roomId;

    String patientName;

    /**
     * 1:男，0：女
     */
    Integer gender;

    String address;

    String phone;

    String dept;

    String location;

    String bedNo;

    Boolean isHospital;
}
