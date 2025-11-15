package com.example.studentmanagemant.service;

import com.example.studentmanagemant.model.Student;
import com.example.studentmanagemant.repository.StudentRepository;
import com.example.studentmanagemant.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Test
    void whenGetAllStudents_thenReturnPage() {
        // Given
        Pageable pageable = PageRequest.of(0, 10);
        Student student = Student.builder()
                .id(1L)
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();
        Page<Student> expectedPage = new PageImpl<>(Arrays.asList(student));

        when(studentRepository.findAll(pageable)).thenReturn(expectedPage);

        // When
        Page<Student> result = studentService.getAllStudents(pageable);

        // Then
        assertThat(result).isEqualTo(expectedPage);
        verify(studentRepository, times(1)).findAll(pageable);
    }

    @Test
    void whenGetStudentById_thenReturnStudent() {
        // Given
        Long studentId = 1L;
        Student student = Student.builder()
                .id(studentId)
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));

        // When
        Student found = studentService.getStudentById(studentId);

        // Then
        assertThat(found).isEqualTo(student);
        verify(studentRepository, times(1)).findById(studentId);
    }

    @Test
    void whenSaveStudent_thenReturnSavedStudent() {
        // Given
        Student student = Student.builder()
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();

        Student savedStudent = Student.builder()
                .id(1L)
                .name("John Doe")
                .className("CS101")
                .email("john.doe@example.com")
                .score(8.5)
                .build();

        when(studentRepository.existsByEmail(student.getEmail())).thenReturn(false);
        when(studentRepository.save(student)).thenReturn(savedStudent);

        // When
        Student result = studentService.saveStudent(student);

        // Then
        assertThat(result.getId()).isEqualTo(1L);
        verify(studentRepository, times(1)).save(student);
    }
}