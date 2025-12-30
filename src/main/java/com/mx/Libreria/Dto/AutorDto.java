package com.mx.Libreria.Dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class AutorDto {
    private Integer id;
    private String nombre;
    private String app;
    private String nacionalidad;
    private LocalDate fechaNac;
    private String generoLiterario;
    private String email;
    private String telefono;
    
}