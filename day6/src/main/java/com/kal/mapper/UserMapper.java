package com.kal.mapper;

import com.kal.model.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    User findUserByNameAndPwd(User user);
    void updateLastLoginTime(@Param("uid") int uid);
}
