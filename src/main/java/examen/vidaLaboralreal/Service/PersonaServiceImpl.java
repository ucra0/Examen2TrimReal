package examen.vidaLaboralreal.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import examen.vidaLaboralreal.Repository.PersonaRepository;
import examen.vidaLaboralreal.model.Persona;

@Service
public class PersonaServiceImpl implements PersonaService {

    private PersonaRepository personaRepo;
    

    public PersonaServiceImpl(PersonaRepository personaRepo) {
        this.personaRepo = personaRepo;
    }


    @Override
    public Persona buscarPersonaPorId(Long id) {
        Persona persona = personaRepo.findById();
    }


    @Override
    public List<Persona> buscarTodasLasPersonas(Persona persona) {
        Persona persona = personaRepo.findAll();
    }


    @Override
    public Persona crearPersona(Persona persona) {
        Persona persona = personaRepo.save();
    }


    @Override
    public Persona actualizarPersona(Persona id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizarPersona'");
    }


    @Override
    public void eliminarPersonaPorId(Persona id) {
        Persona persona = personaRepo.deleteById();
    }


    @Override
    public Persona buscarPorDni(Persona id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorDni'");
    }


    
}