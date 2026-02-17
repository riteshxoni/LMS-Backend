package com.example.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.main.entity.Card;

public interface CardRepository extends JpaRepository<Card, Integer>
{

}
