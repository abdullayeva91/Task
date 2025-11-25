package com.task.task.service;

import com.task.task.dto.PetRequestDto;
import com.task.task.dto.PetResponseDto;
import com.task.task.exceptions.custom.PetNotFoundException;
import com.task.task.mapper.PetMapper;
import com.task.task.model.Pet;
import com.task.task.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PetService {
private final PetRepository petRepository;
private final PetMapper petMapper;

    public PetService(PetRepository petRepository, PetMapper petMapper) {
        this.petRepository = petRepository;
        this.petMapper = petMapper;
    }
    public List<PetResponseDto> getAllPets(){
        return petRepository.findAll().stream()
                .map(petMapper::toDto)
                .collect(Collectors.toList());
    }
    public Pet getPetById(Long id){
        return petRepository.findById(id)
                .orElseThrow(()->new PetNotFoundException("Pet not found"));
    }

    public PetResponseDto addPet(PetRequestDto petDto){
        Pet pet = petMapper.toEntity(petDto);
        petRepository.save(pet);
        return petMapper.toDto(pet);
    }
    public PetResponseDto updatePet(Long id, PetRequestDto petDto){
        Pet existingPet = petRepository.findById(id)
                .orElseThrow(()->new PetNotFoundException("Pet not found"));
        existingPet.setName(petDto.getName());
        existingPet.setAge(petDto.getAge());
        existingPet.setSpecies(petDto.getSpecies());
        existingPet.setVaccinated(petDto.isVaccinated());
        existingPet.setAvailable(petDto.isAvailable());
        petRepository.save(existingPet);
        return petMapper.toDto(existingPet);
    }

    public void deletePet(Long id){
        if (!petRepository.existsById(id)){
            throw new PetNotFoundException("Pet not found");
        }
        petRepository.deleteById(id);
    }
}
