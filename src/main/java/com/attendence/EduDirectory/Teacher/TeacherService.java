package com.attendence.EduDirectory.Teacher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    @Autowired
    public TeacherRepository repo;
    public void saveTeacher(Teacher teacher) {
        repo.save(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return repo.findAll();
    }

    public void deleteById(long id) {
        repo.deleteById(id);
    }

    public Teacher getTeacherById(long id) {
        return repo.findById(id).get();
    }
}