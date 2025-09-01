package com.prasad.PrasadHotel.service;

import com.prasad.PrasadHotel.exception.OurException;
import com.prasad.PrasadHotel.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
     private  UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Looking up user for: " + username);
        return userRepository.findByEmail(username).orElseThrow(()-> new OurException("Username / Email Not found"));

    }
}
