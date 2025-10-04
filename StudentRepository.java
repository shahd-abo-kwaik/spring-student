package com.shahd.yahya.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shahd.yahya.models.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
    
}
