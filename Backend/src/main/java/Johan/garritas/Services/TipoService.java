package Johan.garritas.Services;

import Johan.garritas.Entities.Tipo;
import Johan.garritas.Entities.Usuario;
import Johan.garritas.Repositories.TipoRepository;
import Johan.garritas.Repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoService implements ITipoService{

    @Autowired
    private TipoRepository tipoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Tipo> listarTipos() {
        var tipos = tipoRepository.findAll();
        return tipos;
    }

    @Override
    public void agregarTipo(Tipo tipo) {

        tipoRepository.save(tipo);
    }
    @Override
    public ResponseEntity<?> eliminarTipo(Integer idTipo) {

        if (usuarioRepository.countByTipo_IdTipo(idTipo) > 0){
            return new ResponseEntity<>("El tipo tiene usuarios asociados", HttpStatus.CONFLICT);
        }
        tipoRepository.deleteById(idTipo);
        return new ResponseEntity<>("Eliminado",HttpStatus.OK);
    }
}
