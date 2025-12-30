package com.mx.Libreria.Dto;

import java.time.LocalDate;
import lombok.Data; // O @Getter y @Setter

@Data 
public class LibrosDto {

    private Integer id; 
    private String titulo;
    private String genero;
    private Double precio;
    private String editorial;
    private LocalDate fechaPublicacion;
    private String estado; 
    

    private Integer idAutor; 
}