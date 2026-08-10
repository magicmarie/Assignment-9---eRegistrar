package edu.mum.cs425.eregistrar.controller;

import edu.mum.cs425.eregistrar.model.Student;
import edu.mum.cs425.eregistrar.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/eregistrar/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("students", studentService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "students/list";
    }

    @GetMapping("/new")
    public String newStudentForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("formTitle", "Register a New Student");
        return "students/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("student") Student student,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Register a New Student");
            return "students/form";
        }
        studentService.save(student);
        redirectAttributes.addFlashAttribute("message",
                "Registered " + student.getFullName() + " (" + student.getStudentNumber() + ")");
        return "redirect:/eregistrar/students";
    }

    @GetMapping("/{id}/edit")
    public String editStudentForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        model.addAttribute("formTitle", "Edit Student Registration");
        return "students/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                          @Valid @ModelAttribute("student") Student student,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Edit Student Registration");
            return "students/form";
        }
        student.setStudentId(id);
        studentService.save(student);
        redirectAttributes.addFlashAttribute("message",
                "Updated " + student.getFullName() + " (" + student.getStudentNumber() + ")");
        return "redirect:/eregistrar/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Student student = studentService.findById(id);
        studentService.deleteById(id);
        redirectAttributes.addFlashAttribute("message",
                "Deleted " + student.getFullName() + " (" + student.getStudentNumber() + ")");
        return "redirect:/eregistrar/students";
    }
}
