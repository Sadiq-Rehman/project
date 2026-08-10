package com.example.project.service;

import com.example.project.dto.BookResponseDto;
import com.example.project.entity.Book;
import com.example.project.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository; // Database ko mock kar diya

    @InjectMocks
    private BookService bookService; // Isay test karna hai

    @Test
    void testGetAllBooks() {
        // 1. Data prepare karein (Mocking)
        Book b1 = new Book();
        b1.setTitle("Spring Boot");

        Book b2 = new Book();
        b2.setTitle("Java Programming");

        List<Book> bookList = Arrays.asList(b1, b2);
        Page<Book> bookPage = new PageImpl<>(bookList);

        // Jab bhi koi pageable pass ho, yeh page return kare
        when(bookRepository.findAll(any(Pageable.class))).thenReturn(bookPage);

        // 2. Service method call karein (Pagination ke sath)
        Pageable pageable = PageRequest.of(0, 5);
        Page<BookResponseDto> responsePage = bookService.getAllBooks(pageable);

        // 3. Check (Assertion)
        assertEquals(2, responsePage.getTotalElements());
        assertEquals("Spring Boot", responsePage.getContent().get(0).getTitle());
    }
}