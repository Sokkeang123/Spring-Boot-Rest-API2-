package org.example.hrddemorestapi2.repository;

import org.apache.ibatis.annotations.*;
import org.example.hrddemorestapi2.model.entity.AppUser;
import org.example.hrddemorestapi2.model.request.AppUserRequest;

@Mapper
public interface AppUserRepository {

    @Results(id="appUserMapper", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "fullName", column = "full_name")
    })
    @Select("""
        INSERT INTO  app_users
        VALUES (default, #{req.username}, #{req.email}, #{req.password}, #{req.fullName})
        RETURNING * ;
    """)
    AppUser register(@Param("req") AppUserRequest request);

}
