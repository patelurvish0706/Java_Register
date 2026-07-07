package com.urvish0706.RegisterValidation.repository;

import com.urvish0706.RegisterValidation.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {

    Boolean existsByEmail(String email);

}
