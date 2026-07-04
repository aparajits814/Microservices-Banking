package com.banking.accounts.controller;


import com.banking.accounts.dto.CustomerDetailsDto;
import com.banking.accounts.dto.CustomerDto;
import com.banking.accounts.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/api",produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@AllArgsConstructor
public class CustomerController {

    private CustomerService customerService;

    @GetMapping("/fetchCustomer")
    public ResponseEntity<CustomerDetailsDto> fetchCustomerDetails(@RequestParam
                                                                    String mobileNumber){

        CustomerDetailsDto customerDetailsDto = customerService.getCustomerDetails(mobileNumber);

        return new ResponseEntity<CustomerDetailsDto>(customerDetailsDto, HttpStatus.OK);

    }
}
