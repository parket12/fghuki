package com.mpt.journal.repository;

import com.mpt.journal.model.CourseModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository
public class InMemoryCourseRepository {
    private List<CourseModel> courses = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public CourseModel addCourse(CourseModel course) {
        course.setId(idCounter.getAndIncrement());
        courses.add(course);
        return course;
    }

    public CourseModel updateCourse(CourseModel course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == course.getId()) {
                courses.set(i, course);
                return course;
            }
        }
        return null;
    }

    public void deleteCourse(int id) {
        courses.removeIf(course -> course.getId() == id);
    }

    public void logicalDeleteCourse(int id) {
        courses.stream()
                .filter(course -> course.getId() == id)
                .findFirst()
                .ifPresent(course -> course.setDeleted(true));
    }

    public void deleteCourses(List<Integer> ids) {
        courses.removeIf(course -> ids.contains(course.getId()));
    }

    public void logicalDeleteCourses(List<Integer> ids) {
        courses.stream()
                .filter(course -> ids.contains(course.getId()))
                .forEach(course -> course.setDeleted(true));
    }

    public List<CourseModel> findAllCourses() {
        return new ArrayList<>(courses);
    }

    public List<CourseModel> findAllActiveCourses() {
        return courses.stream()
                .filter(course -> !course.isDeleted())
                .collect(Collectors.toList());
    }

    public CourseModel findCourseById(int id) {
        return courses.stream()
                .filter(course -> course.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<CourseModel> searchCourses(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return findAllActiveCourses();
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase();
        return courses.stream()
                .filter(course -> !course.isDeleted())
                .filter(course -> 
                    course.getName().toLowerCase().contains(lowerSearchTerm) ||
                    course.getDescription().toLowerCase().contains(lowerSearchTerm) ||
                    course.getSemester().toLowerCase().contains(lowerSearchTerm) ||
                    String.valueOf(course.getCredits()).contains(lowerSearchTerm) ||
                    String.valueOf(course.getYear()).contains(lowerSearchTerm)
                )
                .collect(Collectors.toList());
    }

    public List<CourseModel> filterCourses(String semester, Integer year, Integer minCredits) {
        return courses.stream()
                .filter(course -> !course.isDeleted())
                .filter(course -> semester == null || semester.isEmpty() || 
                        course.getSemester().toLowerCase().contains(semester.toLowerCase()))
                .filter(course -> year == null || course.getYear() == year)
                .filter(course -> minCredits == null || course.getCredits() >= minCredits)
                .collect(Collectors.toList());
    }

    public List<CourseModel> findCoursesWithPagination(int page, int size) {
        int start = page * size;
        
        if (start >= courses.size()) {
            return new ArrayList<>();
        }
        
        return courses.stream()
                .filter(course -> !course.isDeleted())
                .skip(start)
                .limit(size)
                .collect(Collectors.toList());
    }

    public long getTotalActiveCoursesCount() {
        return courses.stream()
                .filter(course -> !course.isDeleted())
                .count();
    }
}
