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
import co.edu.ue.entities.UsuarioProyecto;
import co.edu.ue.service.UsuarioProyectoService;

@RestController
public class UsuarioProyectoController {

    @Autowired
    private UsuarioProyectoService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/usuarios-proyectos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioProyecto>> getUsuariosProyectos() {
        return new ResponseEntity<>(service.getListUsuarioProyecto(), HttpStatus.OK);
    }

    @PostMapping(value = "/usuarios-proyectos", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioProyecto>> postUsuarioProyecto(@RequestBody UsuarioProyecto usuarioProyecto) {
        return new ResponseEntity<>(service.saveUsuarioProyecto(usuarioProyecto), HttpStatus.CREATED);
    }

    @PutMapping(value = "/usuarios-proyectos", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioProyecto> putUsuarioProyecto(@RequestBody UsuarioProyecto usuarioProyecto) {
        UsuarioProyecto updated = service.updateUsuarioProyecto(usuarioProyecto);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/usuarios-proyectos-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioProyecto>> deleteUsuarioProyecto(@RequestParam("code") int code) {
        UsuarioProyecto removed = service.removeUsuarioProyecto(code);
        if (removed == null) return new ResponseEntity<>(service.getListUsuarioProyecto(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListUsuarioProyecto(), HttpStatus.ACCEPTED);
    }
}
