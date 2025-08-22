package Johan.garritas.Services;

import Johan.garritas.Entities.Usuario;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IUsuarioService {
    List<Usuario> listarUsuarios();
    void agregarUsuario(Usuario usuario);
    ResponseEntity<?> eliminarUsuario(Integer idUsuario);
}
