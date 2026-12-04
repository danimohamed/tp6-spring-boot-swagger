package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    public boolean delete(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            return false;
        }
        studentRepository.delete(student);
        return true;
    }

    @Transactional(readOnly = true)
    public Student get(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new NoSuchElementException("Etudiant introuvable : id=" + id);
        }
        return student;
    }

    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public long countStudents() {
        return studentRepository.count();
    }

    @Transactional(readOnly = true)
    public Collection<Object[]> findNbrStudentByYear() {
        return studentRepository.findNbrStudentByYear();
    }

    @Transactional(readOnly = true)
    public Collection<Student> search(String q) {
        return studentRepository.search("%" + q + "%");
    }
}
