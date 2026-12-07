package edu.diaz.examen_cine2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.diaz.examen_cine2.model.Actor;

public interface IActorRepository extends JpaRepository<Actor, Long>{

}
