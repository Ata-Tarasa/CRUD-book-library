package com.ata.biblio.repository;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ata.biblio.model.Book;
import com.ata.biblio.model.ReadingStatus;
public interface BookRepository extends JpaRepository<Book, Long>{
     Optional<Book> findByBookIdAndOwnerUsername(Long bookId, String username);

    boolean existsByOwnerUsernameAndIsbn(String username, String isbn);

    boolean existsByOwnerUsernameAndIsbnAndBookIdNot(String username, String isbn, Long bookId);

    // Empty strings (not null) mean "no filter"; this avoids type errors with null parameters on PostgreSQL
    @Query("""
            select b from Book b
            where b.owner.username = :username
              and (:status is null or b.status = :status)
              and (:author = '' or lower(b.author) like lower(concat('%', :author, '%')))
              and (:genre = '' or lower(b.genre) like lower(concat('%', :genre, '%')))
            """)
    Page<Book> search(@Param("username") String username,
                      @Param("status") ReadingStatus status,
                      @Param("author") String author,
                      @Param("genre") String genre,
                      Pageable pageable);
}
