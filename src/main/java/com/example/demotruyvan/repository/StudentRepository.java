package com.example.demotruyvan.repository;

import com.example.demotruyvan.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    Optional<Student> findByStudentCode(String studentCode);

    List<Student> findByFullNameContainingIgnoreCase(String fullName);
    
    List<Student> findByGender(Student.Gender gender);
    
    List<Student> findByStatus(Student.StudentStatus status);
    
    List<Student> findByClassName(String className);
    
    List<Student> findByGrade(String grade);
    
    List<Student> findByGpaBetween(Double minGpa, Double maxGpa);

    List<Student> findByDateOfBirthBetween(LocalDate startDate, LocalDate endDate);
    
    List<Student> findByGpaGreaterThan(Double gpa);
    
    List<Student> findByGpaLessThan(Double gpa);
    
    @Query("SELECT s FROM Student s WHERE YEAR(s.dateOfBirth) = :year")
    List<Student> findByBirthYear(@Param("year") Integer year);
    
    @Query("SELECT s FROM Student s WHERE s.fullName LIKE :pattern")
    List<Student> findByNameStartingWith(@Param("pattern") String pattern);
    
    @Query("SELECT s FROM Student s WHERE s.address LIKE %:keyword%")
    List<Student> findByAddressContaining(@Param("keyword") String keyword);
    
    @Query("SELECT s FROM Student s WHERE s.gpa = (SELECT MAX(s2.gpa) FROM Student s2)")
    List<Student> findTopGpaStudents();
    
    @Query("SELECT s.gender, COUNT(s) FROM Student s GROUP BY s.gender")
    List<Object[]> countByGender();
    
    @Query("SELECT s.className, COUNT(s) FROM Student s GROUP BY s.className")
    List<Object[]> countByClass();
    
    @Query("SELECT s FROM Student s WHERE s.gpa > (SELECT AVG(s2.gpa) FROM Student s2)")
    List<Student> findAboveAverageGpa();
    
    List<Student> findByGenderAndStatusAndGrade(Student.Gender gender, Student.StudentStatus status, String grade);
    
    @Query("SELECT s FROM Student s WHERE YEAR(CURRENT_DATE) - YEAR(s.dateOfBirth) BETWEEN :minAge AND :maxAge")
    List<Student> findByAgeRange(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);
    
    @Query("SELECT s FROM Student s WHERE s.gpa BETWEEN :minGpa AND :maxGpa AND s.gender = :gender")
    List<Student> findByGpaRangeAndGender(@Param("minGpa") Double minGpa, @Param("maxGpa") Double maxGpa, @Param("gender") Student.Gender gender);
}