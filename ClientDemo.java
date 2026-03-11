package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private LibraryRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting Operations...");

        // 1. INSERT RECORD
        Library book = new Library();
        book.setTitle("Spring Boot Guide");
        book.setAuthor("John Doe");
        repo.save(book); // Saves to database
        System.out.println("Record Inserted Successfully.");

        // 2. DELETE RECORD BY ID
        // Let's try to delete the record with ID = 1
        try {
            repo.deleteById(1);
            System.out.println("Record with ID 1 Deleted Successfully.");
        } catch (Exception e) {
            System.out.println("Could not delete ID 1 (it might not exist yet).");
        }
    }
}
