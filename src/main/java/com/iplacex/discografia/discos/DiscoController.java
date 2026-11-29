package com.iplacex.discografia.discos;

import com.iplacex.discografia.artistas.IArtistaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DiscoController {

    private final IDiscoRepository discoRepository;
    private final IArtistaRepository artistaRepository;

    public DiscoController(IDiscoRepository discoRepository,
                           IArtistaRepository artistaRepository) {
        this.discoRepository = discoRepository;
        this.artistaRepository = artistaRepository;
    }

    @PostMapping(value = "/disco",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Disco> crear(@RequestBody Disco disco) {

        if (!artistaRepository.existsById(disco.getIdArtista())) {
            return ResponseEntity.badRequest().build();
        }

        return new ResponseEntity<>(
                discoRepository.save(disco), HttpStatus.CREATED);
    }

    @GetMapping(value = "/discos",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> listar() {
        System.out.println("CONSULTANDO COLECCION DISCOS");
        return ResponseEntity.ok(discoRepository.findAll());
    }

    @GetMapping(value = "/disco/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Disco> buscar(@PathVariable String id) {
        return discoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping(value = "/artista/{id}/discos",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> buscarPorArtista(
            @PathVariable String id) {

        if (!artistaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                discoRepository.findDiscosByIdArtista(id));
    }
}