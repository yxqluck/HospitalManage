package com.projects.manage.mapper;

import com.projects.manage.DO.HospitalUserDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface HospitalUserMapper {

    @Select("""
            SELECT user_id, username, password, nickname, role, doctor_id, status, deleted, create_time
            FROM hospital_user
            WHERE username = #{username} AND deleted = 0
            LIMIT 1
            """)
    HospitalUserDO findByUsername(@Param("username") String username);

    @Select("""
            SELECT user_id, username, password, nickname, role, doctor_id, status, deleted, create_time
            FROM hospital_user
            WHERE user_id = #{userId} AND deleted = 0
            """)
    HospitalUserDO findById(@Param("userId") Long userId);
}
