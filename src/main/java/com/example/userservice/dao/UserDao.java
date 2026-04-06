package com.example.userservice.dao;

import com.example.userservice.model.User;
import com.example.userservice.model.UserJDBC;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {
    private final JdbcTemplate jdbcTemplate;
    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void insertUser(String name){
        String sql = "INSERT INTO users(name) VALUES(?)";
        jdbcTemplate.update(sql,name);
    }

    public void batchInsertUsers(List<String> names){
        String sql = "INSERT INTO users(name) VALUES(?)";
        jdbcTemplate.batchUpdate(sql, names, names.size(), (ps, name) -> {
            ps.setString(1,name);
        });
    }

//    public User findUserById(Long id){
//        String sql = "SELECT * FROM users WHERE id = ?";
//        return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs,rowNum) -> {
//            if (rs.next()) {
//                User user = new User();
//                user.setId(rs.getLong("id"));
//                user.setName(rs.getString("name"));
//                return user;
//            }
//            return null;
//        });
//    }
    public User findUserById(Long id){
        String sql = "SELECT * FROM users WHERE id = ?";
        try{
            return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs,rowNum) -> {
                User userJDBC = new UserJDBC();
                userJDBC.setId(rs.getLong("id"));
                userJDBC.setName(rs.getString("name"));
                return userJDBC;
            });
        }catch (EmptyResultDataAccessException e){
            throw new RuntimeException("User not found with id: " + id);
        }catch (IncorrectResultSizeDataAccessException e){
            throw new RuntimeException("Multiple users found with id: " + id);
        }
    }

    public List<User> findAllUsers() {
       String sql = "SELECT * FROM users";
       return jdbcTemplate.query(sql,(rs, rowNum) -> {
           User userJDBC = new UserJDBC();
           userJDBC.setName(rs.getString("name"));
           userJDBC.setId(rs.getLong("id"));
           return userJDBC;
       });
    }

    public List<User> findAllUsersByPage(int page, int size){
        String sql = "SELECT * FROM users LIMIT ? OFFSET ?";
        int offset = (page -1) * size;
        return jdbcTemplate.query(sql, new Object[]{size,offset}, (rs,rowNum) -> {
            UserJDBC userJDBC = new UserJDBC();
            userJDBC.setId(rs.getLong("id"));
            userJDBC.setName(rs.getString("name"));
            return userJDBC;
        });
    }

    public List<User> findAllUsersByPageCursor(int page, int size) {
        String sql = "SELECT * FROM users WHERE id > ? ORDER BY id ASC LIMIT ?";
        int offset = (page -1) * size;
        return jdbcTemplate.query(sql, new Object[]{offset,size}, (rs, rowNum) -> {
            UserJDBC userJDBC = new UserJDBC();
            userJDBC.setId(rs.getLong("id"));
            userJDBC.setName(rs.getString("name"));
            return userJDBC;
        });
    }

    public void deleteUserById(Long id){
        String sql = "DELETE FROM users where id = ?";
        jdbcTemplate.update(sql,id);
    }

    public void updateUserNameById(Long id, String name){
        String sql = "UPDATE users SET name = ? where id = ?";
        jdbcTemplate.update(sql,name,id);
    }
}
