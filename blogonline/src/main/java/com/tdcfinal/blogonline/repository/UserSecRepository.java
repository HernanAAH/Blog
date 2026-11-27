package com.tdcfinal.blogonline.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tdcfinal.blogonline.models.UserSec;

public interface UserSecRepository extends JpaRepository<UserSec, Long>{

    Optional<UserSec> findUserEntityByUserName(String userName);
}
