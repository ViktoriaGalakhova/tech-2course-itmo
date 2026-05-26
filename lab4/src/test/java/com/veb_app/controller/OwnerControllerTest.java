package com.veb_app.controller;

import com.veb_app.entity.Owner;
import com.veb_app.entity.Role;
import com.veb_app.repository.OwnerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class OwnerControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private OwnerRepository ownerRepo;

    private Owner savedOwner;

    @BeforeEach
    void setUp() {
        ownerRepo.deleteAll();
        Owner o = new Owner();
        o.setUsername("owner1");
        o.setPassword(new BCryptPasswordEncoder().encode("pass"));
        o.setName("Ivan");
        o.setBirthDate(LocalDate.of(1990,1,1));
        o.getRoles().add(Role.USER);
        savedOwner = ownerRepo.save(o);
    }


    @Test
    @WithMockUser(username = "owner1", roles = {"USER"})
    void whenAuthenticated_getOwnerReturns200() throws Exception {
        mvc.perform(get("/api/owners/{id}", savedOwner.getId())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedOwner.getId()))
                .andExpect(jsonPath("$.name").value("Ivan"));
    }
}
