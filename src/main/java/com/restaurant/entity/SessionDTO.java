package com.restaurant.entity;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
public class SessionDTO {
	 
	private String sessionCode;
    private String initiator;
    private String firstSubmitter;  // STRETCH GOAL 1: Track first submitter
    private List<String> restaurants;
    private String selectedRestaurant;
    private boolean finalized;
    
    public SessionDTO(String initiator) {
        this.sessionCode = generateSessionCode();
        this.initiator = initiator;
        this.restaurants = new ArrayList<>();
        this.finalized = false;
        this.firstSubmitter = null;
    }
    
    private String generateSessionCode() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    public void addRestaurant(String restaurant, String submittedBy) {
        if (!finalized) {
            restaurants.add(restaurant); 
            if (firstSubmitter == null) {
                firstSubmitter = submittedBy;
            }
        }
    }
    
    public void finalizeSession(String selected) {
        this.selectedRestaurant = selected;
        this.finalized = true;
    } 
    
    public boolean canUserPick(String username) {
        return firstSubmitter != null && 
               firstSubmitter.equalsIgnoreCase(username.trim());
    }

	public String getSessionCode() {
		return sessionCode;
	}

	public void setSessionCode(String sessionCode) {
		this.sessionCode = sessionCode;
	}

	public String getInitiator() {
		return initiator;
	}

	public void setInitiator(String initiator) {
		this.initiator = initiator;
	}

	public String getFirstSubmitter() {
		return firstSubmitter;
	}

	public void setFirstSubmitter(String firstSubmitter) {
		this.firstSubmitter = firstSubmitter;
	}

	public List<String> getRestaurants() {
		return restaurants;
	}

	public void setRestaurants(List<String> restaurants) {
		this.restaurants = restaurants;
	}

	public String getSelectedRestaurant() {
		return selectedRestaurant;
	}

	public void setSelectedRestaurant(String selectedRestaurant) {
		this.selectedRestaurant = selectedRestaurant;
	}

	public boolean isFinalized() {
		return finalized;
	}

	public void setFinalized(boolean finalized) {
		this.finalized = finalized;
	}
    
    
}
