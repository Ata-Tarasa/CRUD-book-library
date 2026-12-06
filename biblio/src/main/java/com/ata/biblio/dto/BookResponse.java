package com.ata.biblio.dto;

import java.time.Instant;

import com.ata.biblio.model.ReadingStatus;

public record BookResponse(
        Long id,
        String title,
        String author,
        String isbn,
        String genre,
        int year,
        Integer rating,
        ReadingStatus status,
        Instant createdAt,
        Instant updatedAt) {}
