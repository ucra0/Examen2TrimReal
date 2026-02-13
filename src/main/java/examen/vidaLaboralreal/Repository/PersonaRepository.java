package examen.vidaLaboralreal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import examen.vidaLaboralreal.model.Persona;

public interface PersonaRepository extends JpaRepository <Persona, Long>{

    List<Persona> findByDni(String dni);
}