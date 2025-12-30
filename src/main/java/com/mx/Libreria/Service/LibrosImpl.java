package com.mx.Libreria.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.mx.Libreria.Dao.LibrosDao;
import com.mx.Libreria.Dao.AutorDao;
import com.mx.Libreria.Dominio.Libros;
import com.mx.Libreria.Dominio.Autor;
import com.mx.Libreria.Dto.LibrosDto;
import com.mx.Respuesta.Respuesta;

@Service
public class LibrosImpl implements LibrosMetodos {

	@Autowired
	LibrosDao librosDao;

	@Autowired
	AutorDao autorDao;

	@Override
	public Respuesta guardar(LibrosDto dto) {
		// 1. VALIDACIÓN PREVIA: El ID del autor no puede ser nulo
		if (dto.getIdAutor() == null) {
			return new Respuesta("Error: Se requiere el 'idAutor' para guardar el libro", false, null);
		}

		// 2. BUSCAR AUTOR
		Autor autorEncontrado = autorDao.findById(dto.getIdAutor()).orElse(null);

		// 3. VALIDAR EXISTENCIA DEL AUTOR
		if (autorEncontrado == null) {
			return new Respuesta("Error: El autor con ID " + dto.getIdAutor() + " no existe.", false, null);
		}

		// 4. VALIDAR PRECIO Y GUARDAR
		if (dto.getPrecio() > 100) {
			Libros libro = new Libros();
			libro.setTitulo(dto.getTitulo());
			libro.setGenero(dto.getGenero());
			libro.setPrecio(dto.getPrecio());
			libro.setEditorial(dto.getEditorial());
			libro.setFechaPublicacion(dto.getFechaPublicacion());
			libro.setEstado(dto.getEstado());

			// Asignar la relación
			libro.setAutor(autorEncontrado);

			librosDao.save(libro);

			return new Respuesta("Libro guardado y asociado al autor: " + autorEncontrado.getNombre(), true, libro);
		} else {
			return new Respuesta("El libro no cumple el rango de precio (mayor a 100)", false, null);
		}
	}

	@Override
	public Respuesta listar() {
		List<Libros> lista = (List<Libros>) librosDao.findAll();
		if (!lista.isEmpty()) {
			return new Respuesta("La lista contiene", true, lista);
		} else {
			return new Respuesta("La lista esta vacia", false, null);
		}
	}

	@Override
	public Respuesta buscar(Integer id) {
		Libros libBuscar = librosDao.findById(id).orElse(null);
		if (libBuscar != null) {
			return new Respuesta("Se encontro el libro", true, libBuscar);
		}
		return new Respuesta("No existe el libro a buscar", false, null);
	}

	@Override
	public Respuesta editar(LibrosDto dto) {
		Libros libroExistente = librosDao.findById(dto.getId()).orElse(null);

		if (libroExistente == null) {
			return new Respuesta("Error: El libro con ID " + dto.getId() + " no existe.", false, null);
		}

		Autor autorEncontrado = autorDao.findById(dto.getIdAutor()).orElse(null);
		if (autorEncontrado == null) {
			return new Respuesta("Error: El autor destino con ID " + dto.getIdAutor() + " no existe.", false, null);
		}

		if (dto.getPrecio() > 100) {
			libroExistente.setTitulo(dto.getTitulo());
			libroExistente.setGenero(dto.getGenero());
			libroExistente.setPrecio(dto.getPrecio());
			libroExistente.setEditorial(dto.getEditorial());
			libroExistente.setFechaPublicacion(dto.getFechaPublicacion());
			libroExistente.setEstado(dto.getEstado());
			libroExistente.setAutor(autorEncontrado);

			librosDao.save(libroExistente);

			return new Respuesta("Libro editado correctamente", true, libroExistente);
		} else {
			return new Respuesta("El libro no cumple el rango de precio (mayor a 100)", false, null);
		}
	}

	@Override
	public Respuesta eliminar(Integer id) {
		if (librosDao.existsById(id)) {
			librosDao.deleteById(id);
			return new Respuesta("Se elimino el libro", true, null);
		} else {
			return new Respuesta("No se encontro el id del libro a eliminar", false, null);
		}
	}
}