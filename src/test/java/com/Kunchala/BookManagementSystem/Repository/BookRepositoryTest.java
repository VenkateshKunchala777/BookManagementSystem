package com.Kunchala.BookManagementSystem.Repository;

import com.Kunchala.BookManagementSystem.Entity.BookEntity;
import com.Kunchala.BookManagementSystem.TestContainerConfiguration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;


import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(TestContainerConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class BookRepositoryTest {
    @Autowired
    private   BookRepository bookRepository;
    private BookEntity bookEntity;
    @BeforeEach
    void setUp() {
        //  prepare the data to save in h2
        bookEntity=BookEntity.builder()
                .id(1L)
                .author("Venky")
                .bookName("DataStructures And Algorithms")
                .price(500)
                .build();
    }

    @Test
    void test_FindByBookName_when_valid_Book_isSearched() {
        // Give input
       bookRepository.save(bookEntity);
        //take output
     BookEntity bookEntity1=bookRepository.findByBookName(bookEntity.getBookName());
        //check whether the ouput is correct or not
       assertThat(bookEntity1.getBookName()).isEqualTo(bookEntity.getBookName());
    }
    @Test
    void test_FindByBookName_when_invalid_Book_isSearched() {
        String name="DAA";
        BookEntity bookEntity1=bookRepository.findByBookName(name);
        assertThat(bookEntity1).isNull();
    }

}