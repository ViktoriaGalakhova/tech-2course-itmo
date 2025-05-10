package com.veb_app.controller;

import com.veb_app.entity.Owner;
import com.veb_app.service.OwnerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OwnerController.class)
class OwnerControllerTest {
    @Autowired
    private MockMvc mvc;

    @MockBean
    private OwnerService service;

    @Test
    void getOwnerById() throws Exception {
        // Подготовка заглушки
        Owner owner = new Owner();
        owner.setId(1L);
        owner.setName("Alice");
        owner.setBirthDate(LocalDate.of(1990, 5, 20));
        when(service.findById(1L)).thenReturn(Optional.of(owner));

        // Выполнение запроса и проверка ответа
        mvc.perform(get("/api/owners/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Alice"))
                .andExpect(jsonPath("$.birthDate").value("1990-05-20"))
                .andExpect(jsonPath("$.catIds").isArray());
    }
}