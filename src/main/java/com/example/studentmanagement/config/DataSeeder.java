package com.example.studentmanagement.config;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Seeds a few students on startup so the API / Swagger UI is immediately usable.
 */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedStudents(StudentRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
            List<Student> students = List.of(
                    new Student("LACHGAR", "Mohamed", fmt.parse("1985-09-01")),
                    new Student("BENNANI", "Sara", fmt.parse("1990-04-12")),
                    new Student("EL FASSI", "Youssef", fmt.parse("1985-11-23")),
                    new Student("AMRANI", "Imane", fmt.parse("1997-02-08")),
                    new Student("TAZI", "Hamza", fmt.parse("1990-06-30"))
            );
            repository.saveAll(students);
            System.out.println("[SEED] " + students.size() + " etudiants inseres dans la base studentdb");
        };
    }
}
