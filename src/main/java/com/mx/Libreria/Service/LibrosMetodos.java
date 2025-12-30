package com.mx.Libreria.Service;

import com.mx.Libreria.Dominio.Libros;
import com.mx.Libreria.Dto.LibrosDto;
import com.mx.Respuesta.Respuesta;

public interface LibrosMetodos {
    Respuesta listar();
    
    // Usamos DTO porque necesitamos recibir el idAutor
    Respuesta guardar(LibrosDto dto); 
    
    Respuesta buscar(Integer id);
    Respuesta editar(LibrosDto dto);
    Respuesta eliminar(Integer id);
}
