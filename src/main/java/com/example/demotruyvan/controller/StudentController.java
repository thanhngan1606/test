package com.example.demotruyvan.controller;

import com.example.demotruyvan.entity.Student;

import com.example.demotruyvan.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.saveStudent(student);
            return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Optional<Student> existingStudent = studentService.getStudentById(id);
        if (existingStudent.isPresent()) {
            student.setId(id);
            Student updatedStudent = studentService.saveStudent(student);
            return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/code/{studentCode}")
    public ResponseEntity<Student> getStudentByCode(@PathVariable String studentCode) {
        Optional<Student> student = studentService.findByStudentCode(studentCode);
        return student.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/search/name")
    public ResponseEntity<List<Student>> searchStudentsByName(@RequestParam String fullName) {
        List<Student> students = studentService.findByFullNameContaining(fullName);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/gender/{gender}")
    public ResponseEntity<List<Student>> getStudentsByGender(@PathVariable Student.Gender gender) {
        List<Student> students = studentService.findByGender(gender);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Student>> getStudentsByStatus(@PathVariable Student.StudentStatus status) {
        List<Student> students = studentService.findByStatus(status);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/class/{className}")
    public ResponseEntity<List<Student>> getStudentsByClass(@PathVariable String className) {
        List<Student> students = studentService.findByClassName(className);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/grade/{grade}")
    public ResponseEntity<List<Student>> getStudentsByGrade(@PathVariable String grade) {
        List<Student> students = studentService.findByGrade(grade);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
  
    @GetMapping("/gpa-range")
    public ResponseEntity<List<Student>> getStudentsByGpaRange(
            @RequestParam Double minGpa, 
            @RequestParam Double maxGpa) {
        List<Student> students = studentService.findByGpaRange(minGpa, maxGpa);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
   
    @GetMapping("/birth-date-range")
    public ResponseEntity<List<Student>> getStudentsByBirthDateRange(
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        List<Student> students = studentService.findByDateOfBirthRange(start, end);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/gpa-greater-than")
    public ResponseEntity<List<Student>> getStudentsByGpaGreaterThan(@RequestParam Double gpa) {
        List<Student> students = studentService.findByGpaGreaterThan(gpa);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/gpa-less-than")
    public ResponseEntity<List<Student>> getStudentsByGpaLessThan(@RequestParam Double gpa) {
        List<Student> students = studentService.findByGpaLessThan(gpa);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
 
    @GetMapping("/birth-year/{year}")
    public ResponseEntity<List<Student>> getStudentsByBirthYear(@PathVariable Integer year) {
        List<Student> students = studentService.findByBirthYear(year);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/name-starting-with")
    public ResponseEntity<List<Student>> getStudentsByNameStartingWith(@RequestParam String pattern) {
        List<Student> students = studentService.findByNameStartingWith(pattern);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/search/address")
    public ResponseEntity<List<Student>> searchStudentsByAddress(@RequestParam String keyword) {
        List<Student> students = studentService.findByAddressContaining(keyword);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/top-gpa")
    public ResponseEntity<List<Student>> getTopGpaStudents() {
        List<Student> students = studentService.findTopGpaStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
   
    @GetMapping("/statistics/gender")
    public ResponseEntity<List<Object[]>> getStudentStatisticsByGender() {
        List<Object[]> statistics = studentService.getStatisticsByGender();
        return new ResponseEntity<>(statistics, HttpStatus.OK);
    }
    
    @GetMapping("/statistics/class")
    public ResponseEntity<List<Object[]>> getStudentStatisticsByClass() {
        List<Object[]> statistics = studentService.getStatisticsByClass();
        return new ResponseEntity<>(statistics, HttpStatus.OK);
    }
    
    @GetMapping("/above-average-gpa")
    public ResponseEntity<List<Student>> getStudentsAboveAverageGpa() {
        List<Student> students = studentService.findAboveAverageGpa();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
  
    @GetMapping("/multiple-conditions")
    public ResponseEntity<List<Student>> getStudentsByMultipleConditions(
            @RequestParam(required = false) Student.Gender gender,
            @RequestParam(required = false) Student.StudentStatus status,
            @RequestParam(required = false) String grade) {
        List<Student> students = studentService.findByMultipleConditions(gender, status, grade);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    @GetMapping("/age-range")
    public ResponseEntity<List<Student>> getStudentsByAgeRange(
            @RequestParam Integer minAge, 
            @RequestParam Integer maxAge) {
        List<Student> students = studentService.findByAgeRange(minAge, maxAge);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    
    @GetMapping("/gpa-range-and-gender")
    public ResponseEntity<List<Student>> getStudentsByGpaRangeAndGender(
            @RequestParam Double minGpa, 
            @RequestParam Double maxGpa,
            @RequestParam Student.Gender gender) {
        List<Student> students = studentService.findByGpaRangeAndGender(minGpa, maxGpa, gender);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
}