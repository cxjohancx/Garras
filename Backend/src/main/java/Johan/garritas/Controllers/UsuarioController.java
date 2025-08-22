package Johan.garritas.Controllers;

import Johan.garritas.Entities.Usuario;
import Johan.garritas.Repositories.UsuarioRepository;
import Johan.garritas.Services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/garras/usuarios")
@CrossOrigin(value = "http://localhost:5173")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listarUsuarios(){
        return usuarioService.listarUsuarios();
    }

    @PostMapping
    public void agregarUsuario(@RequestBody Usuario usuario){
        usuarioService.agregarUsuario(usuario);
    }

    @PutMapping
    public void editarUsuario(@RequestBody Usuario usuario){
        usuarioService.agregarUsuario(usuario);
    }

    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Integer idUsuario){
        return usuarioService.eliminarUsuario(idUsuario);
    }

    @PostMapping("/login")
    public boolean loginUsuario(@RequestBody Usuario usuario) {
        boolean loginExitoso = usuarioService.loginUsuario(usuario.getCorreo(), usuario.getContraseña());

        return loginExitoso;
    }

}
