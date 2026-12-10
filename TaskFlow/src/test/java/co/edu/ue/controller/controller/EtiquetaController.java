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
import co.edu.ue.entities.Etiqueta;
import co.edu.ue.service.EtiquetaService;

@RestController
public class EtiquetaController {

    @Autowired
    private EtiquetaService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/etiquetas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Etiqueta>> getEtiquetas() {
        return new ResponseEntity<>(service.getListEtiqueta(), HttpStatus.OK);
    }

    @PostMapping(value = "/etiquetas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Etiqueta>> postEtiqueta(@RequestBody Etiqueta etiqueta) {
        return new ResponseEntity<>(service.saveEtiqueta(etiqueta), HttpStatus.CREATED);
    }

    @PutMapping(value = "/etiquetas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Etiqueta> putEtiqueta(@RequestBody Etiqueta etiqueta) {
        Etiqueta updated = service.updateEtiqueta(etiqueta);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/etiquetas-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Etiqueta>> deleteEtiqueta(@RequestParam("code") int code) {
        Etiqueta removed = service.removeEtiqueta(code);
        if (removed == null) return new ResponseEntity<>(service.getListEtiqueta(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListEtiqueta(), HttpStatus.ACCEPTED);
    }
}
