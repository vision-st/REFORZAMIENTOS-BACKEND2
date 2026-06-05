package com.duoc.bibliotecabaseapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.bibliotecabaseapi.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByReturnedDateIsNull();
}
