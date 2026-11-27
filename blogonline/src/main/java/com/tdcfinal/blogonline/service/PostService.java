package com.tdcfinal.blogonline.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdcfinal.blogonline.dto.PostDTO;
import com.tdcfinal.blogonline.mapper.Mapper;
import com.tdcfinal.blogonline.models.Author;
import com.tdcfinal.blogonline.models.Post;
import com.tdcfinal.blogonline.repository.AuthorRepository;
import com.tdcfinal.blogonline.repository.PostRepository;

@Service 
public class PostService implements IPostService{

    @Autowired 
    private AuthorRepository authorRepo;

    @Autowired 
    private PostRepository postRepo;

    @Override
    public List<Post> getAll() {
        return postRepo.findAll();
    }

    @Override
    public Post getById(Long id) {
        return postRepo.findById(id).orElseGet(null);
    }

    @Override
    public PostDTO save(PostDTO dto) {
        Author author = authorRepo.findById(dto.getAuthorId())
                        .orElseThrow(() -> new RuntimeException("autor no encontrado"));

        Post post = Mapper.toEntity(dto, author);
        return Mapper.toDTO(postRepo.save(post));
    }

    @Override
    public void delete(Long id) {
        postRepo.deleteById(id);
    }

}
