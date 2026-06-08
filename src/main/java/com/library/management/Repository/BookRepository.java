package com.library.management.Repository;

import com.library.management.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByAvailableTrue();

    List<Book> findByAvailableFalse();

    long countByAvailableTrue();
}
