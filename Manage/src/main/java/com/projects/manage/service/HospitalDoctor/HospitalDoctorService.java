package com.projects.manage.service.HospitalDoctor;

import com.projects.manage.DTO.HospitalDoctorPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorDetailVO;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorVO;

import java.util.List;

public interface HospitalDoctorService {

    PageResult<HospitalDoctorVO> getDoctorPage(HospitalDoctorPageReq req);

    List<HospitalDoctorVO> getDoctorList(Integer status);

    HospitalDoctorVO getById(Long docId);

    HospitalDoctorDetailVO getDetailById(Long docId);

    int createDoctor(HospitalDoctorVO hospitalDoctorVO);

    int updateDoctor(HospitalDoctorVO hospitalDoctorVO);

    int deleteDoctor(Long docId);

    int updateDoctorStatus(Long docId, Integer status);
}
