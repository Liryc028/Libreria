package com.mx.Libreria.Dominio;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "LIBROS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Libros {
	// Atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // <--- ¡AGREGA ESTO!
	Integer id;
	String titulo;
	String genero;
	Double precio;
	String Editorial;
	@Column(name = "FECHA_PUBLICACION")
	LocalDate fechaPublicacion;
	@Column(name = "NUM_PAGINAS")
	Integer numPaginas;
	String estado;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_AUTOR")
	private Autor autor;

}
