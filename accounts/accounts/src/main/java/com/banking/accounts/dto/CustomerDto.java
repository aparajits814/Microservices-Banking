package com.banking.accounts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CustomerDto {

    @NotEmpty(message = "Name cannot be Empty")
    private String name;

    @NotEmpty(message = "E-mail cannot be empty")
    @Email(message = "E-Mail should be Valid")
    private String email;

    @Pattern(regexp="(^$|[0-9]{10})",message = "mobileNumber must be 10 digits")
    private String mobileNumber;

    private AccountsDto accountsDto;
}
