package com.app_with_database.controller;

import com.app_with_database.Owner;
import com.app_with_database.service.OwnerService;
import com.app_with_database.dao.OwnerDao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class controllertest {

    private EntityManagerFactory emf;
    private EntityManager em;
    private OwnerController controller;

    @BeforeAll
    void initFactory() {
        emf = Persistence.createEntityManagerFactory("lab2PU", Map.of(
                "jakarta.persistence.jdbc.driver",   "org.h2.Driver",
                "jakarta.persistence.jdbc.url",      "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
                "jakarta.persistence.jdbc.user",     "sa",
                "jakarta.persistence.jdbc.password", "",
                "hibernate.hbm2ddl.auto",            "create-drop"
        ));
    }

    @BeforeEach
    void setUp() {
        em = emf.createEntityManager();
        var service = new OwnerService(new OwnerDao(em));
        controller = new OwnerController(service);
    }

    @AfterEach
    void tearDown() {
        if (em.isOpen()) em.close();
    }

    @AfterAll
    void closeFactory() {
        if (emf.isOpen()) emf.close();
    }


    @Test
    void createAndListOwners() {
        Owner o = controller.createOwner("Bob", LocalDate.of(1985, 7, 1));
        assertNotNull(o.getId());
        var list = controller.listOwners();
        assertEquals(1, list.size());
        assertEquals("Bob", list.get(0).getName());
    }

    @Test
    void updateOwner() {
        Owner o = controller.createOwner("Alice", LocalDate.of(1990, 5, 20));
        long id = o.getId();

        Owner updated = controller.updateOwner(id, "Alicia", LocalDate.of(1991, 6, 15));
        assertEquals("Alicia", updated.getName());
        assertEquals(LocalDate.of(1991, 6, 15), updated.getBirthDate());
    }
}