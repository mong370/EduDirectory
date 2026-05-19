package com.attendence.EduDirectory.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    @Autowired
    public StudentService service;

    @GetMapping("/sadd")
    public String home(){
        return "Student/sadd";
    }

    @PostMapping("/ssave")
    public String save(@ModelAttribute Student student){
        service.saveStudent(student);
        return "redirect:/sadd";
    }

    @GetMapping("/slist")
    public String list(Model model){
        model.addAttribute("students", service.showStudent());
        model.addAttribute("student", new Student());
        return "Student/slist";
    }

    @GetMapping("/supdate")
    public String update(Model model){
        model.addAttribute("students", service.showStudent());
        model.addAttribute("student", new Student());
        return "Student/supdate";
    }

    @GetMapping("/sdelete/{id}")
    public String deleteById(@PathVariable long id){
        service.deleteById(id);
        return "redirect:/supdate";
    }
    @GetMapping("/sedit/{id}")
    public String getStudentById(@PathVariable long id, Model model){
        Student student = service.geStudentById(id);
        model.addAttribute("student", student);
        return "Student/sedit";
    }
}
