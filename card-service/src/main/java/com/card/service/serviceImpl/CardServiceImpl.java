package com.card.service.serviceImpl;

import com.card.service.entity.Card;
import com.card.service.repo.CardRepository;
import com.card.service.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardServiceImpl implements CardService {

    @Autowired
    private CardRepository cardRepository;

    @Override
    public Card createCard(Card card) {
        return cardRepository.save(card);
    }

    @Override
    public Card getCardById(Long cardId) {
        Optional<Card> card = cardRepository.findById(cardId);
        return card.orElseThrow(() -> new RuntimeException("Card not found with ID: " + cardId));
    }

    @Override
    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    @Override
    public Card updateCard(Long cardId, Card cardDetails) {
        Card existingCard = getCardById(cardId);

        existingCard.setCardType(cardDetails.getCardType());
        existingCard.setIssueDate(cardDetails.getIssueDate());
        existingCard.setExpiryDate(cardDetails.getExpiryDate());
        existingCard.setCvv(cardDetails.getCvv());
        existingCard.setStatus(cardDetails.getStatus());
        existingCard.setAccountId(cardDetails.getAccountId());

        return cardRepository.save(existingCard);
    }

    @Override
    public void deleteCard(Long cardId) {
        Card existingCard = getCardById(cardId);
        cardRepository.delete(existingCard);
    }
}
