package com.ata.biblio.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ata.biblio.dto.BookRequest;
import com.ata.biblio.dto.BookResponse;
import com.ata.biblio.exception.DuplicateResourceException;
import com.ata.biblio.exception.ResourceNotFoundException;
import com.ata.biblio.model.Book;
import com.ata.biblio.model.ReadingStatus;
import com.ata.biblio.model.User;
import com.ata.biblio.repository.BookRepository;
import com.ata.biblio.repository.UserRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private static final int MAX_PAGE_SIZE = 100;

    private final BookRepository books;
    private final UserRepository users;

    BookController(BookRepository books, UserRepository users) {
        this.books = books;
        this.users = users;
    }

    // POST /api/books -> 201
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest req, Authentication auth) {
        if (books.existsByOwnerUsernameAndIsbn(auth.getName(), req.isbn())) {
            throw new DuplicateResourceException("You already have a book with ISBN " + req.isbn());
        }
        User owner = users.findByUsername(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User", auth.getName()));
        Book book = new Book();
        apply(book, req);
        book.setOwner(owner);
        return toResponse(books.save(book));
    }

    // GET /api/books?page=0&size=10&status=READING&author=tolkien&genre=fantasy -> 200
    @GetMapping
    public PageResponse<BookResponse> list(
            @RequestParam(required = false) ReadingStatus status,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication auth) {

        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), MAX_PAGE_SIZE);
        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by("createdAt").descending());

        Page<Book> result = books.search(
                auth.getName(), status, clean(author), clean(genre), pageable);

        return new PageResponse<>(
                result.getContent().stream().map(this::toResponse).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages());
    }

    // GET /api/books/{id} -> 200
    @GetMapping("/{id}")
    public BookResponse get(@PathVariable Long id, Authentication auth) {
        return toResponse(findOwned(id, auth));
    }

    // PUT /api/books/{id} -> 200
    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id,
                               @Valid @RequestBody BookRequest req,
                               Authentication auth) {
        Book book = findOwned(id, auth);
        if (books.existsByOwnerUsernameAndIsbnAndBookIdNot(auth.getName(), req.isbn(), id)) {
            throw new DuplicateResourceException("You already have a book with ISBN " + req.isbn());
        }
        apply(book, req);
        return toResponse(books.save(book));
    }

    // DELETE /api/books/{id} -> 204
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Authentication auth) {
        books.delete(findOwned(id, auth));
    }

    // ---- helpers ----

    // Other users' books are reported as 404, so the existence of an id isn't revealed
    private Book findOwned(Long id, Authentication auth) {
        return books.findByBookIdAndOwnerUsername(id, auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private void apply(Book book, BookRequest req) {
        book.setTitle(req.title());
        book.setAuthor(req.author());
        book.setIsbn(req.isbn());
        book.setGenre(req.genre());
        book.setYear(req.year());
        book.setRating(req.rating());
        book.setStatus(req.status());
    }

    private BookResponse toResponse(Book b) {
        return new BookResponse(b.getBookId(), b.getTitle(), b.getAuthor(), b.getIsbn(),
                b.getGenre(), b.getYear(), b.getRating(), b.getStatus(),
                b.getCreatedAt(), b.getUpdatedAt());
    }

    // Stable JSON shape for pages (serializing Spring's PageImpl directly is discouraged)
    public record PageResponse<T>(List<T> content, int page, int size,
                                  long totalElements, int totalPages) {}
}
