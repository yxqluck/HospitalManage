package com.projects.manage.service.HospitalRecordInh.impl;

import com.projects.manage.DTO.HospitalRecordInhPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalBed.VO.HospitalBedVO;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientVO;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhDetailVO;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhVO;
import com.projects.manage.controller.HospitalRoom.VO.HospitalRoomVO;
import com.projects.manage.mapper.HospitalBedMapper;
import com.projects.manage.mapper.HospitalPatientMapper;
import com.projects.manage.mapper.HospitalRecordInhMapper;
import com.projects.manage.mapper.HospitalRecordTreatMapper;
import com.projects.manage.mapper.HospitalRoomMapper;
import com.projects.manage.service.HospitalRecordInh.HospitalRecordInhService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Service
public class HospitalRecordInhServiceImpl implements HospitalRecordInhService {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    HospitalRecordInhMapper hospitalRecordInhMapper;

    @Autowired
    HospitalBedMapper hospitalBedMapper;

    @Autowired
    HospitalRoomMapper hospitalRoomMapper;

    @Autowired
    HospitalPatientMapper hospitalPatientMapper;

    @Autowired
    HospitalRecordTreatMapper hospitalRecordTreatMapper;

    @Override
    public HospitalRecordInhDetailVO getRecordDetail(Long inhId) {
        final HospitalRecordInhVO recordVO = hospitalRecordInhMapper.getById(inhId);
        if (recordVO == null)
            return null;
        HospitalRecordInhDetailVO detailVO = new HospitalRecordInhDetailVO();
        detailVO.setRecord(recordVO);
        detailVO.setTreats(hospitalRecordTreatMapper.getTreatsByAdmission(
                recordVO.getPatientId(), recordVO.getInTime(), recordVO.getOutTime()));
        return detailVO;
    }

    @Override
    public PageResult<HospitalRecordInhVO> getRecordPage(HospitalRecordInhPageReq req) {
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
        // 设置分页的起始项数
        int offset = (req.getPageNo()-1)* req.getPageSize();
        // 获取全部数据量
        long total = hospitalRecordInhMapper.countPage(req);
        // 判断数据是否为空
        if (total == 0)
            return PageResult.of(new ArrayList<>(), 0L);
        // 获得当前分页的数据列表
        List<HospitalRecordInhVO> list = hospitalRecordInhMapper.getRecordPage(req,offset,req.getPageSize());
        return PageResult.of(list, total);
    }

    @Override
    public List<HospitalRecordInhVO> getInHospitalList() {
        return hospitalRecordInhMapper.getInHospitalList();
    }

    @Override
    public List<HospitalRecordInhVO> getLedger(HospitalRecordInhPageReq req) {
        return hospitalRecordInhMapper.getLedger(req);
    }

    @Override
    public int createRecord(HospitalRecordInhVO hospitalRecordInhVO) {
        // 判断病人是否存在
        final HospitalPatientVO patientVO = hospitalPatientMapper.getById(hospitalRecordInhVO.getPatientId());
        if (patientVO == null)
            return 0;
        // 判断病人是否已在院
        if (hospitalRecordInhMapper.getInHospitalByPatient(hospitalRecordInhVO.getPatientId()) != null)
            return 0;
        // 判断病房是否存在
        final HospitalRoomVO roomVO = hospitalRoomMapper.getById(hospitalRecordInhVO.getRoomId());
        if (roomVO == null)
            return 0;
        // 判断病房是否已禁用
        if (Integer.valueOf(1).equals(roomVO.getStatus()))
            return 0;
        // 判断床位是否存在
        final HospitalBedVO bedVO = hospitalBedMapper.getBedById(hospitalRecordInhVO.getBedId());
        if (bedVO == null)
            return 0;
        // 判断床位是否属于该病房
        if (!bedVO.getRoomId().equals(hospitalRecordInhVO.getRoomId()))
            return 0;
        // 判断床位是否空闲
        if (!Integer.valueOf(0).equals(bedVO.getBedStatus()))
            return 0;
        // 判断入院时间是否合法
        if (!isValidDateTime(hospitalRecordInhVO.getInTime()))
            return 0;
        // 新增住院记录
        if (hospitalRecordInhMapper.createRecord(hospitalRecordInhVO) != 1)
            return 0;
        // 床位改为占用
        bedVO.setBedStatus(1);
        if (hospitalBedMapper.update(bedVO) != 1)
            return 0;
        // 同步病人当前所在病房
        patientVO.setRoomId(hospitalRecordInhVO.getRoomId());
        if (hospitalPatientMapper.updatePatient(patientVO) != 1)
            return 0;
        return 1;
    }

    @Override
    public int dischargeRecord(Long inhId, String outTime) {
        // 判断住院记录是否存在
        final HospitalRecordInhVO recordVO = hospitalRecordInhMapper.getById(inhId);
        if (recordVO == null)
            return 0;
        // 判断是否已办理出院
        if (recordVO.getOutTime() != null)
            return 0;
        // 判断出院时间是否合法
        if (!isValidDateTime(outTime))
            return 0;
        if (LocalDateTime.parse(outTime, DATE_TIME_FORMATTER)
                .isBefore(LocalDateTime.parse(recordVO.getInTime(), DATE_TIME_FORMATTER)))
            return 0;
        // 更新出院时间
        if (hospitalRecordInhMapper.discharge(inhId, outTime) != 1)
            return 0;
        // 释放床位
        final HospitalBedVO bedVO = hospitalBedMapper.getBedById(recordVO.getBedId());
        if (bedVO != null){
            bedVO.setBedStatus(0);
            hospitalBedMapper.update(bedVO);
        }
        // 清空病人当前所在病房
        final HospitalPatientVO patientVO = hospitalPatientMapper.getById(recordVO.getPatientId());
        if (patientVO != null){
            patientVO.setRoomId(null);
            hospitalPatientMapper.updatePatient(patientVO);
        }
        return 1;
    }

    @Override
    public int changeRecordBed(HospitalRecordInhVO hospitalRecordInhVO) {
        // 判断住院记录是否存在
        final HospitalRecordInhVO recordVO = hospitalRecordInhMapper.getById(hospitalRecordInhVO.getInhId());
        if (recordVO == null)
            return 0;
        // 判断病人是否已出院
        if (recordVO.getOutTime() != null)
            return 0;
        // 判断病房是否存在
        final HospitalRoomVO roomVO = hospitalRoomMapper.getById(hospitalRecordInhVO.getRoomId());
        if (roomVO == null)
            return 0;
        // 判断病房是否已禁用
        if (Integer.valueOf(1).equals(roomVO.getStatus()))
            return 0;
        // 判断新床位是否存在
        final HospitalBedVO newBedVO = hospitalBedMapper.getBedById(hospitalRecordInhVO.getBedId());
        if (newBedVO == null)
            return 0;
        // 判断新床位是否属于该病房
        if (!newBedVO.getRoomId().equals(hospitalRecordInhVO.getRoomId()))
            return 0;
        // 判断新床位是否与当前床位相同
        if (newBedVO.getBedId().equals(recordVO.getBedId()))
            return 0;
        // 判断新床位是否空闲
        if (!Integer.valueOf(0).equals(newBedVO.getBedStatus()))
            return 0;
        // 释放原床位
        final HospitalBedVO oldBedVO = hospitalBedMapper.getBedById(recordVO.getBedId());
        if (oldBedVO != null){
            oldBedVO.setBedStatus(0);
            hospitalBedMapper.update(oldBedVO);
        }
        // 占用新床位
        newBedVO.setBedStatus(1);
        if (hospitalBedMapper.update(newBedVO) != 1)
            return 0;
        // 更新住院记录的病房与床位
        recordVO.setRoomId(newBedVO.getRoomId());
        recordVO.setBedId(newBedVO.getBedId());
        if (hospitalRecordInhMapper.changeBed(recordVO) != 1)
            return 0;
        // 同步病人当前所在病房
        final HospitalPatientVO patientVO = hospitalPatientMapper.getById(recordVO.getPatientId());
        if (patientVO != null){
            patientVO.setRoomId(newBedVO.getRoomId());
            hospitalPatientMapper.updatePatient(patientVO);
        }
        return 1;
    }

    // 校验日期时间字符串是否为 yyyy-MM-dd HH:mm:ss 格式
    private boolean isValidDateTime(String value) {
        if (value == null)
            return false;
        try {
            LocalDateTime.parse(value, DATE_TIME_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
