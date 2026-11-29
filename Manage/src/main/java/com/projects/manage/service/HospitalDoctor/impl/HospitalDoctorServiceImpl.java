package com.projects.manage.service.HospitalDoctor.impl;

import com.projects.manage.DTO.HospitalDoctorPageReq;
import com.projects.manage.common.PageResult;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorDetailVO;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorVO;
import com.projects.manage.mapper.HospitalDoctorMapper;
import com.projects.manage.mapper.HospitalRecordTreatMapper;
import com.projects.manage.service.HospitalDoctor.HospitalDoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HospitalDoctorServiceImpl implements HospitalDoctorService {
    @Autowired
    HospitalDoctorMapper hospitalDoctorMapper;

    @Autowired
    HospitalRecordTreatMapper hospitalRecordTreatMapper;

    @Override
    public PageResult<HospitalDoctorVO> getDoctorPage(HospitalDoctorPageReq req) {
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
        // 修正docName
        String docName = req.getDocName();
        if (docName != null){
            docName = docName.trim();
            if (docName.isEmpty()){
                req.setDocName(null);
            } else {
                req.setDocName(docName);
            }
        }
        // 修正dept
        String dept = req.getDept();
        if (dept != null){
            dept = dept.trim();
            if (dept.isEmpty()){
                req.setDept(null);
            } else {
                req.setDept(dept);
            }
        }
        // 修正title
        String title = req.getTitle();
        if (title != null){
            title = title.trim();
            if (title.isEmpty()){
                req.setTitle(null);
            } else {
                req.setTitle(title);
            }
        }
        // 设置分页的起始项数
        int offset = (req.getPageNo()-1)* req.getPageSize();
        // 获取全部数据量
        long total = hospitalDoctorMapper.countPage(req);
        // 判断数据是否为空
        if (total == 0)
            return PageResult.of(new ArrayList<>(), 0L);
        // 获得当前分页的数据列表
        List<HospitalDoctorVO> list = hospitalDoctorMapper.getDoctorPage(req,offset,req.getPageSize());
        return PageResult.of(list, total);
    }

    @Override
    public List<HospitalDoctorVO> getDoctorList(Integer status) {
        return hospitalDoctorMapper.getDoctorList(status);
    }

    @Override
    public HospitalDoctorVO getById(Long docId) {
        return hospitalDoctorMapper.getById(docId);
    }

    @Override
    public HospitalDoctorDetailVO getDetailById(Long docId) {
        final HospitalDoctorVO doctorVO = hospitalDoctorMapper.getById(docId);
        if (doctorVO == null)
            return null;
        HospitalDoctorDetailVO detailVO = new HospitalDoctorDetailVO();
        detailVO.setDoctor(doctorVO);
        detailVO.setTreats(hospitalRecordTreatMapper.getTreatsByDoctor(docId));
        detailVO.setPatients(hospitalDoctorMapper.getDoctorPatients(docId));
        return detailVO;
    }

    @Override
    public int createDoctor(HospitalDoctorVO hospitalDoctorVO) {
        return hospitalDoctorMapper.createDoctor(hospitalDoctorVO);
    }

    @Override
    public int updateDoctor(HospitalDoctorVO hospitalDoctorVO) {
        return hospitalDoctorMapper.updateDoctor(hospitalDoctorVO);
    }

    @Override
    public int deleteDoctor(Long docId) {
        // 判断医生是否存在
        final HospitalDoctorVO hospitalDoctorVO = hospitalDoctorMapper.getById(docId);
        if (hospitalDoctorVO == null)
            return 0;
        // 判断医生是否已有治疗记录
        if (hospitalDoctorMapper.countTreatByDoc(docId) > 0)
            return 0;
        return hospitalDoctorMapper.deleteDoctor(docId);
    }

    @Override
    public int updateDoctorStatus(Long docId, Integer status) {
        HospitalDoctorVO hospitalDoctorVO = hospitalDoctorMapper.getById(docId);
        if (hospitalDoctorVO == null)
            return 0;
        hospitalDoctorVO.setStatus(status);
        return hospitalDoctorMapper.updateDoctor(hospitalDoctorVO);
    }
}
