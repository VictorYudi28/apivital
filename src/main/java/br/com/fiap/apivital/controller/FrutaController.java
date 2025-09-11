package br.com.fiap.apivital.controller;

import br.com.fiap.apivital.entity.Fruta;
import br.com.fiap.apivital.services.FrutaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping(value = "/frutas")
public class FrutaController {

    @Autowired
    private FrutaService service;

    @PostMapping
    public ResponseEntity<Fruta> create(@RequestBody Fruta obj){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Fruta> getId(@PathVariable Long id){
        return ResponseEntity.ok().body(service.getId(id));
    }

    @GetMapping
    public ResponseEntity<List<Fruta>> getAll(){
        return ResponseEntity.ok().body(service.getAll());
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Fruta> update(@PathVariable Long id, @RequestBody Fruta obj){
        obj.setId(id);
        return ResponseEntity.ok().body(service.update(obj));
    }

}
