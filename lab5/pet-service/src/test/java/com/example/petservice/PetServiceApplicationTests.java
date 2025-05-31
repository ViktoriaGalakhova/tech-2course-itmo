package com.example.petservice;

import com.example.petservice.entity.Cat;
import com.example.petservice.entity.Color;
import com.example.petservice.repository.CatRepository;
import com.example.petservice.service.CatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatServiceTest {

    @Mock
    private CatRepository catRepository;

    @InjectMocks
    private CatService catService;

    private Cat cat;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cat = new Cat();
        cat.setId(1L);
        cat.setName("Tom");
        cat.setBirthDate(LocalDate.of(2021, 1, 1));
        cat.setBreed("Persian");
        cat.setColor(Color.BLACK); // передаём enum, а не строку
        cat.setOwnerId(5L);
    }

    @Test
    void findById_found() {
        when(catRepository.findById(1L)).thenReturn(Optional.of(cat));

        Optional<Cat> result = catService.findById(1L);
        assertTrue(result.isPresent());
        assertEquals("Tom", result.get().getName());
    }

    @Test
    void findById_notFound() {
        when(catRepository.findById(2L)).thenReturn(Optional.empty());

        Optional<Cat> result = catService.findById(2L);
        assertFalse(result.isPresent());
    }

    @Test
    void saveCat_success() {
        when(catRepository.save(cat)).thenReturn(cat);

        Cat saved = catService.save(cat);
        assertEquals("Tom", saved.getName());
    }

    @Test
    void deleteById_invokesDelete() {
        doNothing().when(catRepository).deleteById(1L);

        catService.deleteById(1L);

        verify(catRepository, times(1)).deleteById(1L);
    }

    @Test
    void findAll_returnsPage() {
        Pageable pageable = PageRequest.of(0, 10);
        List<Cat> cats = List.of(cat);
        Page<Cat> page = new PageImpl<>(cats);
        when(catRepository.findAll(pageable)).thenReturn(page);

        Page<Cat> result = catService.findAll(pageable);
        assertEquals(1, result.getTotalElements());
    }
}
