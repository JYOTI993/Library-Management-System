package com.library.management.service;

import com.library.management.Repository.AuthorRepository;
import com.library.management.Repository.BookRepository;
import com.library.management.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBook(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));    }

    public Book updateBook(Integer id, Book updateBook) {
        Book book = getBook(id);

        book.setTitle(updateBook.getTitle());
        book.setIssueDate(updateBook.getIssueDate());

        return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }



    public Book issueBook(Integer id) {
        Book book = getBook(id);

        book.setAvailable(false);
        book.setIssueDate(LocalDate.now());

        return bookRepository.save(book);
    }

    public Book returnBook(Integer id) {
        Book book = getBook(id);

        book.setAvailable(true);
        book.setReturnDate(LocalDate.now());

        return bookRepository.save(book);
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }

    public List<Book> getIssuedBooks() {
        return bookRepository.findByAvailableFalse();
    }

    public long countAvailableBooks() {
        return bookRepository.countByAvailableTrue();
    }


}
