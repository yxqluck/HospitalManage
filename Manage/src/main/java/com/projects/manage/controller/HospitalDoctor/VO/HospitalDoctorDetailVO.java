package com.projects.manage.controller.HospitalDoctor.VO;

import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;
import lombok.Data;

import java.util.List;

@Data
public class HospitalDoctorDetailVO {
    private HospitalDoctorVO doctor;

    /**
     * 该医生的治疗记录
     */
    private List<HospitalRecordTreatVO> treats;

    /**
     * 该医生负责过的病人（派生统计）
     */
    private List<HospitalDoctorPatientVO> patients;
}
