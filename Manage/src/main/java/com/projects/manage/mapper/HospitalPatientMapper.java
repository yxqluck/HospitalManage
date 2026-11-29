package com.projects.manage.mapper;

import com.projects.manage.DTO.HospitalPatientPageReq;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface HospitalPatientMapper {

    // 获取分页数据
    List<HospitalPatientVO> getPatientPage(@Param("req") HospitalPatientPageReq req, @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    // 获取满足分页的数据总数
    Long countPage(@Param("req") HospitalPatientPageReq req);

    // 获取全部病人信息
    List<HospitalPatientVO> getPatientList();

    // 使用patientId查找
    HospitalPatientVO getById(@Param("patientId") Long patientId);

    // 新增patient信息（patient_id 由数据库自增生成）
    @Insert("insert into hospital_patient (room_id, patient_name, gender, address, phone) VALUES (#{roomId},#{patientName},#{gender},#{address},#{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "patientId")
    int createPatient(HospitalPatientVO hospitalPatientVO);

    // 修改patient信息
    @Update("update hospital_patient set room_id = #{roomId}, patient_name = #{patientName}, gender = #{gender}, address = #{address}, phone = #{phone} where patient_id = #{patientId} and deleted = 0")
    int updatePatient(HospitalPatientVO hospitalPatientVO);

    // 删除patient信息（软删除）
    @Update("update hospital_patient set deleted = 1 where patient_id = #{patientId} and deleted = 0")
    int deletePatient(@Param("patientId") Long patientId);
}
