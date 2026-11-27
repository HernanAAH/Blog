package com.tdcfinal.blogonline.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor
public class PostDTO {

    private Long id;
    private String titulo;
    private String contenido;
    private LocalDate fecha;
    private Long authorId;
    private String authorNombre;
    private String authorApellido;
}
