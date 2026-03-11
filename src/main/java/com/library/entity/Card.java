package com.library.entity;

import com.library.dto.card.CardReq;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long card_id;
    @Column(nullable = false)
    private LocalDate emission_date;
    @Column(nullable = false)
    private boolean isValid;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Card(CardReq req) {
        this.emission_date = req.getEmission_date();
        this.isValid = req.isValid();
    }
}
