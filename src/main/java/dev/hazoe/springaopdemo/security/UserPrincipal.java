package dev.hazoe.springaopdemo.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserPrincipal {
    private int userId;
    private String username;
}
