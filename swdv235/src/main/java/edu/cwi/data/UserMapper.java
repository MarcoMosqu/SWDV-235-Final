package edu.cwi.data;

import org.apache.ibatis.annotations.*;
import java.util.List;

public interface UserMapper {
    @Select("SELECT user_id as userId, username, '' as password, email, first_name, last_name, role FROM users")
    List<User> getAllUsers();

    @Select("SELECT user_id as userId, username, password, email, first_name, last_name, role FROM users WHERE user_id = #{id}")
    User getById(int id);

    @Select("SELECT user_id AS userId, username, password, email, first_name, last_name, role FROM users WHERE username = #{username}")
    User getByUsername(String username);

    @Insert("INSERT INTO users (username, password, email, first_name, last_name, role) VALUES (#{username}, #{password}, #{email}, #{firstName}, #{lastName}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "userId")
    int insert(User user);

    @Update("UPDATE users SET username = #{username}, password = #{password}, email = #{email}, first_name = #{firstName}, last_name = #{lastName}, role = #{role} WHERE user_id = #{id}")
    int update(User user);

    @Delete("DELETE FROM users WHERE user_id = #{userId}")
    int delete(int id);

    @Select(" SELECT * FROM users WHERE email = #{email}")
    User getByEmail(String email);

    @Select(" SELECT user_id AS userId, username, email, first_name AS firstName, last_name AS lastName, role FROM users ORDER BY user_id DESC")
    List<User> getAllUsersForManagement();

}