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
import co.edu.ue.entities.UsuarioTarea;
import co.edu.ue.service.UsuarioTareaService;

@RestController
public class UsuarioTareaController {

    @Autowired
    private UsuarioTareaService service;

    @CrossOrigin(origins = "*")
    @GetMapping(value = "/usuarios-tareas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioTarea>> getUsuariosTareas() {
        return new ResponseEntity<>(service.getListUsuarioTarea(), HttpStatus.OK);
    }

    @PostMapping(value = "/usuarios-tareas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioTarea>> postUsuarioTarea(@RequestBody UsuarioTarea usuarioTarea) {
        return new ResponseEntity<>(service.saveUsuarioTarea(usuarioTarea), HttpStatus.CREATED);
    }

    @PutMapping(value = "/usuarios-tareas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioTarea> putUsuarioTarea(@RequestBody UsuarioTarea usuarioTarea) {
        UsuarioTarea updated = service.updateUsuarioTarea(usuarioTarea);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/usuarios-tareas-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioTarea>> deleteUsuarioTarea(@RequestParam("code") int code) {
        UsuarioTarea removed = service.removeUsuarioTarea(code);
        if (removed == null) return new ResponseEntity<>(service.getListUsuarioTarea(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListUsuarioTarea(), HttpStatus.ACCEPTED);
    }
}
