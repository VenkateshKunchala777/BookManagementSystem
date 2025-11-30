package com.Kunchala.BookManagementSystem.Service;

import com.Kunchala.BookManagementSystem.Dto.BookDto;
import com.Kunchala.BookManagementSystem.Entity.BookEntity;
import com.Kunchala.BookManagementSystem.Repository.BookRepository;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@Builder
public class BookService {
    private BookRepository bookRepository;
    private ModelMapper modelMapper;

    public BookService(BookRepository bookRepository, ModelMapper modelMapper) {
        this.bookRepository = bookRepository;
        this.modelMapper = modelMapper;
    }

    public BookDto save(BookDto bookDto) {
        log.debug("Book Dto is mapping to EntityClass with book name {} ",bookDto.getBookName());
        BookEntity dataToSave=modelMapper.map(bookDto,BookEntity.class);
        BookEntity saved=bookRepository.save(dataToSave);

        return modelMapper.map(saved,BookDto.class);
    }

    public Optional<BookDto> getById(Long id) {
        log.debug("Checking the book in Db with the book id {} ", id);
        Optional<BookEntity> book=bookRepository.findById(id);
        return book.map(bookEntity -> modelMapper.map(bookEntity,BookDto.class));

    }

    public Optional<BookDto> getByName(String bookName) {
        log.debug("Checking the book in Db with the book name {}",bookName);
        Optional<BookEntity> bookEntity=Optional.ofNullable(bookRepository.findByBookName(bookName));
        return bookEntity.map(bookEntity1 -> modelMapper.map(bookEntity1,BookDto.class));

    }

    public Boolean deleteById(Long id) {
        log.debug("Checking the book to delete with the id {} ",id);
        if(bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        log.warn("Deletion attempt failed with the book id {} ", id);
        return false;
    }

    public Optional<BookDto> update(Long id, BookDto input) {
        log.debug("Checking whether the book with the id exists or not with the id {}", id);
        if(!bookRepository.existsById(id)) return  Optional.empty();
        BookEntity  old=bookRepository.findById(id).get();
        log.debug("Updating the details of the book with the book id {} ",id );
        input.setId(old.getId());
        modelMapper.map(input,old);
        return Optional.of(modelMapper.map(bookRepository.save(old),BookDto.class));

    }

    public List<BookDto> getAll() {
        log.debug("Fetching all the books from database");
        List<BookEntity> all = bookRepository.findAll();
       return all.stream().map(bookEntity -> modelMapper.map(bookEntity,BookDto.class)).collect(Collectors.toList());
    }

    public Page<BookDto> findBy(Pageable pageable) {
        log.debug("Fetching the books with pageNumber{}, sortBy {}",pageable.getPageNumber(),pageable.getSort());
        Page<BookEntity> page= bookRepository.findAll(pageable);
        return page.map(page1->modelMapper.map(page1,BookDto.class));

    }
    public List<BookDto> findByPriceBetween(int min, int max) {
        log.debug("Fetching the books between the price min {}, max {} ",min,max);
        List<BookEntity> list=bookRepository.findByPriceBetween(min,max);
        return list.stream().map(list1->modelMapper.map(list1,BookDto.class)).collect(Collectors.toList());
    }
}
