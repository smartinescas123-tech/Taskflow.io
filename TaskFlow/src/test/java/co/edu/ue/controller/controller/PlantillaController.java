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
import co.edu.ue.entities.Plantilla;
import co.edu.ue.service.PlantillaService;

@RestController
public class PlantillaController {

    @Autowired
    private PlantillaService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/plantillas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Plantilla>> getPlantillas() {
        return new ResponseEntity<>(service.getListPlantilla(), HttpStatus.OK);
    }

    @PostMapping(value = "/plantillas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Plantilla>> postPlantilla(@RequestBody Plantilla plantilla) {
        return new ResponseEntity<>(service.savePlantilla(plantilla), HttpStatus.CREATED);
    }

    @PutMapping(value = "/plantillas", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Plantilla> putPlantilla(@RequestBody Plantilla plantilla) {
        Plantilla updated = service.updatePlantilla(plantilla);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/plantillas-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Plantilla>> deletePlantilla(@RequestParam("code") int code) {
        Plantilla removed = service.removePlantilla(code);
        if (removed == null) return new ResponseEntity<>(service.getListPlantilla(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListPlantilla(), HttpStatus.ACCEPTED);
    }
}
