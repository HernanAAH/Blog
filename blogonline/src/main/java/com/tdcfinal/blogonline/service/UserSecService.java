package com.tdcfinal.blogonline.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdcfinal.blogonline.models.UserSec;
import com.tdcfinal.blogonline.repository.UserSecRepository;

@Service 
public class UserSecService implements IUserSecService{

    @Autowired 
    private UserSecRepository userRepo;

    @Override
    public List<UserSec> findAll() {
        return userRepo.findAll();
    }

    @Override
    public Optional<UserSec> findById(Long id) {
        return userRepo.findById(id);
    }

    @Override
    public UserSec save(UserSec user) {
        return userRepo.save(user);
    }

    @Override
    public void deleteById(Long id) {
        userRepo.deleteById(id);
    }

    @Override
    public UserSec update(UserSec user) {
        return userRepo.save(user);
    }

}
