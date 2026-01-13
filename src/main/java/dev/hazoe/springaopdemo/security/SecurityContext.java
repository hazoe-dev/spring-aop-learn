package dev.hazoe.springaopdemo.security;

public class SecurityContext {

    private SecurityContext(){
        throw new IllegalStateException("SecurityContext class");
    }

    // demo hardcode
    public static UserPrincipal getCurrentUser() {
        return new UserPrincipal(1001, "hazoe");
    }
}
