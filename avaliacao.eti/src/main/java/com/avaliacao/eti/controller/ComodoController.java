package com.avaliacao.eti.controller;

import com.avaliacao.eti.domain.Comodo;
import com.avaliacao.eti.service.ComodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/comodos")
@RequiredArgsConstructor
public class ComodoController {

    private final ComodoService service;

    @GetMapping
    public ResponseEntity<List<Comodo>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/unlinked")
    public ResponseEntity<List<Comodo>> findAllUnlinked() {

        return ResponseEntity.ok(service.findAllUnlinked());
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody Comodo newComodo) {

        Long idSaved = service.save(newComodo);

        final URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(idSaved)
                .toUri();

        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody Comodo newComodo) {

        service.update(id, newComodo);

        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}
