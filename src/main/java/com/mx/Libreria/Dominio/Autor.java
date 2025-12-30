package com.mx.Libreria.Dominio;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "AUTORES")
@Getter
@Setter
public class Autor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	Integer id;
	String nombre;
	String apellido;
	String nacionalidad;
	@Column(name = "FECHA_NAC")
	LocalDate fechaNac;
	@Column(name = "GENERO_LITERARIO")
	String generoLiterario;
	String email;
	String telefono;
	
	@JsonIgnore
	@OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
	private List<Libros> libro;
}
