package com.mpt.journal.service;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.repository.InMemoryCourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryCourseServiceImpl implements CourseService {

    private final InMemoryCourseRepository courseRepository;

    public InMemoryCourseServiceImpl(InMemoryCourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseModel> findAllCourses() {
        return courseRepository.findAllCourses();
    }

    @Override
    public List<CourseModel> findAllActiveCourses() {
        return courseRepository.findAllActiveCourses();
    }

    @Override
    public CourseModel findCourseById(int id) {
        return courseRepository.findCourseById(id);
    }

    @Override
    public CourseModel addCourse(CourseModel course) {
        return courseRepository.addCourse(course);
    }

    @Override
    public CourseModel updateCourse(CourseModel course) {
        return courseRepository.updateCourse(course);
    }

    @Override
    public void deleteCourse(int id) {
        courseRepository.deleteCourse(id);
    }

    @Override
    public void logicalDeleteCourse(int id) {
        courseRepository.logicalDeleteCourse(id);
    }

    @Override
    public void deleteCourses(List<Integer> ids) {
        courseRepository.deleteCourses(ids);
    }

    @Override
    public void logicalDeleteCourses(List<Integer> ids) {
        courseRepository.logicalDeleteCourses(ids);
    }

    @Override
    public List<CourseModel> searchCourses(String searchTerm) {
        return courseRepository.searchCourses(searchTerm);
    }

    @Override
    public List<CourseModel> filterCourses(String semester, Integer year, Integer minCredits) {
        return courseRepository.filterCourses(semester, year, minCredits);
    }

    @Override
    public List<CourseModel> findCoursesWithPagination(int page, int size) {
        return courseRepository.findCoursesWithPagination(page, size);
    }

    @Override
    public long getTotalActiveCoursesCount() {
        return courseRepository.getTotalActiveCoursesCount();
    }
}
