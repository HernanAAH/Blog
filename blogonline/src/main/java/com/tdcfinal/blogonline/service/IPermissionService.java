package com.tdcfinal.blogonline.service;

import java.util.List;
import java.util.Optional;

import com.tdcfinal.blogonline.models.Permission;

public interface IPermissionService {

    public List<Permission> findAll();

    public Optional<Permission> findById(Long id);

    public Permission save(Permission permission);

    public void deleteById(Long id);

    public Permission update(Permission permission);


}
