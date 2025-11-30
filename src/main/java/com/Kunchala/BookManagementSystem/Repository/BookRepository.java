package com.Kunchala.BookManagementSystem.Repository;

import com.Kunchala.BookManagementSystem.Entity.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<BookEntity,Long> {

    @Override
    Optional<BookEntity> findById(Long aLong);

    BookEntity findByBookName(String bookName);

    Page<BookEntity> findAll(Pageable pageable);

    List<BookEntity> findByPriceBetween(int min, int max);
}

