package com.hrd.practicespringjwt.repository;



import com.hrd.practicespringjwt.model.entity.AppUser;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AppUserRepository {

    @Results(id = "userMapper", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "fullName", column = "full_name"),
            @Result(property = "roles", column = "user_id",
                many = @Many(select = "getAllRolesByUserId")
            )

    })
    @Select("""
        SELECT * FROM app_users
        WHERE email = #{email}
    """)
    AppUser findUserByEmail(String email);


    @Select("""
        SELECT role_name FROM roles r
        INNER JOIN user_role ur 
        ON r.role_id = ur.role_id
        WHERE user_id = #{userId}
    """)
    List<String> getAllRolesByUserId(Integer userId);

    @ResultMap("userMapper")
    @Select("""
                INSERT INTO app_users(full_name, email, password) 
                VALUES( #{user.fullName}, #{user.email}, #{user.password})
                RETURNING *
            """)
    AppUser saveUser(@Param("user") AppUser appUser);

    @ResultMap("userMapper")
    @Select("""
        SELECT * FROM app_users
        WHERE full_name = #{fullName};
    """)
    AppUser findUserByName(String fullName);
}
