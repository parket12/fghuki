package com.mpt.journal.service;

import com.mpt.journal.model.CourseModel;

import java.util.List;

public interface CourseService {
    List<CourseModel> findAllCourses();
    List<CourseModel> findAllActiveCourses();
    CourseModel findCourseById(int id);
    CourseModel addCourse(CourseModel course);
    CourseModel updateCourse(CourseModel course);
    void deleteCourse(int id);
    void logicalDeleteCourse(int id);
    void deleteCourses(List<Integer> ids);
    void logicalDeleteCourses(List<Integer> ids);
    List<CourseModel> searchCourses(String searchTerm);
    List<CourseModel> filterCourses(String semester, Integer year, Integer minCredits);
    List<CourseModel> findCoursesWithPagination(int page, int size);
    long getTotalActiveCoursesCount();
}
