package com.mx.Libreria.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Libreria.Dominio.Autor;

@Repository
public interface AutorDao extends JpaRepository<Autor, Integer>{

}
