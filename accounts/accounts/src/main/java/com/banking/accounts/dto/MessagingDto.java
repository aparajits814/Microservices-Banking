package com.banking.accounts.dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessagingDto {

    private Long accountNumber;

    private String name;

    private String email;

    private String mobileNumber;
}
