package Johan.garritas.Services;

import Johan.garritas.Entities.Usuario;
import Johan.garritas.Repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService implements IUsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarUsuarios(){
        var usuarios = usuarioRepository.findAll();

        return usuarios;
    }

    public void agregarUsuario(Usuario usuario){
        usuarioRepository.save(usuario);
    }

    public ResponseEntity<?> eliminarUsuario(Integer idUsuario){

        if (usuarioRepository.countByPersona_IdPersona(idUsuario) > 0){
            return new ResponseEntity<>("Hay una persona asociada", HttpStatus.CONFLICT);
        }
        usuarioRepository.deleteById(idUsuario);
        return new ResponseEntity<>("Eliminado", HttpStatus.OK);
    }

    public Boolean loginUsuario(String correo, String contraseña){
        return usuarioRepository.findByCorreoAndContraseña(correo, contraseña).isPresent();
    }
}
