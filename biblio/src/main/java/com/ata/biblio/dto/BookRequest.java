package com.ata.biblio.dto;


import com.ata.biblio.model.ReadingStatus;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 100) String author,
        @NotBlank @Pattern(regexp = "^(\\d{10}|\\d{13})$", message = "ISBN must be 10 or 13 digits") String isbn,
        @NotBlank @Size(max = 100) String genre,
        @Min(1000) @Max(2100) int year,
        @Min(1) @Max(10) Integer rating,
        @NotNull ReadingStatus status) {}
