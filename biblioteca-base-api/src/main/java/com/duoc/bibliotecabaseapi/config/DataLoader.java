package com.duoc.bibliotecabaseapi.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.duoc.bibliotecabaseapi.entity.Book;
import com.duoc.bibliotecabaseapi.repository.BookRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadInitialData(BookRepository bookRepository) {
        return args -> {
            if (bookRepository.count() > 0) {
                return;
            }

            bookRepository.save(new Book("Clean Code", "Robert C. Martin", "Programacion", true));
            bookRepository.save(new Book("Spring in Action", "Craig Walls", "Frameworks", true));
            bookRepository.save(new Book("Domain-Driven Design", "Eric Evans", "Arquitectura", true));
            bookRepository.save(new Book("Refactoring", "Martin Fowler", "Calidad", true));
            bookRepository.save(new Book("Effective Java", "Joshua Bloch", "Java", true));
        };
    }
}
