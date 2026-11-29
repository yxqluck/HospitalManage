package com.projects.manage.mapper;

import com.projects.manage.DTO.HospitalDoctorPageReq;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorPatientVO;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface HospitalDoctorMapper {

    // 获取分页数据
    List<HospitalDoctorVO> getDoctorPage(@Param("req") HospitalDoctorPageReq req, @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    // 获取满足分页的数据总数
    Long countPage(@Param("req") HospitalDoctorPageReq req);

    // 获取医生列表，status 为空时查询全部
    List<HospitalDoctorVO> getDoctorList(@Param("status") Integer status);

    // 使用docId查找
    HospitalDoctorVO getById(@Param("docId") Long docId);

    // 新增doctor信息（doc_id 由数据库自增生成）
    @Insert("insert into hospital_doctor (doc_name, gender, title, phone, dept, status) VALUES (#{docName},#{gender},#{title},#{phone},#{dept},#{status})")
    @Options(useGeneratedKeys = true, keyProperty = "docId")
    int createDoctor(HospitalDoctorVO hospitalDoctorVO);

    // 修改doctor信息
    @Update("update hospital_doctor set doc_name = #{docName}, gender = #{gender}, title = #{title}, phone = #{phone}, dept = #{dept}, status = #{status} where doc_id = #{docId} and deleted = 0")
    int updateDoctor(HospitalDoctorVO hospitalDoctorVO);

    // 删除doctor信息（软删除）
    @Update("update hospital_doctor set deleted = 1 where doc_id = #{docId} and deleted = 0")
    int deleteDoctor(@Param("docId") Long docId);

    // 统计医生的治疗记录数，用于删除校验
    @Select("select count(*) from hospital_record_treat where doc_id = #{docId}")
    int countTreatByDoc(@Param("docId") Long docId);

    // 获取医生负责过的病人（按治疗次数、最近治疗时间汇总）
    List<HospitalDoctorPatientVO> getDoctorPatients(@Param("docId") Long docId);
}
