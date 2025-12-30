package com.mx.Libreria.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

import com.mx.Libreria.Dao.AutorDao;
import com.mx.Libreria.Dominio.Autor;
import com.mx.Libreria.Dto.AutorDto;
import com.mx.Respuesta.Respuesta;

@Service
public class AutorImpl implements AutorMetodos {

	@Autowired
	AutorDao dao;

	@Override
	public Respuesta guardar(AutorDto dto) {

		List<String> origenValido = Arrays.asList("MEXICANA", "ESPANIOLA", "ALEMANIA");
		if (origenValido.contains(dto.getNacionalidad())) {
			Autor autor = new Autor();
			autor.setNombre(dto.getNombre());
			autor.setApellido(dto.getApp());
			autor.setNacionalidad(dto.getNacionalidad());
			autor.setFechaNac(dto.getFechaNac());
			autor.setGeneroLiterario(dto.getGeneroLiterario());
			autor.setEmail(dto.getEmail());
			autor.setTelefono(dto.getTelefono());

			dao.save(autor);

			return new Respuesta("Autor guardado exitosamente", true, autor);
		} else {
			return new Respuesta("Solo se pueden guardar libros de origen: MEXICANA', ESPANIOLA, ALEMANIA.", false,
					null);

		}
	}

	@Override
	public Respuesta buscar(Integer id) {
		Autor autorBuscar = dao.findById(id).orElse(null);
		if (autorBuscar != null) {
			return new Respuesta("Se encontro el autor", true, autorBuscar);
		} else {
			return new Respuesta("No existe el id a buscar.", false, null);
		}
	}

	@Override
	public Respuesta editar(AutorDto dto) {

		Autor autorExistente = dao.findById(dto.getId()).orElse(null);
		List<String> origenValido = Arrays.asList("MEXICANA", "ESPANIOLA", "ALEMANIA");

		if (autorExistente != null) {
			if (origenValido.contains(dto.getNacionalidad())) {

				autorExistente.setNombre(dto.getNombre());
				autorExistente.setApellido(dto.getApp());
				autorExistente.setNacionalidad(dto.getNacionalidad());
				autorExistente.setFechaNac(dto.getFechaNac());
				autorExistente.setGeneroLiterario(dto.getGeneroLiterario());
				autorExistente.setEmail(dto.getEmail());
				autorExistente.setTelefono(dto.getTelefono());

				dao.save(autorExistente);

				return new Respuesta("Autor editado exitosamente", true, autorExistente);
			} else {
				return new Respuesta("Solo se pueden guardar autores de origen: MEXICANA, ESPANIOLA, ALEMANIA.", false,
						null);
			}
		} else {
			return new Respuesta("No existe el autor con ese ID para editar", false, null);
		}
	}

	@Override
	public Respuesta eliminar(Integer id) {
		if (dao.existsById(id)) {
			dao.deleteById(id);
			return new Respuesta("Se elimino el autor.", true, null);
		}
		return new Respuesta("No se econtro el id a elimianar", false, null);
	}

	@Override
	public Respuesta Listar() {
		List<Autor> lista = (List<Autor>) dao.findAll();

		if (!lista.isEmpty()) {
			return new Respuesta("La lista contiene", true, lista);
		}
		return new Respuesta("La lista esta vacia", false, null);
	}

}