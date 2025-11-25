package com.task.task.service;

import com.task.task.dto.AdopterRequestDto;
import com.task.task.dto.AdopterResponseDto;
import com.task.task.exceptions.custom.AdopterNotFoundException;
import com.task.task.mapper.AdopterMapper;
import com.task.task.model.Adopter;
import com.task.task.repository.AdopterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdopterService {
    private final AdopterRepository adopterRepository;
    public final AdopterMapper adopterMapper;

    public AdopterService(AdopterRepository adopterRepository, AdopterMapper adopterMapper) {
        this.adopterRepository = adopterRepository;
        this.adopterMapper = adopterMapper;
    }
    public List<AdopterResponseDto> findAll(){
        return adopterRepository.findAll().stream()
                .map(adopterMapper::toDto)
                .collect(Collectors.toList());
    }
    public Adopter findById(Long id){
        return adopterRepository.findById(id)
                .orElseThrow(()->new AdopterNotFoundException("Adopter not found"));
    }
    public AdopterResponseDto addAdopter(AdopterRequestDto adopterDto){
        Adopter adopter = adopterMapper.toEntity(adopterDto);
        adopterRepository.save(adopter);
        return adopterMapper.toDto(adopter);
    }
    public AdopterResponseDto updateAdopter(Long id, AdopterRequestDto adopterDto){
        Adopter existingAdopter = adopterRepository.findById(id)
                .orElseThrow(()->new AdopterNotFoundException("Adopter not found"));
        existingAdopter.setFullName(adopterDto.getFullName());
        existingAdopter.setAddress(adopterDto.getAddress());
        existingAdopter.setEmail(adopterDto.getEmail());
        existingAdopter.setPhoneNumber(adopterDto.getPhoneNumber());
        adopterRepository.save(existingAdopter);
        return adopterMapper.toDto(existingAdopter);
    }
    public void deleteAdopter(Long id){
        if(!adopterRepository.existsById(id)){
            throw  new AdopterNotFoundException("Adopter not found");
        }
        adopterRepository.deleteById(id);
    }
}
