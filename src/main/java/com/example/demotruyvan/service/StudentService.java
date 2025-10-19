package com.example.demotruyvan.service;

import com.example.demotruyvan.entity.Student;
import com.example.demotruyvan.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    public Optional<Student> findByStudentCode(String studentCode) {
        return studentRepository.findByStudentCode(studentCode);
    }
    
    public List<Student> findByFullNameContaining(String fullName) {
        return studentRepository.findByFullNameContainingIgnoreCase(fullName);
    }
    
    public List<Student> findByGender(Student.Gender gender) {
        return studentRepository.findByGender(gender);
    }
    
    public List<Student> findByStatus(Student.StudentStatus status) {
        return studentRepository.findByStatus(status);
    }
    
    public List<Student> findByClassName(String className) {
        return studentRepository.findByClassName(className);
    }
    
    public List<Student> findByGrade(String grade) {
        return studentRepository.findByGrade(grade);
    }
    
    public List<Student> findByGpaRange(Double minGpa, Double maxGpa) {
        return studentRepository.findByGpaBetween(minGpa, maxGpa);
    }
    
    public List<Student> findByDateOfBirthRange(LocalDate startDate, LocalDate endDate) {
        return studentRepository.findByDateOfBirthBetween(startDate, endDate);
    }
    
    public List<Student> findByGpaGreaterThan(Double gpa) {
        return studentRepository.findByGpaGreaterThan(gpa);
    }
    
    public List<Student> findByGpaLessThan(Double gpa) {
        return studentRepository.findByGpaLessThan(gpa);
    }
    
    public List<Student> findByBirthYear(Integer year) {
        return studentRepository.findByBirthYear(year);
    }
    
    public List<Student> findByNameStartingWith(String pattern) {
        return studentRepository.findByNameStartingWith(pattern);
    }
    
    public List<Student> findByAddressContaining(String keyword) {
        return studentRepository.findByAddressContaining(keyword);
    }
    
    public List<Student> findTopGpaStudents() {
        return studentRepository.findTopGpaStudents();
    }
    
    public List<Object[]> getStatisticsByGender() {
        return studentRepository.countByGender();
    }
    
    public List<Object[]> getStatisticsByClass() {
        return studentRepository.countByClass();
    }
    
    public List<Student> findAboveAverageGpa() {
        return studentRepository.findAboveAverageGpa();
    }
    
    public List<Student> findByMultipleConditions(Student.Gender gender, Student.StudentStatus status, String grade) {
        return studentRepository.findByGenderAndStatusAndGrade(gender, status, grade);
    }
    
    public List<Student> findByAgeRange(Integer minAge, Integer maxAge) {
        return studentRepository.findByAgeRange(minAge, maxAge);
    }
    
    public List<Student> findByGpaRangeAndGender(Double minGpa, Double maxGpa, Student.Gender gender) {
        return studentRepository.findByGpaRangeAndGender(minGpa, maxGpa, gender);
    }
}