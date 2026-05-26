package com.veb_app.controller;

import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import com.veb_app.entity.Owner;
import com.veb_app.service.CatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CatController.class)
class CatControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private CatService service;

    @Test
    void listCatsDefault() throws Exception {
        // Подготовка
        Cat c = new Cat();
        c.setId(1L);
        c.setName("Kitty");
        c.setBirthDate(LocalDate.of(2020, 1, 1));
        c.setBreed("Siamese");
        c.setColor(Color.GRAY);
        Owner owner = new Owner();
        owner.setId(1L);
        c.setOwner(owner);

        // Стабим сервис
        when(service.findAll(PageRequest.of(0, 10)))
                .thenReturn(new PageImpl<>(List.of(c)));

        // Выполняем GET /api/cats
        mvc.perform(get("/api/cats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].name").value("Kitty"))
                .andExpect(jsonPath("$.content[0].breed").value("Siamese"))
                .andExpect(jsonPath("$.content[0].color").value("GRAY"))
                .andExpect(jsonPath("$.content[0].ownerId").value(1));
    }

    @Test
    void listCatsFilteredByColor() throws Exception {
        Cat c = new Cat();
        c.setId(2L);
        c.setName("Snowball");
        c.setBirthDate(LocalDate.of(2019, 3, 15));
        c.setBreed("Persian");
        c.setColor(Color.WHITE);
        Owner owner = new Owner();
        owner.setId(2L);
        c.setOwner(owner);

        when(service.findByColor(eq(Color.WHITE), eq(PageRequest.of(1, 5))))
                .thenReturn(new PageImpl<>(List.of(c)));

        mvc.perform(get("/api/cats")
                        .param("color", "WHITE")
                        .param("page", "1")
                        .param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(2))
                .andExpect(jsonPath("$.content[0].name").value("Snowball"))
                .andExpect(jsonPath("$.content[0].color").value("WHITE"))
                .andExpect(jsonPath("$.content[0].ownerId").value(2));
    }

    @Test
    void getCatById() throws Exception {
        Cat c = new Cat();
        c.setId(3L);
        c.setName("Mittens");
        c.setBirthDate(LocalDate.of(2018, 7, 7));
        c.setBreed("Tabby");
        c.setColor(Color.BROWN);
        Owner owner = new Owner();
        owner.setId(3L);
        c.setOwner(owner);

        when(service.findById(3L)).thenReturn(Optional.of(c));

        mvc.perform(get("/api/cats/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.name").value("Mittens"))
                .andExpect(jsonPath("$.breed").value("Tabby"))
                .andExpect(jsonPath("$.color").value("BROWN"))
                .andExpect(jsonPath("$.ownerId").value(3));
    }
}
