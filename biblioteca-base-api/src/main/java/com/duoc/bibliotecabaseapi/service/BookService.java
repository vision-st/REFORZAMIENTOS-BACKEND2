package com.duoc.bibliotecabaseapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.bibliotecabaseapi.dto.BookRequest;
import com.duoc.bibliotecabaseapi.dto.BookResponse;
import com.duoc.bibliotecabaseapi.entity.Book;
import com.duoc.bibliotecabaseapi.exception.ResourceNotFoundException;
import com.duoc.bibliotecabaseapi.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponse> findAll(String category) {
        List<Book> books = category == null || category.isBlank()
                ? bookRepository.findAll()
                : bookRepository.findByCategoryIgnoreCase(category);

        return books.stream().map(this::toResponse).toList();
    }

    public BookResponse findById(Long id) {
        return toResponse(getBookOrThrow(id));
    }

    public BookResponse create(BookRequest request) {
        Book book = new Book(request.title(), request.author(), request.category(), true);
        return toResponse(bookRepository.save(book));
    }

    public BookResponse update(Long id, BookRequest request) {
        Book book = getBookOrThrow(id);
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setCategory(request.category());
        return toResponse(bookRepository.save(book));
    }

    public void delete(Long id) {
        Book book = getBookOrThrow(id);
        bookRepository.delete(book);
    }

    protected Book getBookOrThrow(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id " + id));
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.isAvailable()
        );
    }
}
