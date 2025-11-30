package com.Kunchala.BookManagementSystem.Service;

import com.Kunchala.BookManagementSystem.Dto.BookDto;
import com.Kunchala.BookManagementSystem.Entity.BookEntity;
import com.Kunchala.BookManagementSystem.Repository.BookRepository;
import lombok.Builder;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    @Mock
    ModelMapper modalMapper;
    @InjectMocks
    private BookService bookService;
    @Mock
    private BookRepository bookRepository;
    private BookEntity bookEntity;
    private BookDto bookDto;
    @BeforeEach
    void setUp() {
         bookEntity=BookEntity.builder()
                .id(1L)
                .bookName("DSA")
                .price(500)
                .author("Venky")
                .publishedDate(LocalDate.now())
                . build();
         bookDto=BookDto.builder()
                 .id(1L)
                 .bookName("DSA")
                 .price(500)
                 .author("Venky")
                 .publishedDate(LocalDate.now())
                 .build();
    }

    @Test
    void testing_save_method() {
        Mockito.when(bookRepository.save(bookEntity)).thenReturn(bookEntity);
        Mockito.when(modalMapper.map(bookEntity, BookDto.class)).thenReturn(bookDto);
        Mockito.when(modalMapper.map(bookDto, BookEntity.class)).thenReturn(bookEntity);
         BookDto saved=bookService.save(bookDto);
        Assertions.assertThat(bookEntity.getBookName()).isEqualTo(saved.getBookName());

    }
    @Test
    void tesingGetByBookName() {
        Mockito.when(bookRepository.findByBookName(bookEntity.getBookName())).thenReturn(bookEntity);
        Mockito.when(modalMapper.map(bookEntity, BookDto.class)).thenReturn(bookDto);
        Optional<BookDto> response=bookService.getByName(bookEntity.getBookName());
        Assertions.assertThat(response.isPresent());
        Assertions.assertThat(response.get().getBookName()).isEqualTo(bookEntity.getBookName());

    }
}