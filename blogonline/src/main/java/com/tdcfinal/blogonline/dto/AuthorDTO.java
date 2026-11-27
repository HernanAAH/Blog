package com.tdcfinal.blogonline.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor
public class AuthorDTO {

    private String nombre;
    private String apellido;
    private String bibliografia;
    private Long userId;
}
