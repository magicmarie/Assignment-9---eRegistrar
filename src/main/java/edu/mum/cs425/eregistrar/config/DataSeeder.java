package edu.mum.cs425.eregistrar.config;

import edu.mum.cs425.eregistrar.model.Student;
import edu.mum.cs425.eregistrar.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public DataSeeder(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) {
        if (studentRepository.count() > 0) {
            return;
        }

        studentRepository.save(student("000-61-0001", "Anna", "", "Smith", 3.78,
                LocalDate.of(2019, 5, 12), "No"));
        studentRepository.save(student("000-61-0002", "Kwame", "Kofi", "Mensah", 3.42,
                LocalDate.of(2021, 8, 23), "Yes"));
        studentRepository.save(student("000-61-0003", "Mei", "", "Chen", 3.95,
                LocalDate.of(2020, 1, 15), "Yes"));
        studentRepository.save(student("000-61-0004", "Carlos", "Andres", "Diaz", null,
                LocalDate.of(2023, 9, 1), "No"));
    }

    private Student student(String number, String firstName, String middleName, String lastName,
                             Double cgpa, LocalDate enrollmentDate, String isInternational) {
        Student student = new Student();
        student.setStudentNumber(number);
        student.setFirstName(firstName);
        student.setMiddleName(middleName);
        student.setLastName(lastName);
        student.setCgpa(cgpa);
        student.setEnrollmentDate(enrollmentDate);
        student.setIsInternational(isInternational);
        return student;
    }
}
