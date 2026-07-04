package com.banking.message.dto;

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
