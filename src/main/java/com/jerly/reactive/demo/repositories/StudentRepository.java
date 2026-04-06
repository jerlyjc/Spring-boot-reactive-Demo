package com.jerly.reactive.demo.repositories;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.jerly.reactive.demo.entities.Student;

public interface StudentRepository
    extends ReactiveMongoRepository<Student, String> {
}