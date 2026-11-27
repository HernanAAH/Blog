package com.tdcfinal.blogonline.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Table(name = "author")
public class Author {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    private String bibliografia;

    @OneToOne 
    @JoinColumn(name = "users_id")
    private UserSec user;

    @OneToMany(mappedBy = "author")
    private List<Post> listPosts;

}
