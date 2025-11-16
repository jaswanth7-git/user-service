package com.user_service.user_service.Controllers;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserAuthController {
    @GetMapping("/")
    public String welcome() {
        return "Welcome! <a href='/oauth2/authorization/google'>Login with Google</a>";
    }

    @GetMapping("/home")
    public String home(OAuth2AuthenticationToken token) {
        return "Logged in as: " + token.getPrincipal().getAttributes().get("email")+" profile "+token.getPrincipal().getAttributes().get("profile");
    }
}
