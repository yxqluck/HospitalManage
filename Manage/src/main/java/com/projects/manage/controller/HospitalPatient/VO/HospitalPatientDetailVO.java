package com.projects.manage.controller.HospitalPatient.VO;

import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhVO;
import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;
import lombok.Data;

import java.util.List;

@Data
public class HospitalPatientDetailVO {
    private HospitalPatientVO patient;

    /**
     * 全部历史住院记录
     */
    private List<HospitalRecordInhVO> records;

    /**
     * 全部治疗记录
     */
    private List<HospitalRecordTreatVO> treats;
}
