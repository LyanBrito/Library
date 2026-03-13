package com.library.entity;

import com.library.dto.borrow.BorrowReq;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private LocalDate borrow_date;
    @Column(nullable = false)
    private LocalDate retrieve_date;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Borrow(BorrowReq req) {
        this.borrow_date = LocalDate.now();
        this.retrieve_date = req.getRetrieve_date();
    }
}
