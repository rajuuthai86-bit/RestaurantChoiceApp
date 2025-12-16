package com.restaurant.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.restaurant.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
	@Autowired
    private UserService userService;
    
    @GetMapping("/authorized")
    public ResponseEntity<?> getAuthorizedUsers() {
        return ResponseEntity.ok(userService.getAuthorizedUsers());
    }
    
    @GetMapping("/check/{username}")
    public ResponseEntity<?> checkAuthorization(@PathVariable String username) {
        boolean authorized = userService.isAuthorized(username);
        return ResponseEntity.ok(new AuthorizationResponse(username, authorized));
    }
    
    private static class AuthorizationResponse {
        public String username;
        public boolean authorized;
        
        public AuthorizationResponse(String username, boolean authorized) {
            this.username = username;
            this.authorized = authorized;
        }
    }
}
