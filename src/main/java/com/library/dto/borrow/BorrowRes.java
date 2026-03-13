package com.library.dto.borrow;

import com.library.dto.user.UserRes;
import com.library.entity.Borrow;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BorrowRes {
    private LocalDate borrow_date;
    private LocalDate retrieve_date;
    private UserRes user;

    public BorrowRes(Borrow borrow, UserRes res) {
        this.borrow_date = borrow.getBorrow_date();
        this.retrieve_date = getRetrieve_date();
        this.user = res;
    }
}
