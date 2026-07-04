package com.banking.accounts.service;

import com.banking.accounts.dto.CustomerDetailsDto;

public interface CustomerService {

    CustomerDetailsDto getCustomerDetails(String mobileNumber);

}
