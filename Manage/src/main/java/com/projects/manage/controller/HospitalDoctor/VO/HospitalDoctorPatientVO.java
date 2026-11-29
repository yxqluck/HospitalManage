package com.projects.manage.controller.HospitalDoctor.VO;

import lombok.Data;

import java.time.LocalTime;

@Data
public class HospitalDoctorPatientVO {
    private Long patientId;

    private String patientName;

    private Integer gender;

    private Integer treatCount;

    private String lastTreatTime;
}
