package com.mpt.journal.controller;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public String getAllTeachers(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String search,
                                @RequestParam(required = false) String department,
                                @RequestParam(required = false) String email,
                                @RequestParam(required = false) String phone,
                                Model model) {
        
        List<TeacherModel> teachers;
        
        if (search != null && !search.trim().isEmpty()) {
            teachers = teacherService.searchTeachers(search);
        } else if (department != null || email != null || phone != null) {
            teachers = teacherService.filterTeachers(department, email, phone);
        } else {
            teachers = teacherService.findTeachersWithPagination(page, size);
        }
        
        long totalCount = teacherService.getTotalActiveTeachersCount();
        int totalPages = (int) Math.ceil((double) totalCount / size);
        
        model.addAttribute("teachers", teachers);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("search", search);
        model.addAttribute("department", department);
        model.addAttribute("email", email);
        model.addAttribute("phone", phone);
        
        return "teacherList";
    }

    @PostMapping("/add")
    public String addTeacher(@RequestParam String firstName,
                            @RequestParam String lastName,
                            @RequestParam String middleName,
                            @RequestParam String department,
                            @RequestParam String email,
                            @RequestParam String phone) {
        TeacherModel newTeacher = new TeacherModel(0, firstName, lastName, middleName, department, email, phone);
        teacherService.addTeacher(newTeacher);
        return "redirect:/teachers";
    }

    @PostMapping("/update")
    public String updateTeacher(@RequestParam int id,
                               @RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam String middleName,
                               @RequestParam String department,
                               @RequestParam String email,
                               @RequestParam String phone) {
        TeacherModel updatedTeacher = new TeacherModel(id, firstName, lastName, middleName, department, email, phone);
        teacherService.updateTeacher(updatedTeacher);
        return "redirect:/teachers";
    }

    @PostMapping("/delete")
    public String deleteTeacher(@RequestParam int id) {
        teacherService.deleteTeacher(id);
        return "redirect:/teachers";
    }

    @PostMapping("/logical-delete")
    public String logicalDeleteTeacher(@RequestParam int id) {
        teacherService.logicalDeleteTeacher(id);
        return "redirect:/teachers";
    }

    @PostMapping("/delete-multiple")
    public String deleteTeachers(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        teacherService.deleteTeachers(idList);
        return "redirect:/teachers";
    }

    @PostMapping("/logical-delete-multiple")
    public String logicalDeleteTeachers(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        teacherService.logicalDeleteTeachers(idList);
        return "redirect:/teachers";
    }
}
