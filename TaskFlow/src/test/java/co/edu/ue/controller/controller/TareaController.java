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
import co.edu.ue.entities.Tarea;
import co.edu.ue.service.TareaService;

@RestController
public class TareaController {

    @Autowired
    private TareaService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/tareas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Tarea>> getTareas() {
        return new ResponseEntity<>(service.getListTarea(), HttpStatus.OK);
    }

    @PostMapping(value = "/tareas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Tarea>> postTarea(@RequestBody Tarea tarea) {
        return new ResponseEntity<>(service.saveTarea(tarea), HttpStatus.CREATED);
    }

    @PutMapping(value = "/tareas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Tarea> putTarea(@RequestBody Tarea tarea) {
        Tarea updated = service.updateTarea(tarea);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/tareas-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Tarea>> deleteTarea(@RequestParam("code") int code) {
        Tarea removed = service.removeTarea(code);
        if (removed == null) return new ResponseEntity<>(service.getListTarea(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListTarea(), HttpStatus.ACCEPTED);
    }
}
