package com.app_with_database;

import com.app_with_database.Dao.OwnerDao;
import com.app_with_database.Dao.PetDao;
import com.app_with_database.Service.OwnerService;
import com.app_with_database.Service.PetService;
import jakarta.persistence.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("lab2PU");
        EntityManager em = emf.createEntityManager();

        OwnerService ownerSvc = new OwnerService(new OwnerDao(em));
        PetService petSvc   = new PetService(new PetDao(em));

        Owner alice = new Owner();
        alice.setName("Alice");
        alice.setBirthDate(LocalDate.of(1990, 5, 20));
        ownerSvc.create(alice);

        Pet kitty = new Pet();
        kitty.setName("Kitty");
        kitty.setBirthDate(LocalDate.of(2020, 1,  1));
        kitty.setBreed("Siamese");
        kitty.setColor(Color.GRAY);
        kitty.setOwner(alice);
        petSvc.create(kitty);

        System.out.println("All owners: " + ownerSvc.findAll());
        System.out.println("All pets:   " + petSvc.findAll());

        em.close();
        emf.close();
    }
}
