package examen.vidaLaboralreal.Service;

import java.util.List;

import examen.vidaLaboralreal.model.Persona;

public interface PersonaService {

    public Persona buscarPersonaPorId(Persona Long);

    public List<Persona> buscarTodasLasPersonas(Persona persona);

    public Persona crearPersona(Persona persona);

    public Persona actualizarPersona(Persona Long);

    public void eliminarPersonaPorId(Persona Long);

    public List<Persona> buscarPorDni(Persona Long);

}