package com.example.studentmanagemant.repository;

import com.example.studentmanagemant.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void whenFindAll_thenReturnPage() {
        // Given
        Student student = Student.builder()
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();
        entityManager.persist(student);
        entityManager.flush();

        Pageable pageable = PageRequest.of(0, 10);

        // When
        Page<Student> found = studentRepository.findAll(pageable);

        // Then
        assertThat(found.getContent()).hasSize(1);
        assertThat(found.getContent().get(0).getName()).isEqualTo(student.getName());
    }

    @Test
    void whenSearchByName_thenReturnPage() {
        // Given
        Student student = Student.builder()
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();
        entityManager.persist(student);
        entityManager.flush();

        Pageable pageable = PageRequest.of(0, 10);

        // When
        Page<Student> found = studentRepository.searchStudents("John", pageable);

        // Then
        assertThat(found.getContent()).hasSize(1);
        assertThat(found.getContent().get(0).getName()).isEqualTo(student.getName());
    }

    @Test
    void whenEmailExists_thenReturnTrue() {
        // Given
        Student student = Student.builder()
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();
        entityManager.persist(student);
        entityManager.flush();

        // When
        boolean exists = studentRepository.existsByEmail("john.doe@example.com");

        // Then
        assertThat(exists).isTrue();
    }
}