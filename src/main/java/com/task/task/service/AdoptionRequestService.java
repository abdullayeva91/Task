package com.task.task.service;

import com.task.task.dto.AdopterResponseDto;
import com.task.task.dto.AdoptionRequestDto;
import com.task.task.dto.AdoptionResponseDto;
import com.task.task.exceptions.custom.AdopterHasRequestsException;
import com.task.task.exceptions.custom.AdopterNotFoundException;
import com.task.task.mapper.AdoptionRequestMapper;
import com.task.task.model.AdoptionRequest;
import com.task.task.repository.AdoptionRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdoptionRequestService {
    private final AdoptionRequestRepository adoptionRequestRepository;
    private final AdoptionRequestMapper adoptionRequestMapper;

    public AdoptionRequestService(AdoptionRequestRepository adoptionRequestRepository, AdoptionRequestMapper adoptionRequestMapper) {
        this.adoptionRequestRepository = adoptionRequestRepository;
        this.adoptionRequestMapper = adoptionRequestMapper;
    }
    public List<AdoptionResponseDto> findAll(){
        return adoptionRequestRepository.findAll().stream()
                .map(adoptionRequestMapper::toDto)
                .collect(Collectors.toList());
    }
    public AdoptionRequest findById(Long id){
        return adoptionRequestRepository.findById(id)
                .orElseThrow(()->new AdopterHasRequestsException("Adoption Request not found"));
    }
    public AdoptionResponseDto addAdoptionRequest(AdoptionRequestDto adoptionDto){
        AdoptionRequest adoptionRequest = adoptionRequestMapper.toEntity(adoptionDto);
        adoptionRequestRepository.save(adoptionRequest);
        return adoptionRequestMapper.toDto(adoptionRequest);
    }
    public AdoptionResponseDto updateAdoptionRequest(Long id, AdoptionRequestDto adoptionDto){
        AdoptionRequest existingAdoptionRequest = adoptionRequestRepository.findById(id)
                .orElseThrow(()->new AdopterHasRequestsException("Adoption Request not found"));
        existingAdoptionRequest.setRequestDate(adoptionDto.getRequestDate());
        existingAdoptionRequest.setStatus(adoptionDto.getStatus());
        adoptionRequestRepository.save(existingAdoptionRequest);
        return adoptionRequestMapper.toDto(existingAdoptionRequest);
    }
    public void deleteAdoptionRequest(long id){
        if (!adoptionRequestRepository.existsById(id)){
            throw new AdopterNotFoundException("Adoption Request not found");
        }
        adoptionRequestRepository.deleteById(id);
    }
}
