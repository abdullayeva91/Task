package com.task.task.controller;

import com.task.task.dto.AdoptionRequestDto;
import com.task.task.dto.AdoptionResponseDto;
import com.task.task.model.AdoptionRequest;
import com.task.task.service.AdoptionRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/adoption_requests")
public class AdoptionRequestController {
    private final AdoptionRequestService adoptionRequestService;
    public AdoptionRequestController(AdoptionRequestService adoptionRequestService) {
        this.adoptionRequestService = adoptionRequestService;
    }
    @GetMapping
    public ResponseEntity<AdoptionRequestDto> getAllAdoption(){
        return ResponseEntity.ok((AdoptionRequestDto) adoptionRequestService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<AdoptionRequest> getAdopterById(@PathVariable Long id){
        return ResponseEntity.ok(adoptionRequestService.findById(id));

    }
    @PostMapping
    public ResponseEntity<AdoptionResponseDto> addAdoption(@Valid @RequestBody AdoptionRequestDto adoptionRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(adoptionRequestService.addAdoptionRequest(adoptionRequestDto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<AdoptionResponseDto> updateAdoption(@PathVariable Long id,@Valid @RequestBody AdoptionRequestDto adoptionRequestDto){
        return ResponseEntity.ok(adoptionRequestService.updateAdoptionRequest(id, adoptionRequestDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<AdoptionRequest> deleteAdoption(@PathVariable Long id){
        adoptionRequestService.deleteAdoptionRequest(id);
        return ResponseEntity.noContent().build();
    }
}
