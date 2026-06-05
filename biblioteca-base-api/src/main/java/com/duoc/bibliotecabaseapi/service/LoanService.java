package com.duoc.bibliotecabaseapi.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.duoc.bibliotecabaseapi.dto.LoanRequest;
import com.duoc.bibliotecabaseapi.dto.LoanResponse;
import com.duoc.bibliotecabaseapi.entity.Book;
import com.duoc.bibliotecabaseapi.entity.Loan;
import com.duoc.bibliotecabaseapi.exception.BusinessRuleException;
import com.duoc.bibliotecabaseapi.exception.ResourceNotFoundException;
import com.duoc.bibliotecabaseapi.repository.LoanRepository;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookService bookService;

    public LoanService(LoanRepository loanRepository, BookService bookService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
    }

    public List<LoanResponse> findAll() {
        return loanRepository.findAll().stream().map(this::toResponse).toList();
    }

    public List<LoanResponse> findActive() {
        return loanRepository.findByReturnedDateIsNull().stream().map(this::toResponse).toList();
    }

    @Transactional
    public LoanResponse create(LoanRequest request) {
        Book book = bookService.getBookOrThrow(request.bookId());
        if (!book.isAvailable()) {
            throw new BusinessRuleException("El libro seleccionado no esta disponible para prestamo");
        }

        book.setAvailable(false);
        Loan loan = new Loan(
                request.borrowerName(),
                LocalDate.now(),
                LocalDate.now().plusDays(7),
                book
        );

        return toResponse(loanRepository.save(loan));
    }

    @Transactional
    public LoanResponse returnLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Prestamo no encontrado con id " + loanId));

        if (!loan.isActive()) {
            throw new BusinessRuleException("El prestamo ya fue devuelto anteriormente");
        }

        loan.setReturnedDate(LocalDate.now());
        loan.getBook().setAvailable(true);
        return toResponse(loanRepository.save(loan));
    }

    private LoanResponse toResponse(Loan loan) {
        return new LoanResponse(
                loan.getId(),
                loan.getBook().getId(),
                loan.getBook().getTitle(),
                loan.getBorrowerName(),
                loan.getLoanDate(),
                loan.getDueDate(),
                loan.getReturnedDate(),
                loan.isActive()
        );
    }
}
