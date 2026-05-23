package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) {
        this.service = service;//this helps to access methods
    }
    @GetMapping("/")
    public String home (Model model){
        model.addAttribute("students",service.getAll());
        model.addAttribute("student", new Student());
        return "index";
    }
    //All the html files are shown by  String methods
    public String home(){
        return "index";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/";//display to homepage only
    }
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable long id,Model model){
        Student student=service.getById(id);
        model.addAttribute("student",student);
        return "edit";
    }
    @PostMapping("/update")
    public String update(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/";//After updating goo to home-page
    }
    @GetMapping("/delete/{id}") //must use path variable to edit or delete
    public String delete(@PathVariable long id){
        service.delete(id);
        return "redirect:/";//After deleting go to Homepage
    }
}
