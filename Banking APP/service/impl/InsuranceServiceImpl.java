package com.example.banking.service.impl;

import com.example.banking.dto.InsuranceDTO;
import com.example.banking.entity.Insurance;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.InsuranceRepository;
import com.example.banking.service.InsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InsuranceServiceImpl implements InsuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    private InsuranceDTO toDTO(Insurance insurance) {
        InsuranceDTO dto = new InsuranceDTO();
        dto.setId(insurance.getId());
        dto.setCustomerId(insurance.getCustomerId());
        dto.setPolicyType(insurance.getPolicyType());
        dto.setSumInsured(insurance.getSumInsured());
        dto.setStartDate(insurance.getStartDate());
        dto.setEndDate(insurance.getEndDate());
        dto.setPremium(insurance.getPremium());
        dto.setProvider(insurance.getProvider());
        return dto;
    }

    private Insurance toEntity(InsuranceDTO dto) {
        Insurance insurance = new Insurance();
        insurance.setCustomerId(dto.getCustomerId());
        insurance.setPolicyType(dto.getPolicyType());
        insurance.setSumInsured(dto.getSumInsured());
        insurance.setStartDate(dto.getStartDate());
        insurance.setEndDate(dto.getEndDate());
        insurance.setPremium(dto.getPremium());
        insurance.setProvider(dto.getProvider());
        return insurance;
    }

    @Override
    public InsuranceDTO create(InsuranceDTO dto) {
        Insurance insurance = insuranceRepository.save(toEntity(dto));
        return toDTO(insurance);
    }

    @Override
    public InsuranceDTO getById(Long id) {
        Insurance insurance = insuranceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance not found with id: " + id));
        return toDTO(insurance);
    }

    @Override
    public List<InsuranceDTO> getAll() {
        return insuranceRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public InsuranceDTO update(Long id, InsuranceDTO dto) {
        Insurance insurance = insuranceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance not found with id: " + id));

        insurance.setCustomerId(dto.getCustomerId());
        insurance.setPolicyType(dto.getPolicyType());
        insurance.setSumInsured(dto.getSumInsured());
        insurance.setStartDate(dto.getStartDate());
        insurance.setEndDate(dto.getEndDate());
        insurance.setPremium(dto.getPremium());
        insurance.setProvider(dto.getProvider());

        return toDTO(insuranceRepository.save(insurance));
    }

    @Override
    public void delete(Long id) {
        insuranceRepository.deleteById(id);
    }
}
