package com.example.gatewayservice.service;

import com.example.gatewayservice.entity.Owner;
import com.example.gatewayservice.repository.OwnerRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final OwnerRepository repo;

    public CustomUserDetailsService(OwnerRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Owner owner = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String[] authorities = owner.getRoles().stream()
                .map(r -> "ROLE_" + r.name())
                .toArray(String[]::new);

        return User.withUsername(owner.getUsername())
                .password(owner.getPassword())
                .authorities(authorities)
                .build();
    }
}
