package com.mx.Libreria.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Libreria.Dto.AutorDto;
import com.mx.Libreria.Service.AutorMetodos;
import com.mx.Respuesta.Respuesta;

@RestController
@RequestMapping(path = "AutorWS")
@CrossOrigin
public class AutorWS {

	@Autowired
	AutorMetodos servicio; // Inyectamos la interfaz del servicio

	// --------------------------------------------------------
	// LISTAR
	// --------------------------------------------------------
	// Endpoint: http://localhost:9007/AutorWS/listar
	@GetMapping(path = "listar")
	public ResponseEntity<?> listar() {
		Respuesta response = servicio.Listar(); // Nota: En tu Impl se llama Listar con mayúscula
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
		}
	}

	// --------------------------------------------------------
	// GUARDAR
	// --------------------------------------------------------
	// Endpoint: http://localhost:9007/AutorWS/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody AutorDto dto) {
		Respuesta response = servicio.guardar(dto);
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.CREATED); // 201 Created
		} else {
			// Si falla la validación de nacionalidad
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	// --------------------------------------------------------
	// BUSCAR
	// --------------------------------------------------------
	// Endpoint: http://localhost:9007/AutorWS/buscar/1
	@GetMapping(path = "buscar/{id}")
	public ResponseEntity<?> buscar(@PathVariable("id") Integer id) {
		Respuesta response = servicio.buscar(id);
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
	}

	// --------------------------------------------------------
	// EDITAR
	// --------------------------------------------------------
	// Endpoint: http://localhost:9007/AutorWS/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody AutorDto dto) {
		Respuesta response = servicio.editar(dto);
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			// Puede fallar por ID no encontrado o nacionalidad inválida
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	// --------------------------------------------------------
	// ELIMINAR
	// --------------------------------------------------------
	// Endpoint: http://localhost:9007/AutorWS/eliminar/1
	@DeleteMapping(path = "eliminar/{id}")
	public ResponseEntity<?> eliminar(@PathVariable("id") Integer id) {
		Respuesta response = servicio.eliminar(id);
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
	}
}