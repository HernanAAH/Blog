package com.tdcfinal.blogonline.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdcfinal.blogonline.dto.AuthorDTO;
import com.tdcfinal.blogonline.mapper.Mapper;
import com.tdcfinal.blogonline.models.Author;
import com.tdcfinal.blogonline.models.UserSec;
import com.tdcfinal.blogonline.repository.AuthorRepository;
import com.tdcfinal.blogonline.repository.UserSecRepository;

@Service 
public class AuthorService implements IAuthorService{

    @Autowired 
    private UserSecRepository userRepo;

    @Autowired 
    private AuthorRepository authorRepo;

    @Override
    public List<Author> getAll() {
        return authorRepo.findAll();
    }

    @Override
    public Author getById(Long id) {
        return authorRepo.findById(id).orElseGet(null);
    }

    @Override
    public AuthorDTO save(AuthorDTO dto) {
        UserSec user = userRepo.findById(dto.getUserId())
        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Author author = Mapper.toEntity(dto, user);

        return Mapper.toDTO(authorRepo.save(author));
    }

    @Override
    public void delete(Long id) {
        authorRepo.deleteById(id);
    }

}
