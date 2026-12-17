package com.example.banking.service.impl;

import com.example.banking.dto.LoanDTO;
import com.example.banking.entity.Loan;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.LoanRepository;
import com.example.banking.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private LoanRepository loanRepository;

    private LoanDTO toDTO(Loan loan) {
        LoanDTO dto = new LoanDTO();
        dto.setId(loan.getId());
        dto.setCustomerId(loan.getCustomerId());
        dto.setLoanType(loan.getLoanType());
        dto.setAmount(loan.getAmount());
        dto.setInterestRate(loan.getInterestRate());
        dto.setTenureYears(loan.getTenureYears());
        dto.setStartDate(loan.getStartDate());
        dto.setEndDate(loan.getEndDate());
        return dto;
    }

    private Loan toEntity(LoanDTO dto) {
        Loan loan = new Loan();
        loan.setCustomerId(dto.getCustomerId());
        loan.setLoanType(dto.getLoanType());
        loan.setAmount(dto.getAmount());
        loan.setInterestRate(dto.getInterestRate());
        loan.setTenureYears(dto.getTenureYears());
        loan.setStartDate(dto.getStartDate());
        loan.setEndDate(dto.getEndDate());
        return loan;
    }

    @Override
    public LoanDTO create(LoanDTO dto) {
        Loan loan = loanRepository.save(toEntity(dto));
        return toDTO(loan);
    }

    @Override
    public LoanDTO getById(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found with id: " + id));
        return toDTO(loan);
    }

    @Override
    public List<LoanDTO> getAll() {
        return loanRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LoanDTO update(Long id, LoanDTO dto) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found with id: " + id));
        loan.setCustomerId(dto.getCustomerId());
        loan.setLoanType(dto.getLoanType());
        loan.setAmount(dto.getAmount());
        loan.setInterestRate(dto.getInterestRate());
        loan.setTenureYears(dto.getTenureYears());
        loan.setStartDate(dto.getStartDate());
        loan.setEndDate(dto.getEndDate());
        return toDTO(loanRepository.save(loan));
    }

    @Override
    public void delete(Long id) {
        loanRepository.deleteById(id);
    }
}
