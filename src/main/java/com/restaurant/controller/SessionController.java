package com.restaurant.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.restaurant.entity.PickRestaurantDTO;
import com.restaurant.entity.RestaurantDTO;
import com.restaurant.entity.SessionDTO;
import com.restaurant.entity.SessionStateDTO;
import com.restaurant.service.SessionService;
import com.restaurant.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus; 
import javax.validation.Valid;

@RestController
@RequestMapping("/api/sessions")
@CrossOrigin(origins = "*")
public class SessionController {

	@Autowired
    private SessionService sessionService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/create")
    public ResponseEntity<?> createSession(@Valid @RequestBody RestaurantDTO request) {
        String submittedBy = request.getSubmittedBy().trim();
        
        if (!userService.isAuthorized(submittedBy)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("User '" + submittedBy + "' is not authorized to create sessions");
        }
        
        SessionDTO session = sessionService.createSession(submittedBy);
        return ResponseEntity.ok(session);
    }
    
    @GetMapping("/{sessionCode}")
    public ResponseEntity<?> getSession(@PathVariable String sessionCode) {
    	SessionDTO session = sessionService.getSession(sessionCode);
        if (session == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Session not found");
        }
        return ResponseEntity.ok(session);
    }
    
    @PostMapping("/{sessionCode}/restaurants")
    public ResponseEntity<?> addRestaurant(
            @PathVariable String sessionCode,
            @Valid @RequestBody RestaurantDTO request) {
        try {
        	SessionDTO session = sessionService.addRestaurant(
                sessionCode, 
                request.getRestrntName().trim(),
                request.getSubmittedBy().trim() 
            );
            return ResponseEntity.ok(session);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    
    @PostMapping("/{sessionCode}/pick")
    public ResponseEntity<?> pickRandomRestaurant(
            @PathVariable String sessionCode,
            @Valid @RequestBody PickRestaurantDTO request) { 
        try {
            SessionDTO session = sessionService.pickRestaurant(
                sessionCode, 
                request.getUserName().trim()
            );
            return ResponseEntity.ok(session);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getAllSessions() {
        return ResponseEntity.ok(sessionService.getAllSessions());
    }
    
}
