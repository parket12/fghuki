package com.mpt.journal.controller;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


//Основная бизнес-логика нашего проекта
@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public String getAllStudents(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String search,
                                @RequestParam(required = false) String name,
                                @RequestParam(required = false) String lastName,
                                @RequestParam(required = false) String firstName,
                                Model model) {
        
        List<StudentModel> students;
        
        if (search != null && !search.trim().isEmpty()) {
            students = studentService.searchStudents(search);
        } else if (name != null || lastName != null || firstName != null) {
            students = studentService.filterStudents(name, lastName, firstName);
        } else {
            students = studentService.findStudentsWithPagination(page, size);
        }
        
        long totalCount = studentService.getTotalActiveStudentsCount();
        int totalPages = (int) Math.ceil((double) totalCount / size);
        
        model.addAttribute("students", students);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("search", search);
        model.addAttribute("name", name);
        model.addAttribute("lastName", lastName);
        model.addAttribute("firstName", firstName);
        
        return "studentList";
    }

    @PostMapping("/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String lastName,
                             @RequestParam String firstName,
                             @RequestParam String middleName) {
        StudentModel newStudent = new StudentModel(0, name, lastName, firstName, middleName);
        studentService.addStudent(newStudent);
        return "redirect:/students";
    }

    @PostMapping("/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam String name,
                                @RequestParam String lastName,
                                @RequestParam String firstName,
                                @RequestParam String middleName) {
        StudentModel updatedStudent = new StudentModel(id, name, lastName, firstName, middleName);
        studentService.updateStudent(updatedStudent);
        return "redirect:/students";
    }

    @PostMapping("/delete")
    public String deleteStudent(@RequestParam int id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }

    @PostMapping("/logical-delete")
    public String logicalDeleteStudent(@RequestParam int id) {
        studentService.logicalDeleteStudent(id);
        return "redirect:/students";
    }

    @PostMapping("/delete-multiple")
    public String deleteStudents(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        studentService.deleteStudents(idList);
        return "redirect:/students";
    }

    @PostMapping("/logical-delete-multiple")
    public String logicalDeleteStudents(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        studentService.logicalDeleteStudents(idList);
        return "redirect:/students";
    }
}
