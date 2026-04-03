package com.hrd.practicespringjwt.repository;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserRoleRepository {



    @Insert("""
        INSERT INTO user_role(user_id, role_id)
        VALUES (#{userId}, #{roleId});
    """)
    void saveUserRole(Integer userId, Integer roleId);


}
