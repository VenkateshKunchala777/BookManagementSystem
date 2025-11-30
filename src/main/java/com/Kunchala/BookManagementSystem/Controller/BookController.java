package com.Kunchala.BookManagementSystem.Controller;

import com.Kunchala.BookManagementSystem.Dto.BookDto;
import com.Kunchala.BookManagementSystem.Exception.ResourceNotFoundException;
import com.Kunchala.BookManagementSystem.Service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import  java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
@Slf4j
public class BookController {

    private final int PAGE_SIZE=3;
    private BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping("/add")
    public ResponseEntity<BookDto> save(@RequestBody @Validated BookDto bookDto) {
        log.info("The post request is received to add new book {} ",bookDto.getBookName());
        BookDto got= bookService.save(bookDto);
        log.info("The book with the name {} is saved to the Database successfully!!! ", bookDto.getBookName());
        log.info("Successfully created the book with the given name {} ",bookDto.getBookName());
       return   new ResponseEntity<>(got, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getById(@PathVariable Long id) {
        log.info("The get request is received with the given id{} ",id);
        Optional<BookDto> wow=bookService.getById(id);
        return wow.map(bookDto ->{
            log.info("Successfully fetched the book with the id{} ", id);
           return ResponseEntity.ok(bookDto);
                        }).orElseThrow(()->{
                log.warn("The book is not found with the id  {} ",id);
              return   new ResourceNotFoundException("Record not found with the id "+ id);
                        });
    }
    @GetMapping("/name/{bookName}")
    public ResponseEntity<BookDto> getByName(@PathVariable String bookName) {
        log.info("Get request is received to fetch the book with  the  bookName{} ",bookName);
        Optional<BookDto> books= bookService.getByName(bookName);
        return books.map(bookDto -> {
            log.info("Successfully fetched the book with the bookName{} ", bookName);
         return    ResponseEntity.ok(bookDto);
        }).orElseThrow(()->{
             log.warn("The book is not found with the bookName  {}: ", bookName);
          return    new ResourceNotFoundException("Record not found with name "+ bookName);
        });
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteById(@PathVariable Long id) {
        log.warn("Attempting to delete the book with the id {} ", id);
       Boolean check=bookService.deleteById(id);
       if(check) {
           log.info("The book was deleted with the id{} ",id);
          return ResponseEntity.ok(check);
       }
       else {
           log.warn("Deletion of book failed with the id {} ", id);
           throw(new ResourceNotFoundException("Record not found with the given id "+ id));
       }


    }
    @PutMapping("{id}")
    public ResponseEntity<BookDto> update(@PathVariable Long id, @RequestBody BookDto bookDto) {
        log.info("Update request is received for the id {} ",id);
        Optional<BookDto> wow1= bookService.update(id,bookDto);
        return wow1.map(wow2->{
            log.info("The book is updated with the id {} ", id);
          return   ResponseEntity.ok(wow2);
        }).orElseThrow(()-> {
               log.warn("The book is not found with the id {} ",id);
             return    new ResourceNotFoundException("The book is not found with the id "+ id);
        });
    }
    @GetMapping()
    public ResponseEntity<List<BookDto>>  getAll() {
        log.info("the get request is received to fetch all the records");
        List<BookDto> list=bookService.getAll();
        if(list.size()!=0) {
            log.info("The books are existed...");
            return ResponseEntity.ok(list);
        }
        log.warn("The Database is empty!!!");

        throw ( new ResourceNotFoundException("The list is empty"));
    }
    @GetMapping("/filter")
    public List<BookDto> getAllBooks(@RequestParam(defaultValue = "id") String sortBy,@RequestParam(defaultValue ="0" ) int pageNumber) {
       // return bookService.findBy(Sort.by(Sort.Direction.DESC,sortBy));
     //   return bookService.getAllBooks(Sort.by(Sort.Order.desc(sortBy),Sort.Order.asc("author")));
        log.info("The get request is received to filter the Records by sortBy{},pageNumber {} ",sortBy,pageNumber);
        Pageable pageable= PageRequest.of(pageNumber,PAGE_SIZE,Sort.by(sortBy));
        return bookService.findBy(pageable).getContent();
    }
    @GetMapping("/search")
    public List<BookDto> findByPriceBetween(@RequestParam int min, @RequestParam int max) {
        log.info("the get request is received to find the records with minimum price {},maximum price{} ",min,max);
        return bookService.findByPriceBetween(min,max);
    }


}
