package com.shopwave.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.shopwave.Repostitory.UserRepo;
import com.shopwave.entity.User;

@Service  
public class UserDetailsServiceImpl implements UserDetailsService {  

    @Autowired
    private UserRepo userRepo;
@Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByName(username);
      
        if (user != null) {
        	  List<SimpleGrantedAuthority> authority = user.getRoles().stream().map(role -> new SimpleGrantedAuthority(role)).collect(Collectors.toList());
            return org.springframework.security.core.userdetails.User.builder()
                    .username(user.getName())
                    .password(user.getPassword())
                    .authorities(authority)
                    .build();
        }

        throw new UsernameNotFoundException("No user found with username: " + username);
    }
}
