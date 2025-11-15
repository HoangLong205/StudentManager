package com.example.studentmanagemant.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{student.name.notblank}")
    @Size(min = 2, max = 50, message = "{student.name.size}")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "{student.className.notblank}")
    @Size(min = 2, max = 20, message = "{student.className.size}")
    @Column(name = "class_name", nullable = false)
    private String className;

    @NotBlank(message = "{student.email.notblank}")
    @Email(message = "{student.email.valid}")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "{student.score.notnull}")
    @DecimalMin(value = "0.0", message = "{student.score.min}")
    @DecimalMax(value = "10.0", message = "{student.score.max}")
    @Column(nullable = false)
    private Double score;
}