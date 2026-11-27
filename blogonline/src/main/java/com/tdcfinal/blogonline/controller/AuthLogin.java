package com.tdcfinal.blogonline.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tdcfinal.blogonline.dto.AuthLoginRequestDTO;
import com.tdcfinal.blogonline.dto.AuthResponseDTO;
import com.tdcfinal.blogonline.service.UserDetailsServiceIMP;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping("/auth")
public class AuthLogin {

    @Autowired 
    private UserDetailsServiceIMP userDetailsService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthLoginRequestDTO userReq) {
        return new ResponseEntity<>(this.userDetailsService.loginUser(userReq), HttpStatus.OK);
    }
    
}
