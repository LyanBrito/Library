package com.library.entity;

import com.library.dto.user.UserReq;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Card card;
    @OneToMany(mappedBy = "user")
    private List<Borrow> borrows = new ArrayList<>();

    public User(UserReq req) {
        this.name = req.getName();
        this.email = req.getEmail();
        this.password = req.getPassword();
    }
}
