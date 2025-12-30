package com.mx.Libreria.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Libreria.Dominio.Libros;

@Repository
public interface LibrosDao extends JpaRepository<Libros, Integer>{

}
