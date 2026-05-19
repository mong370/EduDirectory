package com.attendence.EduDirectory.Teacher;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "teacher")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int mobile;
    private String email;
    private Integer salary;
    private String designation;
    private String qualification;
    private String experience;
    private String gender;
    private String address;
}