package com.veb_app.controller;

import com.veb_app.config.SecurityConfig;
import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import com.veb_app.service.CatService;
import com.veb_app.service.CustomUserDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.*;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CatController.class)
@Import(SecurityConfig.class)
class CatControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private CatService catService;

    @MockBean
    private CustomUserDetailsService userDetailsService;


    @Test
    @WithMockUser(username = "user1", roles = {"USER"})
    void authenticated_getCats_shouldReturn200() throws Exception {
        Page<Cat> page = new PageImpl<>(List.of(), PageRequest.of(0,10), 0);
        given(catService.findAll(any(Pageable.class))).willReturn(page);

        mvc.perform(get("/api/cats")
                        .param("page","0")
                        .param("size","10")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user1", roles = {"USER"})
    void authenticated_getCatsByColor_shouldReturn200() throws Exception {
        Page<Cat> page = new PageImpl<>(List.of(), PageRequest.of(0,10), 0);
        given(catService.findByColor(any(Color.class), any(Pageable.class))).willReturn(page);

        mvc.perform(get("/api/cats")
                        .param("page","0")
                        .param("size","10")
                        .param("color","BLACK")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}
