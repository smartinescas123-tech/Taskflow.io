package co.edu.ue.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import co.edu.ue.entities.EtiquetaUsuario;
import co.edu.ue.service.EtiquetaUsuarioService;

@RestController
public class EtiquetaUsuarioController {

    @Autowired
    private EtiquetaUsuarioService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/etiquetas-usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<EtiquetaUsuario>> getEtiquetasUsuarios() {
        return new ResponseEntity<>(service.getListEtiquetaUsuario(), HttpStatus.OK);
    }

    @PostMapping(value = "/etiquetas-usuarios", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<EtiquetaUsuario>> postEtiquetaUsuario(@RequestBody EtiquetaUsuario etiquetaUsuario) {
        return new ResponseEntity<>(service.saveEtiquetaUsuario(etiquetaUsuario), HttpStatus.CREATED);
    }

    @PutMapping(value = "/etiquetas-usuarios", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EtiquetaUsuario> putEtiquetaUsuario(@RequestBody EtiquetaUsuario etiquetaUsuario) {
        EtiquetaUsuario updated = service.updateEtiquetaUsuario(etiquetaUsuario);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/etiquetas-usuarios-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<EtiquetaUsuario>> deleteEtiquetaUsuario(@RequestParam("code") int code) {
        EtiquetaUsuario removed = service.removeEtiquetaUsuario(code);
        if (removed == null) return new ResponseEntity<>(service.getListEtiquetaUsuario(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListEtiquetaUsuario(), HttpStatus.ACCEPTED);
    }
}
