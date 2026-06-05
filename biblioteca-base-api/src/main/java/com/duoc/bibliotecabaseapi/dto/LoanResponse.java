package com.duoc.bibliotecabaseapi.dto;

import java.time.LocalDate;

public record LoanResponse(
        Long id,
        Long bookId,
        String bookTitle,
        String borrowerName,
        LocalDate loanDate,
        LocalDate dueDate,
        LocalDate returnedDate,
        boolean active
) {
}
