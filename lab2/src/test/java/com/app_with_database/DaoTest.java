package com.app_with_database;

import com.app_with_database.Dao.PetDao;
import com.app_with_database.Color;
import com.app_with_database.Pet;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class DaoTest {

    private EntityManagerFactory emf;
    private EntityManager em;
    private PetDao dao;

    @BeforeAll
    void beforeAll() {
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

    @Test
    void getAll() {
        // prepare
        dao.deleteAll();
        Pet p1 = new Pet(); p1.setName("A"); dao.save(p1);
        Pet p2 = new Pet(); p2.setName("B"); dao.save(p2);

        List<Pet> list = dao.getAll();
        assertEquals(2, list.size());
        assertTrue(list.stream().anyMatch(p -> "A".equals(p.getName())));
        assertTrue(list.stream().anyMatch(p -> "B".equals(p.getName())));
    }

    @Test
    void updateEntity() {
        Pet p = new Pet();
        p.setName("Orig");
        dao.save(p);

        p.setName("Updated");
        Pet merged = dao.update(p);
        assertEquals("Updated", merged.getName());

        Pet loaded = dao.getById(p.getId());
        assertEquals("Updated", loaded.getName());
    }

    @Test
    void deleteById() {
        Pet p = new Pet();
        p.setName("ToDelete");
        dao.save(p);
        long id = p.getId();

        dao.deleteById(id);
        assertNull(dao.getById(id));
    }

    @Test
    void deleteByEntity() {
        Pet p = new Pet();
        p.setName("ByEntity");
        dao.save(p);

        dao.deleteByEntity(p);
        assertTrue(dao.getAll().stream().noneMatch(x -> "ByEntity".equals(x.getName())));
    }

    @Test
    void deleteAll() {
        // prepare some entries
        dao.save(new Pet());
        dao.save(new Pet());
        // action
        dao.deleteAll();
        // verify
        assertTrue(dao.getAll().isEmpty());
    }
}
