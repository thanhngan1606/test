package com.example.demotruyvan.util;

import com.example.demotruyvan.entity.Student;
import com.example.demotruyvan.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private StudentService studentService;
    
    @Override
    public void run(String... args) throws Exception {
        createSampleStudents();
    }
    
    private void createSampleStudents() {
        List<Student> sampleStudents = Arrays.asList(
            new Student("HS001", "Nguyễn Văn An", LocalDate.of(2005, 3, 15), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS002", "Trần Thị Bình", LocalDate.of(2005, 7, 22), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS003", "Lê Văn Cường", LocalDate.of(2004, 11, 8), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS004", "Phạm Thị Dung", LocalDate.of(2005, 1, 30), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS005", "Hoàng Văn Em", LocalDate.of(2004, 9, 12), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS006", "Vũ Thị Phương", LocalDate.of(2005, 5, 18), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS007", "Đặng Văn Giang", LocalDate.of(2004, 12, 25), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS008", "Bùi Thị Hoa", LocalDate.of(2005, 8, 3), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS009", "Ngô Văn Ích", LocalDate.of(2004, 4, 14), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS010", "Đinh Thị Kim", LocalDate.of(2005, 10, 7), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS011", "Phan Văn Long", LocalDate.of(2004, 6, 20), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS012", "Trương Thị Mai", LocalDate.of(2005, 2, 28), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS013", "Lý Văn Nam", LocalDate.of(2004, 8, 15), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS014", "Cao Thị Oanh", LocalDate.of(2005, 11, 9), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS015", "Tôn Văn Phúc", LocalDate.of(2004, 1, 16), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS016", "Hồ Thị Quỳnh", LocalDate.of(2005, 9, 23), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS017", "Võ Văn Rồng", LocalDate.of(2004, 7, 4), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS018", "Đỗ Thị Sương", LocalDate.of(2005, 3, 19), Student.Gender.NU, "Thuận thành-Bắc Ninh"),
            new Student("HS019", "Lưu Văn Tài", LocalDate.of(2004, 12, 1), Student.Gender.NAM, "Thuận thành-Bắc Ninh"),
            new Student("HS020", "Chu Thị Uyên", LocalDate.of(2005, 5, 26), Student.Gender.NU, "Thuận thành-Bắc Ninh")
        );
        
        setupStudentAttributes(sampleStudents);
        
        for (Student student : sampleStudents) {
            studentService.saveStudent(student);
        }
        
        System.out.println("Đã tạo " + sampleStudents.size() + " học sinh mẫu để test các hàm repository!");
    }
    
    private void setupStudentAttributes(List<Student> students) {
        String[] classNames = {
            "10A1", "10A2", "10A3", "11A1", "11A2", "11A3", "12A1", "12A2", "12A3",
            "10A1", "10A2", "10A3", "11A1", "11A2", "11A3", "12A1", "12A2", "12A3",
            "10A1", "10A2"
        };
        
        String[] grades = {
            "10", "10", "10", "11", "11", "11", "12", "12", "12",
            "10", "10", "10", "11", "11", "11", "12", "12", "12",
            "10", "10"
        };
        
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            
            student.setClassName(classNames[i]);
            student.setGrade(grades[i]);
            student.setGpa(2.5 + (i * 0.1) + Math.random() * 0.5); // GPA từ 2.5 đến 4.0
            
            if (i < 15) {
                student.setStatus(Student.StudentStatus.DANG_HOC);
            } else if (i < 18) {
                student.setStatus(Student.StudentStatus.DA_TOT_NGHIEP);
            } else {
                student.setStatus(Student.StudentStatus.TAM_NGHI);
            }
        }
    }
}