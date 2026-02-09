package com.example.DEA.tute4.repository;

import com.example.DEA.tute4.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}