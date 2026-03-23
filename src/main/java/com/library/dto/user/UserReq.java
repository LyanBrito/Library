package com.library.dto.user;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserReq {
    @NotNull(message = "You must name the user")
    private String name;
    @NotNull(message = "You must type an email for the user")
    private String email;
    @NotNull(message = "the password my nigga")
    private String password;

}
