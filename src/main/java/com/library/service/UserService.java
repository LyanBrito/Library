package com.library.service;

import com.library.dto.user.UserReq;
import com.library.dto.user.UserRes;
import com.library.entity.User;
import com.library.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;

    }

    public String createUser(UserReq req) {
        User user = new User(req);
        userRepo.save(user);
        return "Created user";
    }

    public List<User> showAllUsers(){
        List<User> users = userRepo.findAll();
        List<UserRes> userRes = new ArrayList<>();

        for (User user : users) {
            userRes.add(new UserRes(user));
        }
        return users;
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
