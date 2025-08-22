package Johan.garritas.Controllers;

import Johan.garritas.Entities.Tipo;
import Johan.garritas.Services.TipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garras/tipos")
@CrossOrigin(value = "http://localhost:5173")
public class TipoController {

    @Autowired
    private TipoService tipoService;

    @GetMapping
    public List<Tipo> listarTipos(){
        return tipoService.listarTipos();
    }

    @PostMapping
    public void agregarTipo(@RequestBody Tipo tipo){
        tipoService.agregarTipo(tipo);
    }

    @PutMapping
    public void editarTipo(@RequestBody Tipo tipo){
        tipoService.agregarTipo(tipo);
    }

    @DeleteMapping("/{idTipo}")
    public ResponseEntity<?> eliminarTipo(@PathVariable Integer idTipo){
        return tipoService.eliminarTipo(idTipo);
    }
}
