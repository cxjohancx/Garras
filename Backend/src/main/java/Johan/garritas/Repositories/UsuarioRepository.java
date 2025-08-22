package Johan.garritas.Repositories;


import Johan.garritas.Entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Integer countByTipo_IdTipo(Integer idTipo);
    Integer countByPersona_IdPersona(Integer idPersona);
    Optional<Usuario> findByCorreoAndContraseña(String correo, String contraseña);
}
