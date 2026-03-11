package com.library.dto.borrow;

import com.library.entity.Borrow;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BorrowReq {
    private LocalDate borrow_date;
    private LocalDate retrieve_date;

}
