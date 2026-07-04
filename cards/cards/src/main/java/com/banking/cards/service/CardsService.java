package com.banking.cards.service;

import com.banking.cards.dto.CardsDto;

public interface CardsService {
    void createCard(String mobileNumber);

    CardsDto fetchCard(String mobileNumber);

    boolean updateCard(CardsDto cardsDto);

    boolean deleteCard(String mobileNumber);
}
