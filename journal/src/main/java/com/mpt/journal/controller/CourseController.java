package com.mpt.journal.controller;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public String getAllCourses(@RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size,
                               @RequestParam(required = false) String search,
                               @RequestParam(required = false) String semester,
                               @RequestParam(required = false) Integer year,
                               @RequestParam(required = false) Integer minCredits,
                               Model model) {
        
        List<CourseModel> courses;
        
        if (search != null && !search.trim().isEmpty()) {
            courses = courseService.searchCourses(search);
        } else if (semester != null || year != null || minCredits != null) {
            courses = courseService.filterCourses(semester, year, minCredits);
        } else {
            courses = courseService.findCoursesWithPagination(page, size);
        }
        
        long totalCount = courseService.getTotalActiveCoursesCount();
        int totalPages = (int) Math.ceil((double) totalCount / size);
        
        model.addAttribute("courses", courses);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("search", search);
        model.addAttribute("semester", semester);
        model.addAttribute("year", year);
        model.addAttribute("minCredits", minCredits);
        
        return "courseList";
    }

    @PostMapping("/add")
    public String addCourse(@RequestParam String name,
                           @RequestParam String description,
                           @RequestParam int credits,
                           @RequestParam String semester,
                           @RequestParam int year) {
        CourseModel newCourse = new CourseModel(0, name, description, credits, semester, year);
        courseService.addCourse(newCourse);
        return "redirect:/courses";
    }

    @PostMapping("/update")
    public String updateCourse(@RequestParam int id,
                              @RequestParam String name,
                              @RequestParam String description,
                              @RequestParam int credits,
                              @RequestParam String semester,
                              @RequestParam int year) {
        CourseModel updatedCourse = new CourseModel(id, name, description, credits, semester, year);
        courseService.updateCourse(updatedCourse);
        return "redirect:/courses";
    }

    @PostMapping("/delete")
    public String deleteCourse(@RequestParam int id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }

    @PostMapping("/logical-delete")
    public String logicalDeleteCourse(@RequestParam int id) {
        courseService.logicalDeleteCourse(id);
        return "redirect:/courses";
    }

    @PostMapping("/delete-multiple")
    public String deleteCourses(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        courseService.deleteCourses(idList);
        return "redirect:/courses";
    }

    @PostMapping("/logical-delete-multiple")
    public String logicalDeleteCourses(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        courseService.logicalDeleteCourses(idList);
        return "redirect:/courses";
    }
}
