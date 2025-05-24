package com.veb_app.service;

import com.veb_app.entity.Owner;
import com.veb_app.repository.OwnerRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final OwnerRepository repo;
    public CustomUserDetailsService(OwnerRepository repo) { this.repo = repo; }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Owner o = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Собираем массив строк "ROLE_ADMIN", "ROLE_USER"
        String[] authorities = o.getRoles().stream()
                .map(r -> "ROLE_" + r.name())
                .toArray(String[]::new);

        return User.withUsername(o.getUsername())
                .password(o.getPassword())
                .authorities(authorities)
                .build();
    }
}