package com.mx.Libreria.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Libreria.Dto.LibrosDto;
import com.mx.Libreria.Service.LibrosMetodos;
import com.mx.Respuesta.Respuesta;

@RestController
@RequestMapping(path = "LibrosWS")
@CrossOrigin
public class LibrosWS {

	@Autowired
	LibrosMetodos servicio; // Inyectamos la Interfaz, buena práctica

	// --------------------------------------------------------
	// LISTAR
	// --------------------------------------------------------
	@GetMapping(path = "listar")
	public ResponseEntity<?> listar() {
		Respuesta response = servicio.listar();
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
		}
	}
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody LibrosDto dto) {
		Respuesta response = servicio.guardar(dto);
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.CREATED); // 201 Created
		} else {
			// Si falla (ej. precio bajo o autor no existe), devolvemos error
			return new Respuesta(response.getMensaje(), false, null) != null 
					? new ResponseEntity<>(response, HttpStatus.BAD_REQUEST)
					: new ResponseEntity<>(response, HttpStatus.CONFLICT);
		}
	}

	// --------------------------------------------------------
	// BUSCAR
	// --------------------------------------------------------
	// Usamos @PathVariable porque tu servicio pide un Integer id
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
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody LibrosDto dto) {
		Respuesta response = servicio.editar(dto);
		
		if (response.getSuccess()) {
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

	// --------------------------------------------------------
	// ELIMINAR
	// --------------------------------------------------------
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