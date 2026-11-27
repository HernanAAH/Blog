package com.tdcfinal.blogonline.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tdcfinal.blogonline.models.Author;

public interface AuthorRepository extends JpaRepository<Author, Long>{

}
