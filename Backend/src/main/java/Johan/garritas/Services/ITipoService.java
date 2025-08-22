package Johan.garritas.Services;

import Johan.garritas.Entities.Tipo;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ITipoService {

    List<Tipo> listarTipos();
    void agregarTipo(Tipo tipo);
    ResponseEntity<?> eliminarTipo(Integer idTipo);
}