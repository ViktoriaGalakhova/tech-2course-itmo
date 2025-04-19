package com.app_with_database;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import com.app_with_database.Pet;
import com.app_with_database.PetDao;

import java.time.LocalDate;
import java.util.Map;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DaoTest {

    private EntityManagerFactory emf;
    private EntityManager em;
    private PetDao dao;

    @BeforeAll
    void beforeAll() {
        // Переопределяем параметры persistence.xml:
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
        em  = emf.createEntityManager();
        dao = new PetDao(em);
    }

    @AfterEach
    void tearDown() {
        if (em.isOpen()) em.close();
    }

    @AfterAll
    void afterAll() {
        if (emf.isOpen()) emf.close();
    }

    @Test
    void saveAndLoad() {
        Pet p = new Pet();
        p.setName("Tom");
        p.setBirthDate(LocalDate.now());
        p.setBreed("Tabby");
        p.setColor(Color.BROWN);

        dao.save(p);
        Pet loaded = dao.getById(p.getId());
        assertEquals("Tom", loaded.getName());
    }
}
