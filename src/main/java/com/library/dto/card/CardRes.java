package com.library.dto.card;
import com.library.entity.Card;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CardRes {
    private LocalDate emission_date;
    private boolean isValid;

    public CardRes(Card card) {
        this.emission_date = card.getEmission_date();
        this.isValid = card.isValid();
    }
}
