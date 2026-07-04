package com.banking.accounts.service;

import com.banking.accounts.dto.*;
import com.banking.accounts.entity.Accounts;
import com.banking.accounts.entity.Customer;
import com.banking.accounts.exceptions.ResourceNotFoundException;
import com.banking.accounts.mapper.AccountsMapper;
import com.banking.accounts.mapper.CustomerMapper;
import com.banking.accounts.repository.AccountsRepository;
import com.banking.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService{

    private AccountsRepository accountsRepository;

    private CustomerRepository customerRepository;

    private LoansFeignClient loansFeignClient;

    private CardsFeignClient cardsFeignClient;

    @Override
    public CustomerDetailsDto getCustomerDetails(String mobileNumber) {
        Optional<Customer> customerOptional = customerRepository.findByMobileNumber(mobileNumber);

        if(customerOptional.isEmpty()){
            throw new ResourceNotFoundException("Customer","Mobile Number",mobileNumber);
        }

        Optional<Accounts> accountsOptional = accountsRepository.findByCustomerId(customerOptional.get().getCustomerId());

        if(accountsOptional.isEmpty()){
            throw new ResourceNotFoundException("Account","Mobile Number",mobileNumber);
        }

        AccountsDto accountsDto = AccountsMapper.mapToAccountsDto(accountsOptional.get(),new AccountsDto());

        CustomerDetailsDto customerDetailsDto = new CustomerDetailsDto();

        customerDetailsDto.setMobileNumber(mobileNumber);

        customerDetailsDto.setAccounts(accountsDto);

        ResponseEntity<LoansDto> loansResponseEntity = loansFeignClient.fetchLoanDetails(mobileNumber);

        customerDetailsDto.setLoans(loansResponseEntity.getBody());

        ResponseEntity<CardsDto> cardsResponseEntity = cardsFeignClient.getCardDetails(mobileNumber);

        customerDetailsDto.setCards(cardsResponseEntity.getBody());

        return customerDetailsDto;
    }
}
