package com.example;

import com.example.eventmanager.model.Event;
import com.example.eventmanager.model.Location;
import com.example.eventmanager.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.time.LocalDate;

@SpringBootApplication
public class MongoTaskApplication {

    public static void main(String[] args) {
        SpringApplication.run(MongoTaskApplication.class, args);
    }
    @Bean
    CommandLineRunner init(EventRepository eventRepository) {
        return args -> {
            // 1. Verilənlər bazasının boş olub olmadığını yoxlayırıq
            if (eventRepository.count() == 0) {

                // Gömülmüş Sənəd (Location) yaradırıq
                Location testLocation = new Location();
                testLocation.setCity("Bakı");
                testLocation.setAddress("Nizami küçəsi");
                testLocation.setZipCode("AZ1005");

                // Əsas Sənədi (Event) yaradırıq
                Event testEvent = new Event();
                testEvent.setTitle("MongoDB Təlimi və Workshop");
                testEvent.setDate(LocalDate.of(2026, 3, 15)); // Gələcək tarix
                testEvent.setCategory("Seminar");
                testEvent.setMaxAttendees(150);
                testEvent.setLocation(testLocation); // Location obyektini gömürük

                // 2. Obyekti bazaya saxlayırıq
                eventRepository.save(testEvent);

                System.out.println("✅ Başlanğıc Test Tədbiri Yaradıldı!");
                System.out.println("Test üçün POSTMAN-dan GET http://localhost:8080/api/events sorğusunu göndərin.");
            }
        };
    }

}
