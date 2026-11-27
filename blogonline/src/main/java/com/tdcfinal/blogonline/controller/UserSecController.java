package com.tdcfinal.blogonline.controller;

import com.tdcfinal.blogonline.service.RoleService;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tdcfinal.blogonline.models.Role;
import com.tdcfinal.blogonline.models.UserSec;
import com.tdcfinal.blogonline.service.IUserSecService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping("/users")
public class UserSecController {

    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;
    
    @Autowired 
    private IUserSecService userService;

    UserSecController(RoleService roleService, PasswordEncoder passwordEncoder) {
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<List<UserSec>> findAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<UserSec> findUserById(@PathVariable Long id) {
        Optional<UserSec> user = userService.findById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    @PostMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserSec> createUser(@RequestBody UserSec user) {
               
        Set<Role> roleList = new HashSet<>();
        Role readRole;

        for(Role role:user.getRoleList()){
            readRole = roleService.findById(role.getId()).orElse(null);
            if(readRole != null){
                roleList.add(readRole);
            }
        }

        if(!roleList.isEmpty()){
            user.setRoleList(roleList);
            user.setPassword(passwordEncoder.encode(user.getPassword()));

            UserSec newUser = userService.save(user);
            return ResponseEntity.ok(newUser);

        }
        return null;
    }
    
}
