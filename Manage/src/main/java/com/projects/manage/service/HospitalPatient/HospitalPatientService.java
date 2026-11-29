package com.projects.manage.service.HospitalPatient;

import com.projects.manage.DTO.HospitalPatientPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientDetailVO;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientVO;

import java.util.List;

public interface HospitalPatientService {

    PageResult<HospitalPatientVO> getPatientPage(HospitalPatientPageReq req);

    List<HospitalPatientVO> getPatientList();

    HospitalPatientVO getById(Long patientId);

    HospitalPatientDetailVO getDetailById(Long patientId);

    int createPatient(HospitalPatientVO hospitalPatientVO);

    int updatePatient(HospitalPatientVO hospitalPatientVO);

    int deletePatient(Long patientId);
}
