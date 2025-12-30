package com.mx.Libreria.Service;

import com.mx.Libreria.Dominio.Autor;
import com.mx.Libreria.Dto.AutorDto;
import com.mx.Respuesta.Respuesta;

public interface AutorMetodos {

	// CRUD basico

	// Buscar
	Respuesta buscar(Integer id);

	// Guardar
	Respuesta guardar(AutorDto dto);

	// Editar
	Respuesta editar(AutorDto dto);

	// Eliminar
	Respuesta eliminar(Integer id);

	// Lista
	Respuesta Listar();

}
