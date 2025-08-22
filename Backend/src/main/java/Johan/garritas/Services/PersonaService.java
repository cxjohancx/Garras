package Johan.garritas.Services;

import Johan.garritas.Entities.Persona;
import Johan.garritas.Repositories.PersonaRepository;
import Johan.garritas.Repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService implements IPersonaService{
    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Persona> listarPersonas() {
        var personas = personaRepository.findAll();
        return personas;
    }

    @Override
    public void agregarPersona(Persona persona) {

        personaRepository.save(persona);
    }

    @Override
    public ResponseEntity<?> eliminarPersona(Integer idPersona) {
            personaRepository.deleteById(idPersona);
            return new ResponseEntity<>("Eliminado", HttpStatus.OK);
    }
}
