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
import co.edu.ue.entities.Categoria;
import co.edu.ue.service.CategoriaService;

@RestController
public class CategoriaController {

    @Autowired
    private CategoriaService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/categorias", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Categoria>> getCategorias() {
        return new ResponseEntity<>(service.getListCategoria(), HttpStatus.OK);
    }

    @PostMapping(value = "/categorias", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Categoria>> postCategoria(@RequestBody Categoria categoria) {
        return new ResponseEntity<>(service.saveCategoria(categoria), HttpStatus.CREATED);
    }

    @PutMapping(value = "/categorias", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Categoria> putCategoria(@RequestBody Categoria categoria) {
        Categoria updated = service.updateCategoria(categoria);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/categorias-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Categoria>> deleteCategoria(@RequestParam("code") int code) {
        Categoria removed = service.removeCategoria(code);
        if (removed == null) return new ResponseEntity<>(service.getListCategoria(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListCategoria(), HttpStatus.ACCEPTED);
    }
}
