package com.library.controller;

import com.library.dto.user.UserReq;
import com.library.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/show")
    public ResponseEntity<?> showAll(){
        return ResponseEntity.ok(userService.showAll());
    }

    @GetMapping("/show/{id}")
    public ResponseEntity<?> showById(@PathVariable Long id){
        return ResponseEntity.ok(userService.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody UserReq req){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(req));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> showById(@Valid @RequestBody UserReq req, @PathVariable Long id){
        return ResponseEntity.ok(userService.update(req, id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(userService.deleteById(id));
    }

}
