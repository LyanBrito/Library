package com.library.service;

import com.library.dto.card.CardReq;
import com.library.entity.Card;
import com.library.repository.CardRepo;
import org.springframework.stereotype.Service;

@Service
public class CardService {

    private final CardRepo cardRepo;

    public CardService(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    public String newCard(CardReq req) {
        Card card = new Card(req);
        return "Card created sucefully";
    }
}
