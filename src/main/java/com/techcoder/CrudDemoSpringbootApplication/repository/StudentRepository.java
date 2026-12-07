package com.techcoder.CrudDemoSpringbootApplication.repository;

import com.techcoder.CrudDemoSpringbootApplication.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByIdAndDeleteIsFalse(Long id);

    List<Student> findByDeleteIsFalse();
    boolean existsByRollNo(int rollNo);
    List<Student> findByNameStartingWithIgnoreCaseAndDeleteIsFalse(String trim);

    Boolean existsByEmail(String email);
}