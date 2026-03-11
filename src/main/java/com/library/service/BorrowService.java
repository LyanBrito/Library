package com.library.service;

import com.library.dto.borrow.BorrowReq;
import com.library.dto.borrow.BorrowRes;
import com.library.dto.user.UserRes;
import com.library.entity.Borrow;
import com.library.entity.User;
import com.library.repository.BorrowRepo;
import com.library.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BorrowService {
    private final BorrowRepo borrowRepo;
    private final UserRepo userRepo;

    public BorrowService(BorrowRepo borrowRepo, UserRepo userRepo) {
        this.borrowRepo = borrowRepo;
        this.userRepo = userRepo;
    }

    public List<Borrow> showAll(){
        List<Borrow> borrows = borrowRepo.findAll();
        List<BorrowRes> borrowRes = new ArrayList<>();

        for (Borrow borrow : borrows) {
            borrowRes.add(new BorrowRes(borrow));
        }
        return borrows;
    }

    public String create(BorrowReq req, Long user_id) {
        User user = userRepo.findById(user_id).orElseThrow(() -> new RuntimeException("User not found"));
        Borrow borrow = new Borrow(req);
        borrow.setUser(user);
        borrowRepo.save(borrow);

        return "user";
    }

    public BorrowRes getById(Long id) {
        Borrow borrow = borrowRepo.findById(id).orElseThrow(() -> new RuntimeException("Borrow not found"));
        return new BorrowRes(borrow);
    }

    public String update(BorrowReq req, Long id) {
        Borrow borrow = borrowRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        borrow.setBorrow_date(req.getBorrow_date());
        borrowRepo.save(borrow);
        return "Updated Successfully";
    }

    public String deleteById(Long id) {
        Borrow borrow = borrowRepo.findById(id).orElseThrow(() -> new RuntimeException("Borrow not found"));
        if (borrowRepo.existsById(id)) {
            borrowRepo.deleteById(id);
            return "Deleted Successfully";
        } else {
            return "Borrow not found";
        }
    }
}
