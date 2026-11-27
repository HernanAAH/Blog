package com.tdcfinal.blogonline.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tdcfinal.blogonline.models.Post;

public interface PostRepository extends  JpaRepository<Post, Long>{

}
