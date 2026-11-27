package com.tdcfinal.blogonline.service;

import java.util.List;
import java.util.Optional;

import com.tdcfinal.blogonline.models.UserSec;

public interface IUserSecService {

    public List<UserSec> findAll();

    public Optional<UserSec> findById(Long id);

    public UserSec save(UserSec user);

    public void deleteById(Long id);

    public UserSec update(UserSec user);
}
