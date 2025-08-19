package com.glowup.revengeapi.controllers;

import com.glowup.revengeapi.dto.CliqueDTO;
import com.glowup.revengeapi.dto.CliqueMapper;
import com.glowup.revengeapi.models.Clique;
import com.glowup.revengeapi.services.ICliqueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cliques")
public class CliqueController {

    @Autowired
    private ICliqueService cliqueService;

    @GetMapping("/")
    public List<CliqueDTO> getAllCliques() {
        return cliqueService.getAll()
                .stream()
                .map(CliqueMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CliqueDTO> getCliqueById(@PathVariable Long id) {
        Clique clique = cliqueService.getById(id);
        if (clique == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(CliqueMapper.toDTO(clique));
    }

    @GetMapping("/by-name/{name}")
    public ResponseEntity<CliqueDTO> getCliqueByName(@PathVariable String name) {
        Clique clique = cliqueService.getByName(name);
        if (clique == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(CliqueMapper.toDTO(clique));
    }

    @PostMapping("/")
    public ResponseEntity<?> addClique(@RequestBody @Valid CliqueDTO cliqueDTO) {
        Clique clique = CliqueMapper.toEntity(cliqueDTO);
        cliqueService.create(clique);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateClique(@PathVariable Long id, @RequestBody @Valid CliqueDTO cliqueDTO) {
        Clique updatedClique = CliqueMapper.toEntity(cliqueDTO);
        cliqueService.update(id, updatedClique);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClique(@PathVariable Long id) {
        cliqueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
