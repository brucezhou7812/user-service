package com.example.userservice.dao;

import com.example.userservice.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.repository.query.Param;
import java.util.List;

@Mapper
public interface UserMapper {
    void insertUser(@Param("name") String name);
    void batchInsertUsers(@Param("names") List<String> names);
    User getUserById(@Param("id") Long id);
    List<User> getAllUsers();
    List<User> getUsersWithPagination(@Param("offset") int offset, @Param("limit") int limit);
    List<User> getUsersWithPaginationWithCursor(@Param("lastId") Long lastId, @Param("limit") int limit);
    void updateUser(@Param("id") Long id, @Param("name") String name);
    void deleteUser(@Param("id") Long id);
}
