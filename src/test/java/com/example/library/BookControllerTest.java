package com.example.library;

import com.example.library.controller.BookController;
import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.exception.GlobalExceptionHandler;
import com.example.library.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {BookController.class, GlobalExceptionHandler.class})
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAll_shouldReturn200AndList() throws Exception {
        // 1. Mock bookService.getAllBooks() trả về 1 list có sách
        Book book1 = new Book(1L, "Lập Trình Java", "Nguyễn Văn A", "Công nghệ", 5);
        when(bookService.getAllBooks()).thenReturn(List.of(book1));

        // 2. mockMvc.perform(get("/api/books"))
        mockMvc.perform(get("/api/books"))
                // 3. .andExpect(status().isOk())
                .andExpect(status().isOk())
                // 4. .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Lập Trình Java"));
    }

    @Test
    void getById_found_shouldReturn200() throws Exception {
        // 1. Mock bookService.getBookById(1L) trả về 1 Book
        Book book = new Book(1L, "Clean Code", "Robert C. Martin", "Kỹ thuật phần mềm", 7);
        when(bookService.getBookById(1L)).thenReturn(book);

        // 2. mockMvc.perform(get("/api/books/1"))
        mockMvc.perform(get("/api/books/1"))
                // 3. .andExpect(status().isOk())
                .andExpect(status().isOk())
                // 4. .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Clean Code"));
    }

    @Test
    void getById_notFound_shouldReturn404() throws Exception {
        // 1. Mock bookService.getBookById(99L) ném BookNotFoundException
        when(bookService.getBookById(99L)).thenThrow(new BookNotFoundException(99L));

        // 2. mockMvc.perform(get("/api/books/99"))
        mockMvc.perform(get("/api/books/99"))
                // 3. .andExpect(status().isNotFound())
                .andExpect(status().isNotFound());
    }
}
