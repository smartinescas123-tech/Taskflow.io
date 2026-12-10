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
import co.edu.ue.entities.Proyecto;
import co.edu.ue.service.ProyectoService;

@RestController
public class ProyectoController {

    @Autowired
    private ProyectoService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/proyectos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proyecto>> getProyectos() {
        return new ResponseEntity<>(service.getListProyecto(), HttpStatus.OK);
    }

    @PostMapping(value = "/proyectos", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proyecto>> postProyecto(@RequestBody Proyecto proyecto) {
        List<Proyecto> saved = service.saveProyecto(proyecto);
        if (saved == null) return new ResponseEntity<>(service.getListProyecto(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping(value = "/proyectos", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Proyecto> putProyecto(@RequestBody Proyecto proyecto) {
        Proyecto updated = service.updateProyecto(proyecto);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/proyectos-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proyecto>> deleteProyecto(@RequestParam("name") String name) {
        Proyecto removed = service.removeProyecto(name);
        if (removed == null) return new ResponseEntity<>(service.getListProyecto(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListProyecto(), HttpStatus.ACCEPTED);
    }
}
