package com.duoc.bibliotecabaseapi.dto;

public record BookResponse(Long id, String title, String author, String category, boolean available) {
}
