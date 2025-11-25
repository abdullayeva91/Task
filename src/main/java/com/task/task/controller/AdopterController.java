package com.task.task.controller;

import com.task.task.dto.AdopterRequestDto;
import com.task.task.dto.AdopterResponseDto;
import com.task.task.model.Adopter;
import com.task.task.service.AdopterService;
import com.task.task.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adopters")
public class AdopterController {
    private final AdopterService adopterService;
    private final PetService petService;

    public AdopterController(AdopterService adopterService, PetService petService) {
        this.adopterService = adopterService;
        this.petService = petService;
    }
    @GetMapping
    public ResponseEntity<List<AdopterResponseDto>> getAllAdopters(){
        return ResponseEntity.ok(adopterService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Adopter> getAdopterById(@PathVariable Long id){
        return ResponseEntity.ok(adopterService.findById(id));
    }
    @PostMapping
    public ResponseEntity<AdopterResponseDto> addAdopter(@Valid @RequestBody AdopterRequestDto adopterDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(adopterService.addAdopter(adopterDto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<AdopterResponseDto> updateAdopter(@PathVariable Long id, @Valid @RequestBody AdopterRequestDto adopterDto){
        return ResponseEntity.ok(adopterService.updateAdopter(id, adopterDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Adopter>deeleteAdopterById(@PathVariable Long id){
        adopterService.deleteAdopter(id);
        return ResponseEntity.noContent().build();
    }
}
