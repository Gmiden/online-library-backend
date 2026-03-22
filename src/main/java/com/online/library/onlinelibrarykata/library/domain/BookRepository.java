package com.online.library.onlinelibrarykata.library.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface BookRepository  extends JpaRepository<BookEntity, Long> {
    Optional<BookEntity> findByTitle(String code);
}
