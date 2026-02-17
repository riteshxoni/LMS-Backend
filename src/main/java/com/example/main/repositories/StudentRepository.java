package com.example.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.main.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>
{

}
