package com.projects.manage.mapper;

import com.projects.manage.DTO.HospitalRecordTreatPageReq;
import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface HospitalRecordTreatMapper {

    // 获取分页数据
    List<HospitalRecordTreatVO> getTreatPage(@Param("req") HospitalRecordTreatPageReq req, @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    // 获取满足分页的数据总数
    Long countPage(@Param("req") HospitalRecordTreatPageReq req);

    // 使用treatId查找
    HospitalRecordTreatVO getById(@Param("treatId") Long treatId);

    // 获取某病人的全部治疗记录
    List<HospitalRecordTreatVO> getTreatsByPatient(@Param("patientId") Long patientId);

    // 获取某医生的全部治疗记录
    List<HospitalRecordTreatVO> getTreatsByDoctor(@Param("docId") Long docId);

    // 获取某次住院期间的治疗记录（outTime 为空表示仍在院）
    List<HospitalRecordTreatVO> getTreatsByAdmission(@Param("patientId") Long patientId, @Param("inTime") String inTime, @Param("outTime") String outTime);

    // 新增treat信息（treat_id 由数据库自增生成）
    @Insert("insert into hospital_record_treat (patient_id, doc_id, treat_time, diagnosis, plan) VALUES (#{patientId},#{docId},#{treatTime},#{diagnosis},#{plan})")
    @Options(useGeneratedKeys = true, keyProperty = "treatId")
    int createTreat(HospitalRecordTreatVO hospitalRecordTreatVO);

    // 修改treat信息
    @Update("update hospital_record_treat set patient_id = #{patientId}, doc_id = #{docId}, treat_time = #{treatTime}, diagnosis = #{diagnosis}, plan = #{plan} where treat_id = #{treatId}")
    int updateTreat(HospitalRecordTreatVO hospitalRecordTreatVO);
}
