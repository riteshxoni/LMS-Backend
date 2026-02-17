package com.example.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.main.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Integer>
{

}
