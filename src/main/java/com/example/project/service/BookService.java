package com.example.project.service;

import com.example.project.dto.BookRequestDto;
import com.example.project.dto.BookResponseDto;
import com.example.project.entity.Book;
import com.example.project.exception.ResourceNotFoundException;
import com.example.project.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @CacheEvict(value = "books", allEntries = true)
    public BookResponseDto createBook(BookRequestDto requestDto) {
        Book book = Book.builder()
                .title(requestDto.getTitle())
                .author(requestDto.getAuthor())
                .isbn(requestDto.getIsbn())
                .category(requestDto.getCategory())
                .availableCopies(requestDto.getAvailableCopies())
                .build();

        Book savedBook = bookRepository.save(book);
        return mapToDto(savedBook);
    }

    @Cacheable(value = "books", key = "#pageable.pageNumber + '_' + #pageable.pageSize + '_' + #pageable.sort")
    public Page<BookResponseDto> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(this::mapToDto);
    }

    @Cacheable(value = "book", key = "#id")
    public BookResponseDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return mapToDto(book);
    }

    @CacheEvict(value = "books", allEntries = true)
    @CachePut(value = "book", key = "#id")
    public BookResponseDto updateBook(Long id, BookRequestDto requestDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        book.setTitle(requestDto.getTitle());
        book.setAuthor(requestDto.getAuthor());
        book.setIsbn(requestDto.getIsbn());
        book.setCategory(requestDto.getCategory());
        book.setAvailableCopies(requestDto.getAvailableCopies());

        Book updatedBook = bookRepository.save(book);
        return mapToDto(updatedBook);
    }

    @CacheEvict(value = {"books", "book"}, allEntries = true)
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }

    private BookResponseDto mapToDto(Book book) {
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setCategory(book.getCategory());
        dto.setAvailableCopies(book.getAvailableCopies());
        return dto;
    }
}