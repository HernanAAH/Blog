package com.tdcfinal.blogonline.service;

import java.util.List;
import java.util.Optional;

import com.tdcfinal.blogonline.models.Role;

public interface IRoleService {

    public List<Role> findAll();

    public Optional<Role> findById(Long id);

    public Role save(Role role);

    public void deleteById(Long id);

    public Role update(Role role);
}
