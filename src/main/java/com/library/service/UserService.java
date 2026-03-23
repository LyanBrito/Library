package com.library.service;

import com.library.dto.user.UserReq;
import com.library.dto.user.UserRes;
import com.library.entity.User;
import com.library.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;

    }

    public String createUser(UserReq req) {
        if (userRepo.existsByEmail(req.getEmail().toLowerCase())) {
            return "User already exists";
        }
        User u = new User(req);
        userRepo.save(u);
        return "User successfully created";
    }

    public List<UserRes> showAllUsers() {
//        for (User user : users) {
//            userRes.add(new UserRes(user));
//        }
        List<User> users = userRepo.findAll();
        return users.stream().map(UserRes::new).toList();
    }

    public UserRes getUserById(Long id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return new UserRes(user);
    }

    public String updateUser(UserReq req, Long id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        userRepo.save(user);
        return "Updated Successfully";
    }

    public String deleteById(Long id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if (userRepo.existsById(user.getId())) {
            userRepo.deleteById(user.getId());
            return "Deleted Successfully";
        } else {
            return "User not found";
        }
    }

}
