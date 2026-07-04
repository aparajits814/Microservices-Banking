package com.banking.loans.service;

import com.banking.loans.constants.LoansConstants;
import com.banking.loans.dto.LoansDto;
import com.banking.loans.entity.Loans;
import com.banking.loans.exception.LoanAlreadyExistsException;
import com.banking.loans.exception.ResourceNotFoundException;
import com.banking.loans.mapper.LoansMapper;
import com.banking.loans.repository.LoansRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoansServiceImpl implements LoansService{

    private LoansRepository loansRepository;
    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> optionalLoans= loansRepository.findByMobileNumber(mobileNumber);
        if(optionalLoans.isPresent()){
            throw new LoanAlreadyExistsException("Loan Already Exists for the mobile Number:"+mobileNumber);
        }
        Loans loan=createNewLoan(mobileNumber);
        loansRepository.save(loan);
    }

    private Loans createNewLoan(String mobileNumber){
        Loans loan = new Loans();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        loan.setLoanNumber(Long.toString(randomLoanNumber));
        loan.setMobileNumber(mobileNumber);
        loan.setLoanType(LoansConstants.HOME_LOAN);
        loan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        loan.setAmountPaid(0);
        loan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        loan.setCreatedBy("SYSTEM");
        loan.setCreatedAt(LocalDateTime.now());
        return loan;
    }

    @Override
    public LoansDto fetchLoan(String mobileNumber) {
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "Mobile Number",mobileNumber)
        );
        return LoansMapper.mapToLoansDto(loans, new LoansDto());

    }

    @Override
    public boolean updateLoan(LoansDto loansDto) {
        Loans loans = loansRepository.findByLoanNumber(loansDto.getLoanNumber()).orElseThrow(
                ()-> new ResourceNotFoundException("Loan","Loan Number", loansDto.getLoanNumber())
        );
        LoansMapper.mapToLoans(loansDto,loans);
        loansRepository.save(loans);
        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Loan","Mobile Number",mobileNumber)
        );
        loansRepository.deleteById(loans.getLoanId());
        return true;
    }
}

