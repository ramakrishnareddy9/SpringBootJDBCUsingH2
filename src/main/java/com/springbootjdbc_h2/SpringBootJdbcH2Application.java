package com.springbootjdbc_h2;

import com.springbootjdbc_h2.model.Student;
import com.springbootjdbc_h2.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringBootJdbcH2Application {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringBootJdbcH2Application.class, args);
        Student student = (Student) context.getBean("student");
        student.setId(4);
        student.setName("Ramu");
        student.setMarks(90);

        StudentService service = (StudentService) context.getBean(StudentService.class,"studentService");
        service.addService(student);

        List<Student> students = service.getStudents();
        System.out.println(students);
    }
}
