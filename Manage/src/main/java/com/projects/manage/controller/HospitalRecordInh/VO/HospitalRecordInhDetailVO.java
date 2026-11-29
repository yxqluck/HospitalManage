package com.projects.manage.controller.HospitalRecordInh.VO;

import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;
import lombok.Data;

import java.util.List;

@Data
public class HospitalRecordInhDetailVO {
    private HospitalRecordInhVO record;

    /**
     * 本次住院期间的治疗记录
     */
    private List<HospitalRecordTreatVO> treats;
}
