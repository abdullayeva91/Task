package com.task.task.controller;

import com.task.task.dto.PetRequestDto;
import com.task.task.dto.PetResponseDto;
import com.task.task.model.Pet;
import com.task.task.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }
    @GetMapping
    public ResponseEntity<List<PetResponseDto>> getAllPets(){
        return ResponseEntity.ok(petService.getAllPets());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable Long id){
        return ResponseEntity.ok(petService.getPetById(id));
    }
    @PostMapping
    public ResponseEntity<PetResponseDto>addPet(@Valid @RequestBody PetRequestDto petDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.addPet(petDto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<PetResponseDto> updatePet(@PathVariable Long id,@Valid @RequestBody PetRequestDto petDto){
        return ResponseEntity.ok(petService.updatePet(id,petDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Pet> deletePet(@PathVariable Long id){
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }
}
