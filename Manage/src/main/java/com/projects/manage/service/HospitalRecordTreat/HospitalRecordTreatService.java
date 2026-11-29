package com.projects.manage.service.HospitalRecordTreat;

import com.projects.manage.DTO.HospitalRecordTreatPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;

public interface HospitalRecordTreatService {

    PageResult<HospitalRecordTreatVO> getTreatPage(HospitalRecordTreatPageReq req);

    HospitalRecordTreatVO getById(Long treatId);

    int createTreat(HospitalRecordTreatVO hospitalRecordTreatVO);

    int updateTreat(HospitalRecordTreatVO hospitalRecordTreatVO);
}
