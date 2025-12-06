package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.repository.Usrepository;
import com.example.demo.user.Us;
// assuming you have this entity

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private Usrepository usrepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Us user = usrepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // If your User entity already implements UserDetails, you can return it directly:
        return user;
    }
}
