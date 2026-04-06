package com.example.userservice.dao;

import com.example.userservice.model.User;
import com.example.userservice.model.UserJPA;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserDaoJPA extends JpaRepository<UserJPA,Long> {

    @Query("SELECT u FROM UserJPA u WHERE u.name like %:name% ")
    Optional<User> findByName(@Param("name")String name);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE UserJPA SET name=:name WHERE id=:id")
    @Transactional
    void updateUserNameById(@Param("id") Long id, @Param("name") String name);

    @Query("SELECT u FROM UserJPA u where u.id > :last_id")
    List<User> findNextPage(@Param("last_id") Long last_id, Pageable pageable);

}
