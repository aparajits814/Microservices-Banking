package com.banking.accounts.service;

import com.banking.accounts.constants.AccountsConstants;
import com.banking.accounts.dto.AccountsDto;
import com.banking.accounts.dto.CustomerDto;
import com.banking.accounts.dto.MessagingDto;
import com.banking.accounts.entity.Accounts;
import com.banking.accounts.entity.Customer;
import com.banking.accounts.exceptions.CustomerAlreadyExistsException;
import com.banking.accounts.exceptions.ResourceNotFoundException;
import com.banking.accounts.mapper.AccountsMapper;
import com.banking.accounts.mapper.CustomerMapper;
import com.banking.accounts.repository.AccountsRepository;
import com.banking.accounts.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AccountsServiceImpl implements AccountsService {

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private MessageProducer messageProducer;


    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());

        Optional<Customer> customerOptional = customerRepository.findByMobileNumber(customerDto.getMobileNumber());

        if(customerOptional.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already registered with given mobileNumber "
                    +customerDto.getMobileNumber());
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("SYSTEM");
        Customer customerSaved = customerRepository.save(customer);
        Accounts createdAccount = createNewAccount(customerSaved);
        createdAccount.setCreatedAt(LocalDateTime.now());
        createdAccount.setCreatedBy("SYSTEM");

        accountsRepository.save(createdAccount);

        MessagingDto messagingDto = new MessagingDto();
        messagingDto.setAccountNumber(createdAccount.getAccountNumber());
        messagingDto.setName(customerDto.getName());
        messagingDto.setEmail(customerDto.getEmail());

        messageProducer.publish(messagingDto);


    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Optional<Customer> customerOptional = customerRepository.findByMobileNumber(mobileNumber);

        if(customerOptional.isEmpty()){
            throw new ResourceNotFoundException("Customer","Mobile Number",mobileNumber);
        }

        Optional<Accounts> accountsOptional = accountsRepository.findByCustomerId(customerOptional.get().getCustomerId());

        if(accountsOptional.isEmpty()){
            throw new ResourceNotFoundException("Account","Mobile Number",mobileNumber);
        }

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customerOptional.get(),new CustomerDto());

        AccountsDto accountsDto = AccountsMapper.mapToAccountsDto(accountsOptional.get(),new AccountsDto());

        customerDto.setAccountsDto(accountsDto);

        return customerDto;
    }

    @Override
    @Transactional
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if(accountsDto!=null){
            Optional<Accounts> accountsOptional = accountsRepository.findById(accountsDto.getAccountNumber());
            if(accountsOptional.isEmpty()){
                throw new ResourceNotFoundException("Account","Account Number", accountsDto.getAccountType());
            }
            Accounts accounts = AccountsMapper.mapToAccounts(accountsDto,accountsOptional.get());
            accountsRepository.save(accounts);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {

        Optional<Customer> customerOptional = customerRepository.findByMobileNumber(mobileNumber);
        if(customerOptional.isEmpty()){
            throw new ResourceNotFoundException("Customer","Mobile Number",mobileNumber);
        }
        Customer customer = customerOptional.get();

        customerRepository.deleteById(customer.getCustomerId());

        accountsRepository.deleteByCustomerId(customer.getCustomerId());

        return true;
    }

    private Accounts createNewAccount(Customer customer) {
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        return newAccount;
    }
}
