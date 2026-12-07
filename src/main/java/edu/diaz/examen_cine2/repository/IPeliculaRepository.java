package edu.diaz.examen_cine2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.diaz.examen_cine2.model.Pelicula;

public interface IPeliculaRepository extends JpaRepository<Pelicula ,Long>{

}
