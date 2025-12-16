package com.restaurant.service;

import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

	private Set<String> authMembers;
    
    @PostConstruct
    public void init() {
        authMembers = new HashSet<>(); 
        authMembers.add("Member1");
        authMembers.add("Member2");
        authMembers.add("Member3");
        authMembers.add("Member4");
        authMembers.add("Member5");
        authMembers.add("Member6");
        authMembers.add("Member7");
        authMembers.add("Member8");
    }
    
    public boolean isAuthorized(String username) {
        return authMembers.contains(username.toLowerCase());
    }
    
    public Set<String> getAuthorizedUsers() {
        return new HashSet<>(authMembers);
    }
}
