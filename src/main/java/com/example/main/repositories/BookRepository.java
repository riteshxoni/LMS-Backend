package com.example.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.main.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>
{

}
