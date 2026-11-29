package com.projects.manage.service.HospitalRecordInh;

import com.projects.manage.DTO.HospitalRecordInhPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhDetailVO;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhVO;

import java.util.List;

public interface HospitalRecordInhService {

    PageResult<HospitalRecordInhVO> getRecordPage(HospitalRecordInhPageReq req);

    HospitalRecordInhDetailVO getRecordDetail(Long inhId);

    List<HospitalRecordInhVO> getInHospitalList();

    List<HospitalRecordInhVO> getLedger(HospitalRecordInhPageReq req);

    int createRecord(HospitalRecordInhVO hospitalRecordInhVO);

    int dischargeRecord(Long inhId, String outTime);

    int changeRecordBed(HospitalRecordInhVO hospitalRecordInhVO);
}
