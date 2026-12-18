package com.studentmangementsystem.studentmangementsystem.studentmanagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.studentmangementsystem.studentmangementsystem.studentmanagement.entity.student;
import com.studentmangementsystem.studentmangementsystem.studentmanagement.stdservice.stdservice;

@Controller
public class controller {

    private final stdservice service;

    @Autowired
    public controller(stdservice service) {
        this.service = service;
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/student")
    public String getAllstudent(Model model) {
        model.addAttribute("students", service.getAllstudent());
        return "student";
    }

    @GetMapping("/students/new")
    public String addstudent(Model model) {
        student student = new student();
        model.addAttribute("student", student);
        return "addstudent";
    }
    @PostMapping("/students")
    public String savestudent(@ModelAttribute("student") student student) {
        service.savestudent(student);
        return "redirect:/student";
    }
    @GetMapping("/students/{id}/edit")
    public String editstudent(@PathVariable("id") int id, Model model) {
        model.addAttribute("student", service.getstudentById(id));
        return "editstudent";
    }

    @PostMapping("/students/{id}/edit")
    public String updatestudent(@PathVariable("id") int id,
            @ModelAttribute("student") student student) {
        student.setId(id);
        service.updatestudent(student);
        return "redirect:/student";
    }

    @GetMapping("/students/{id}/delete")
    public String deletestudent(@PathVariable("id") int id) {
        service.deleteStudentById(id);
        return "redirect:/student";
    }

}