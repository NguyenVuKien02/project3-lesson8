package com.nvk.lesson8.repository;

import com.nvk.lesson8.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BookRepository extends JpaRepository<Book,
        Long> {
}