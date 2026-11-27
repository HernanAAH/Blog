package com.tdcfinal.blogonline.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tdcfinal.blogonline.models.Permission;

public interface PermissionRepository extends JpaRepository<Permission, Long>{

}
