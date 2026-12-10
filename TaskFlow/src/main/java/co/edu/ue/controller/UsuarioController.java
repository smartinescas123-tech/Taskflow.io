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
import co.edu.ue.entities.Usuario;
import co.edu.ue.service.UsuarioService;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioService service;
    
    @CrossOrigin(origins = "*")
    @GetMapping(value = "/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Usuario>> getUsuarios() {
        return new ResponseEntity<>(service.getListUsuario(), HttpStatus.OK);
    }

    @PostMapping(value = "/usuarios", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Usuario>> postUsuario(@RequestBody Usuario usuario) {
        return new ResponseEntity<>(service.saveUsuario(usuario), HttpStatus.CREATED);
    }

    @GetMapping(value = "/usuarios-doc", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Usuario> getUsuarioByDocument(@RequestParam("document") String document) {
        return service.getUsuarioByDocument(document)
                .map(usuario -> new ResponseEntity<>(usuario, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(value = "/usuarios", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Usuario> putUsuario(@RequestBody Usuario usuario) {
        Usuario updated = service.updateUsuario(usuario);
        if (updated == null) return new ResponseEntity<>(HttpStatus.CONFLICT);
        return new ResponseEntity<>(updated, HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/usuarios-down", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Usuario>> deleteUsuario(@RequestParam("code") int code) {
        Usuario removed = service.removeUsuario(code);
        if (removed == null) return new ResponseEntity<>(service.getListUsuario(), HttpStatus.CONFLICT);
        return new ResponseEntity<>(service.getListUsuario(), HttpStatus.ACCEPTED);
    }
}
