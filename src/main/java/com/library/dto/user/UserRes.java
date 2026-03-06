package com.library.dto.user;

import com.library.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserRes {
    private String name;
    private String email;

    public UserRes(User user) {
        this.name = user.getName();
        this.email = user.getEmail();
    }
}

