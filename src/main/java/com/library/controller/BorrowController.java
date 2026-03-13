package com.library.controller;

import com.library.dto.borrow.BorrowReq;
import com.library.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {
    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @GetMapping("/show")
    public ResponseEntity<?> showAll(){
        return ResponseEntity.ok(borrowService.showAllBorrows());
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<?> showById(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.getBorrowById(id));
    }

    @PostMapping("/create/{user_id}")
    public ResponseEntity<?> create(@Valid @RequestBody BorrowReq req, @PathVariable Long user_id) {
        return ResponseEntity.ok(borrowService.createBorrow(req, user_id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@Valid @RequestBody BorrowReq req, @PathVariable Long id){
        return ResponseEntity.ok(borrowService.updateBorrow(req, id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(borrowService.deleteBorrowById(id));
    }
}

