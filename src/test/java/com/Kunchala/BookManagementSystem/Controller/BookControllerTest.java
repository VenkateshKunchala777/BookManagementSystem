package com.Kunchala.BookManagementSystem.Controller;

import com.Kunchala.BookManagementSystem.Dto.BookDto;
import com.Kunchala.BookManagementSystem.Service.BookService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
class BookControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private BookService bookService;
    @Autowired
    private ObjectMapper objectMapper;
    private BookDto bookDto;


    @BeforeEach
    void setUp() {
        bookDto=BookDto.builder()
                .id(1L)
                .bookName("DSA")
                .author("Venky")
                .price(500)
                .publishedDate(LocalDate.now().minusDays(1))
                .build();
    }
    @Test
    void save() throws Exception {
        Mockito.when(bookService.save(bookDto)).thenReturn(bookDto);
        mockMvc.perform(
                post("/books/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(bookDto))
        ).andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.bookName").value("DSA"));

    }
    @Test
    void test_FindById() throws Exception {
        Mockito.when(bookService.getById(1L)).thenReturn(Optional.of(bookDto));
        mockMvc.perform(
                get("/books/1"))
                .andExpect(jsonPath("$.data.id").value(1));
    }
    @Test
    void test_FindByIdWhenInvalid()  throws Exception {
        Mockito.when(bookService.getById(anyLong())).thenReturn(Optional.empty());
        mockMvc.perform(
                get("/books/99")
        ).andExpect(status().isNotFound());

    }
    @Test
    void test_ForDeletion() throws Exception {
        Mockito.when(bookService.deleteById(1L)).thenReturn(true);
        mockMvc.perform(
                delete("/books/1")
        ).andExpect(status().isOk());
    }
    @Test
    void test_ForDeletionWhenInvalid()  throws Exception {
        Mockito.when(bookService.deleteById(anyLong())).thenReturn(false);
        mockMvc.perform(
                delete("/books/33")
        ).andExpect(status().isNotFound());
    }

}