package com.card.service.service;

import com.card.service.entity.Card;

import java.util.List;

public interface CardService {
    Card createCard(Card card);
    Card getCardById(Long cardId);
    List<Card> getAllCards();
    Card updateCard(Long cardId, Card cardDetails);
    void deleteCard(Long cardId);
}
