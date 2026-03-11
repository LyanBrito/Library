package com.library.service;

import com.library.dto.user.UserReq;
import com.library.dto.user.UserRes;
import com.library.entity.User;
import com.library.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;

    }

    public String create(UserReq req) {
        User user = new User(req);
        userRepo.save(user);
        return "user";
    }

    public List<User> showAll(){
        List<User> users = userRepo.findAll();
        List<UserRes> userResponseDTO = new ArrayList<>();

        for (User user : users) {
            userResponseDTO.add(new UserRes(user));
        }
        return users;
    }

    public UserRes getById(Long id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return new UserRes(user);
    }

    public String update(UserReq req, Long id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        userRepo.save(user);
        return "Updated Successfully";
    }

    public String deleteById(Long id) {
        User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return "Deleted Successfully";
        } else {
            return "User not found";
        }
    }

}
