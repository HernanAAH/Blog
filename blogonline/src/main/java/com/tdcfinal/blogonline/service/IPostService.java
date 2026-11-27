package com.tdcfinal.blogonline.service;

import java.util.List;

import com.tdcfinal.blogonline.dto.PostDTO;
import com.tdcfinal.blogonline.models.Post;

public interface IPostService {

    public List<Post> getAll();

    public Post getById(Long id);

    public PostDTO save(PostDTO post);

    public void delete(Long id);
}
