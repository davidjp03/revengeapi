package com.glowup.revengeapi.controllers;

import com.glowup.revengeapi.dto.BullyDTO;
import com.glowup.revengeapi.dto.BullyMapper;
import com.glowup.revengeapi.models.Bully;
import com.glowup.revengeapi.models.Clique;
import com.glowup.revengeapi.services.IBullyService;
import com.glowup.revengeapi.services.ICliqueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bullies")
public class BullyController {

    @Autowired
    private IBullyService bullyService;

    @Autowired
    private ICliqueService cliqueService;

    @GetMapping("/")
    public List<BullyDTO> getAllBullies() {
        return bullyService.getAll()
                .stream()
                .map(BullyMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BullyDTO> getBullyById(@PathVariable Long id) {
        Bully bully = bullyService.getById(id);
        if (bully == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(BullyMapper.toDTO(bully));
    }

    @PostMapping("/")
    public ResponseEntity<?> addBully(@RequestBody @Valid BullyDTO bullyDTO) {
        Clique clique = cliqueService.getById(bullyDTO.cliqueId());
        if (clique == null) {
            return ResponseEntity.badRequest().body("Clique no encontrado");
        }
        Bully bully = BullyMapper.toEntity(bullyDTO, clique);
        bullyService.create(bully);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBully(@PathVariable Long id, @RequestBody @Valid BullyDTO bullyDTO) {
        Clique clique = cliqueService.getById(bullyDTO.cliqueId());
        if (clique == null) {
            return ResponseEntity.badRequest().body("Clique no encontrado");
        }
        Bully updatedBully = BullyMapper.toEntity(bullyDTO, clique);
        bullyService.update(id, updatedBully);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBully(@PathVariable Long id) {
        bullyService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-clique/{cliqueId}")
    public List<BullyDTO> getBulliesByClique(@PathVariable Long cliqueId) {
        return bullyService.getByClique(cliqueId)
                .stream()
                .map(BullyMapper::toDTO)
                .collect(Collectors.toList());
    }
}
