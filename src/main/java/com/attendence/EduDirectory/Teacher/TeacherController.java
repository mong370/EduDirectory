package com.attendence.EduDirectory.Teacher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TeacherController {
    @Autowired
    public TeacherService service;

    @GetMapping("/tadd")
    public String addForm() {
        return "Teacher/tadd";  // goes to templates/teacher/add.html
    }

    @PostMapping("/tsave")
    public String save(@ModelAttribute Teacher teacher){
        service.saveTeacher(teacher);
        return "redirect:/tadd";
    }

    @GetMapping("/tlist")
    public String list(Model model){
        model.addAttribute("teachers", service.getAllTeachers());
        model.addAttribute("teacher", new Teacher());
        return "Teacher/tlist";
    }

    @GetMapping("/tupdate")
    public String update(Model model){
        model.addAttribute("teachers", service.getAllTeachers());
        model.addAttribute("teacher", new Teacher());
        return "Teacher/tupdate";
    }
    @GetMapping("/tdelete/{id}")
    public String deleteById(@PathVariable long id){
        service.deleteById(id);
        return "redirect:/tupdate";
    }

    @GetMapping("/tedit/{id}")
    public String editForm(@PathVariable long id, Model model){
        Teacher teacher = service.getTeacherById(id);
        model.addAttribute("teacher", teacher);
        return "Teacher/tedit";
    }

}
