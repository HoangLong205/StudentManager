package com.example.studentmanagemant.repository;

import com.example.studentmanagemant.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Page<Student> findAll(Pageable pageable);

    @Query("SELECT s FROM Student s WHERE s.name LIKE %:keyword% OR s.className LIKE %:keyword% OR s.email LIKE %:keyword%")
    Page<Student> searchStudents(@Param("keyword") String keyword, Pageable pageable);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}