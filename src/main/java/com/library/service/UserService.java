package com.library.service;

import com.library.dto.user.UserReq;
import com.library.entity.Card;
import com.library.entity.User;
import com.library.repository.BorrowRepo;
import com.library.repository.CardRepo;
import com.library.repository.UserRepo;

import java.time.LocalDate;

public class UserService {
    private final UserRepo userRepo;
    private final CardRepo cardRepo;
    private final BorrowRepo borrowRepo;

    public UserService(UserRepo userRepo, CardRepo cardRepo, BorrowRepo borrowRepo) {
        this.userRepo = userRepo;
        this.cardRepo = cardRepo;
        this.borrowRepo = borrowRepo;
    }

    public String create(UserReq req){
        User user = new User(req);
        userRepo.save(user);
        return "user";
    }

}
