package com.banking.accounts.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDetailsDto {

    private String mobileNumber;

    private AccountsDto accounts;

    private LoansDto loans;

    private CardsDto cards;

}
