package com.jerly.reactive.demo.services;

import org.springframework.stereotype.Service;

import com.jerly.reactive.demo.entities.Student;
import com.jerly.reactive.demo.repositories.StudentRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(
        StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @Override
    public Mono<Student> saveStudent(Student student)
    {
        return studentRepository.save(student);
    }

    @Override public Flux<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    @Override public Mono<Student> getStudentById(String id)
    {
        return studentRepository.findById(id);
    }

    @Override public Mono<Void> deleteStudent(String id)
    {
        return studentRepository.deleteById(id);
    }
}
