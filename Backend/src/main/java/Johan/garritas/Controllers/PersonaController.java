package Johan.garritas.Controllers;

import Johan.garritas.Entities.Persona;
import Johan.garritas.Services.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garras/personas")
@CrossOrigin(value = "http://localhost:5173")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping
    public List<Persona> listarPersonas(){
        return personaService.listarPersonas();
    }

    @PostMapping
    public void agregarPersona(@RequestBody Persona persona){
        personaService.agregarPersona(persona);
    }

    @PutMapping
    public void editarPersona(@RequestBody Persona persona){
        personaService.agregarPersona(persona);
    }

    @DeleteMapping("/{idPersona}")
    public void eliminarPersona(@PathVariable Integer idPersona){
        personaService.eliminarPersona(idPersona);
    }
}
