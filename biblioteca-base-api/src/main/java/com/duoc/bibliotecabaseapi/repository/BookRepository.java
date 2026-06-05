package com.duoc.bibliotecabaseapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.bibliotecabaseapi.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByCategoryIgnoreCase(String category);
}
