package edu.mum.cs425.eregistrar.repository;

import edu.mum.cs425.eregistrar.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("select s from Student s where "
            + "lower(s.studentNumber) like lower(concat('%', :keyword, '%')) "
            + "or lower(s.firstName) like lower(concat('%', :keyword, '%')) "
            + "or lower(s.middleName) like lower(concat('%', :keyword, '%')) "
            + "or lower(s.lastName) like lower(concat('%', :keyword, '%')) "
            + "order by s.lastName, s.firstName")
    List<Student> search(@Param("keyword") String keyword);

    List<Student> findAllByOrderByLastNameAscFirstNameAsc();
}
