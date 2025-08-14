package com.smash.mapper;

import com.smash.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper{

    @Select("SELECT id, username, password, role FROM user WHERE username = #{username}")
    public User getUserByUsername(String username);

    @Insert("INSERT INTO `user` (username, password, role)" +
            "VALUES (#{username}, #{password}, #{role})")
    public int insert(User user);
}
