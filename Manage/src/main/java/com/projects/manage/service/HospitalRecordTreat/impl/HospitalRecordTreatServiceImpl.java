package com.projects.manage.service.HospitalRecordTreat.impl;

import com.projects.manage.DTO.HospitalRecordTreatPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorVO;
import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;
import com.projects.manage.mapper.HospitalDoctorMapper;
import com.projects.manage.mapper.HospitalPatientMapper;
import com.projects.manage.mapper.HospitalRecordTreatMapper;
import com.projects.manage.service.HospitalRecordTreat.HospitalRecordTreatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Service
public class HospitalRecordTreatServiceImpl implements HospitalRecordTreatService {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    HospitalRecordTreatMapper hospitalRecordTreatMapper;

    @Autowired
    HospitalPatientMapper hospitalPatientMapper;

    @Autowired
    HospitalDoctorMapper hospitalDoctorMapper;

    @Override
    public PageResult<HospitalRecordTreatVO> getTreatPage(HospitalRecordTreatPageReq req) {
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
        // 修正keyword
        String keyword = req.getKeyword();
        if (keyword != null){
            keyword = keyword.trim();
            if (keyword.isEmpty()){
                req.setKeyword(null);
            } else {
                req.setKeyword(keyword);
            }
        }
        // 设置分页的起始项数
        int offset = (req.getPageNo()-1)* req.getPageSize();
        // 获取全部数据量
        long total = hospitalRecordTreatMapper.countPage(req);
        // 判断数据是否为空
        if (total == 0)
            return PageResult.of(new ArrayList<>(), 0L);
        // 获得当前分页的数据列表
        List<HospitalRecordTreatVO> list = hospitalRecordTreatMapper.getTreatPage(req,offset,req.getPageSize());
        return PageResult.of(list, total);
    }

    @Override
    public HospitalRecordTreatVO getById(Long treatId) {
        return hospitalRecordTreatMapper.getById(treatId);
    }

    @Override
    public int createTreat(HospitalRecordTreatVO hospitalRecordTreatVO) {
        // 判断病人与医生信息是否合法
        if (!isValidTreat(hospitalRecordTreatVO))
            return 0;
        return hospitalRecordTreatMapper.createTreat(hospitalRecordTreatVO);
    }

    @Override
    public int updateTreat(HospitalRecordTreatVO hospitalRecordTreatVO) {
        // 判断治疗记录是否存在
        if (hospitalRecordTreatMapper.getById(hospitalRecordTreatVO.getTreatId()) == null)
            return 0;
        // 判断病人与医生信息是否合法
        if (!isValidTreat(hospitalRecordTreatVO))
            return 0;
        return hospitalRecordTreatMapper.updateTreat(hospitalRecordTreatVO);
    }

    // 校验病人、医生、治疗时间、诊断与治疗方案
    private boolean isValidTreat(HospitalRecordTreatVO hospitalRecordTreatVO) {
        // 判断病人是否存在
        if (hospitalPatientMapper.getById(hospitalRecordTreatVO.getPatientId()) == null)
            return false;
        // 判断医生是否存在
        final HospitalDoctorVO doctorVO = hospitalDoctorMapper.getById(hospitalRecordTreatVO.getDocId());
        if (doctorVO == null)
            return false;
        // 判断医生是否已停用
        if (Integer.valueOf(1).equals(doctorVO.getStatus()))
            return false;
        // 判断治疗时间是否合法
        if (hospitalRecordTreatVO.getTreatTime() == null)
            return false;
        try {
            LocalDateTime.parse(hospitalRecordTreatVO.getTreatTime(), DATE_TIME_FORMATTER);
        } catch (DateTimeParseException e) {
            return false;
        }
        // 判断诊断与治疗方案是否为空
        if (hospitalRecordTreatVO.getDiagnosis() == null || hospitalRecordTreatVO.getDiagnosis().isBlank())
            return false;
        if (hospitalRecordTreatVO.getPlan() == null || hospitalRecordTreatVO.getPlan().isBlank())
            return false;
        return true;
    }
}
