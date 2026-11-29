package com.projects.manage.service.HospitalPatient.impl;

import com.projects.manage.DTO.HospitalPatientPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientDetailVO;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientVO;
import com.projects.manage.mapper.HospitalPatientMapper;
import com.projects.manage.mapper.HospitalRecordInhMapper;
import com.projects.manage.mapper.HospitalRecordTreatMapper;
import com.projects.manage.service.HospitalPatient.HospitalPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HospitalPatientServiceImpl implements HospitalPatientService {
    @Autowired
    HospitalPatientMapper hospitalPatientMapper;

    @Autowired
    HospitalRecordInhMapper hospitalRecordInhMapper;

    @Autowired
    HospitalRecordTreatMapper hospitalRecordTreatMapper;

    @Override
    public PageResult<HospitalPatientVO> getPatientPage(HospitalPatientPageReq req) {
        // 修正PageNo
        if (req.getPageNo() == null || req.getPageNo() < 1){
            req.setPageNo(1);
        }
        // 修正PageSize
        if (req.getPageSize() == null || req.getPageSize() < 1){
            req.setPageSize(10);
        } else if (req.getPageSize() > 100) {
            req.setPageSize(100);
        }
        // 修正patientName
        String patientName = req.getPatientName();
        if (patientName != null){
            patientName = patientName.trim();
            if (patientName.isEmpty()){
                req.setPatientName(null);
            } else {
                req.setPatientName(patientName);
            }
        }
        // 修正phone
        String phone = req.getPhone();
        if (phone != null){
            phone = phone.trim();
            if (phone.isEmpty()){
                req.setPhone(null);
            } else {
                req.setPhone(phone);
            }
        }
        // 设置分页的起始项数
        int offset = (req.getPageNo()-1)* req.getPageSize();
        // 获取全部数据量
        long total = hospitalPatientMapper.countPage(req);
        // 判断数据是否为空
        if (total == 0)
            return PageResult.of(new ArrayList<>(), 0L);
        // 获得当前分页的数据列表
        List<HospitalPatientVO> list = hospitalPatientMapper.getPatientPage(req,offset,req.getPageSize());
        return PageResult.of(list, total);
    }

    @Override
    public List<HospitalPatientVO> getPatientList() {
        return hospitalPatientMapper.getPatientList();
    }

    @Override
    public HospitalPatientVO getById(Long patientId) {
        return hospitalPatientMapper.getById(patientId);
    }

    @Override
    public HospitalPatientDetailVO getDetailById(Long patientId) {
        final HospitalPatientVO patientVO = hospitalPatientMapper.getById(patientId);
        if (patientVO == null)
            return null;
        HospitalPatientDetailVO detailVO = new HospitalPatientDetailVO();
        detailVO.setPatient(patientVO);
        detailVO.setRecords(hospitalRecordInhMapper.getRecordsByPatient(patientId));
        detailVO.setTreats(hospitalRecordTreatMapper.getTreatsByPatient(patientId));
        return detailVO;
    }

    @Override
    public int createPatient(HospitalPatientVO hospitalPatientVO) {
        return hospitalPatientMapper.createPatient(hospitalPatientVO);
    }

    @Override
    public int updatePatient(HospitalPatientVO hospitalPatientVO) {
        return hospitalPatientMapper.updatePatient(hospitalPatientVO);
    }

    @Override
    public int deletePatient(Long patientId) {
        // 判断病人是否存在
        final HospitalPatientVO hospitalPatientVO = hospitalPatientMapper.getById(patientId);
        if (hospitalPatientVO == null)
            return 0;
        // 判断病人是否在院
        if (Boolean.TRUE.equals(hospitalPatientVO.getIsHospital()))
            return 0;
        return hospitalPatientMapper.deletePatient(patientId);
    }
}
