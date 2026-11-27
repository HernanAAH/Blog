package com.tdcfinal.blogonline.mapper;

import com.tdcfinal.blogonline.dto.AuthorDTO;
import com.tdcfinal.blogonline.dto.PostDTO;
import com.tdcfinal.blogonline.models.Author;
import com.tdcfinal.blogonline.models.Post;
import com.tdcfinal.blogonline.models.UserSec;

public class Mapper {

    public static AuthorDTO toDTO(Author author){
        return AuthorDTO.builder()
                .nombre(author.getNombre())
                .apellido(author.getApellido())
                .bibliografia(author.getBibliografia())
                .userId(author.getUser().getId())
                .build();
    }

    public static Author toEntity(AuthorDTO authorDTO, UserSec user){
        return Author.builder()
                .nombre(authorDTO.getNombre())
                .apellido(authorDTO.getApellido())
                .bibliografia(authorDTO.getBibliografia())
                .user(user)
                .build();
    }

    public static PostDTO toDTO(Post post){
        return PostDTO.builder()
                .titulo(post.getTitulo())
                .contenido(post.getContenido())
                .fecha(post.getFecha())
                .authorId(post.getAuthor().getId())
                .authorApellido(post.getAuthor().getApellido())
                .authorNombre(post.getAuthor().getNombre())
                .build();
    }

    public static Post toEntity(PostDTO dto, Author author){
        return Post.builder()
                .titulo(dto.getTitulo())
                .contenido(dto.getContenido())
                .fecha(dto.getFecha())
                .author(author)
                .build();
    }
}
