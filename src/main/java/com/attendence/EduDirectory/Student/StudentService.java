package com.attendence.EduDirectory.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    public StudentRepository repo;

    public void saveStudent(Student student) {
        repo.save(student);
    }

    public List<Student> showStudent() {
        return repo.findAll();
    }

    public void deleteById(long id) {
        repo.deleteById(id);
    }

    public Student geStudentById(long id) {
        return repo.findById(id).get();
    }
}
