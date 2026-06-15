package com.example.library;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_returnList() {
        // 1. Tạo 2 Book giả
        Book book1 = new Book(1L, "Lập Trình Java", "Nguyễn Văn A", "Công nghệ", 5);
        Book book2 = new Book(2L, "Spring Boot", "Craig Walls", "Công nghệ", 3);

        // 2. Mock: when(bookRepository.findAll()).thenReturn(...)
        when(bookRepository.findAll()).thenReturn(List.of(book1, book2));

        // 3. Gọi bookService.getAllBooks()
        List<Book> result = bookService.getAllBooks();

        // 4. Assert kết quả có 2 phần tử
        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_found() {
        // 1. Tạo 1 Book giả với id = 1L
        Book book = new Book(1L, "Clean Code", "Robert C. Martin", "Kỹ thuật phần mềm", 7);

        // 2. Mock: when(bookRepository.findById(1L)).thenReturn(Optional.of(...))
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        // 3. Gọi bookService.getBookById(1L)
        Book result = bookService.getBookById(1L);

        // 4. Assert Book trả về đúng
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Clean Code", result.getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void getBookById_notFound() {
        // 1. Mock: when(bookRepository.findById(99L)).thenReturn(Optional.empty())
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        // 2. Assert: assertThrows(BookNotFoundException.class, ...)
        assertThrows(BookNotFoundException.class, () -> bookService.getBookById(99L));
        verify(bookRepository, times(1)).findById(99L);
    }
}
