package com.restaurant.service;

import org.springframework.stereotype.Service;

import com.restaurant.entity.SessionDTO;

import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SessionService {
 
	private final Map<String, SessionDTO> sessionMap = new ConcurrentHashMap<>();
    private final SecureRandom random = new SecureRandom();
    
    public SessionDTO createSession(String initiator) {
    	SessionDTO session = new SessionDTO(initiator);
        sessionMap.put(session.getSessionCode(), session);
        return session;
    }
    
    public SessionDTO getSession(String sessionCode) {
        return sessionMap.get(sessionCode);
    }
    
    public SessionDTO addRestaurant(String sessionCode, String restaurant, String submittedBy) {
    	SessionDTO session = sessionMap.get(sessionCode);
        if (session == null) {
            throw new IllegalArgumentException("Session not found");
        }
        if (session.isFinalized()) {
            throw new IllegalStateException("Session is already finalized");
        }
        session.addRestaurant(restaurant, submittedBy);
        return session;
    }
    
    public SessionDTO pickRestaurant(String sessionCode, String username) {
    	
    	SessionDTO session = sessionMap.get(sessionCode);
        
    	if (session == null) {
            throw new IllegalArgumentException("Session not found");
        }
        if (session.isFinalized()) {
            throw new IllegalStateException("Session is already finalized");
        }
        
        List<String> restaurants = session.getRestaurants();
        if (restaurants.isEmpty()) {
            throw new IllegalStateException("No restaurants available to pick from");
        }
         
        if (!session.canUserPick(username)) {
            throw new IllegalStateException(
                "Only the first submitter (" + session.getFirstSubmitter() + 
                ") can pick the restaurant"
            );
        }
        
        int randomIndex = random.nextInt(restaurants.size());
        String selected = restaurants.get(randomIndex);
        session.finalizeSession(selected);
        return session;
    }
    
    public Map<String, SessionDTO> getAllSessions() {
        return sessionMap;
    }
    
}
