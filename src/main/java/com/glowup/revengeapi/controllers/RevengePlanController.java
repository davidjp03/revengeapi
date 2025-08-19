package com.glowup.revengeapi.controllers;

import com.glowup.revengeapi.dto.RevengePlanDTO;
import com.glowup.revengeapi.dto.RevengePlanMapper;
import com.glowup.revengeapi.models.Bully;
import com.glowup.revengeapi.models.RevengePlan;
import com.glowup.revengeapi.services.IBullyService;
import com.glowup.revengeapi.services.IRevengePlanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/revenge-plans")
public class RevengePlanController {

    @Autowired
    private IRevengePlanService revengePlanService;

    @Autowired
    private IBullyService bullyService;

    @GetMapping("/")
    public List<RevengePlanDTO> getAllRevengePlans() {
        return revengePlanService.getAll()
                .stream()
                .map(RevengePlanMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RevengePlanDTO> getRevengePlanById(@PathVariable Long id) {
        RevengePlan revengePlan = revengePlanService.getById(id);
        if (revengePlan == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(RevengePlanMapper.toDTO(revengePlan));
    }

    @PostMapping("/")
    public ResponseEntity<?> addRevengePlan(@RequestBody @Valid RevengePlanDTO revengePlanDTO) {
        Bully bully = bullyService.getById(revengePlanDTO.bullyId());
        if (bully == null) {
            return ResponseEntity.badRequest().body("Bully no encontrado");
        }
        RevengePlan revengePlan = RevengePlanMapper.toEntity(revengePlanDTO, bully);
        revengePlanService.create(revengePlan);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRevengePlan(@PathVariable Long id, @RequestBody @Valid RevengePlanDTO revengePlanDTO) {
        Bully bully = bullyService.getById(revengePlanDTO.bullyId());
        if (bully == null) {
            return ResponseEntity.badRequest().body("Bully no encontrado");
        }
        RevengePlan updatedRevengePlan = RevengePlanMapper.toEntity(revengePlanDTO, bully);
        revengePlanService.update(id, updatedRevengePlan);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRevengePlan(@PathVariable Long id) {
        revengePlanService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-bully/{bullyId}")
    public List<RevengePlanDTO> getRevengePlansByBully(@PathVariable Long bullyId) {
        return revengePlanService.getByBully(bullyId)
                .stream()
                .map(RevengePlanMapper::toDTO)
                .collect(Collectors.toList());
    }
}
