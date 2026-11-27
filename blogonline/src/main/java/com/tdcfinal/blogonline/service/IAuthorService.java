package com.tdcfinal.blogonline.service;

import java.util.List;

import com.tdcfinal.blogonline.dto.AuthorDTO;
import com.tdcfinal.blogonline.models.Author;

public interface IAuthorService {

    public List<Author> getAll();

    public Author getById(Long id);

    public AuthorDTO save(AuthorDTO author);

    public void delete(Long id);
}
