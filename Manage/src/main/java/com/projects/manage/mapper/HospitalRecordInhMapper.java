package com.projects.manage.mapper;

import com.projects.manage.DTO.HospitalRecordInhPageReq;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface HospitalRecordInhMapper {

    // 获取分页数据
    List<HospitalRecordInhVO> getRecordPage(@Param("req") HospitalRecordInhPageReq req, @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    // 获取满足分页的数据总数
    Long countPage(@Param("req") HospitalRecordInhPageReq req);

    // 使用inhId查找
    HospitalRecordInhVO getById(@Param("inhId") Long inhId);

    // 获取在院病人一览
    List<HospitalRecordInhVO> getInHospitalList();

    // 获取住院台账
    List<HospitalRecordInhVO> getLedger(@Param("req") HospitalRecordInhPageReq req);

    // 查找病人当前在院的住院记录
    HospitalRecordInhVO getInHospitalByPatient(@Param("patientId") Long patientId);

    // 获取某病人的全部住院记录
    List<HospitalRecordInhVO> getRecordsByPatient(@Param("patientId") Long patientId);

    // 新增住院记录（inh_id 由数据库自增生成）
    @Insert("insert into hospital_record_inh (room_id, bed_id, patient_id, record_date, in_time) VALUES (#{roomId},#{bedId},#{patientId},NOW(),#{inTime})")
    @Options(useGeneratedKeys = true, keyProperty = "inhId")
    int createRecord(HospitalRecordInhVO hospitalRecordInhVO);

    // 办理出院
    @Update("update hospital_record_inh set out_time = #{outTime} where inh_id = #{inhId} and out_time is null")
    int discharge(@Param("inhId") Long inhId, @Param("outTime") String outTime);

    // 换床
    @Update("update hospital_record_inh set room_id = #{roomId}, bed_id = #{bedId} where inh_id = #{inhId}")
    int changeBed(HospitalRecordInhVO hospitalRecordInhVO);
}
