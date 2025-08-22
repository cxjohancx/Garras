package Johan.garritas.Services;

import Johan.garritas.Entities.Persona;
import org.apache.coyote.Response;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IPersonaService {

    List<Persona> listarPersonas();
    void agregarPersona(Persona persona);
    ResponseEntity<?> eliminarPersona(Integer idPersona);
}
