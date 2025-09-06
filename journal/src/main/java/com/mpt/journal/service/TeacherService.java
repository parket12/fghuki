package com.mpt.journal.service;

import com.mpt.journal.model.TeacherModel;

import java.util.List;

public interface TeacherService {
    List<TeacherModel> findAllTeachers();
    List<TeacherModel> findAllActiveTeachers();
    TeacherModel findTeacherById(int id);
    TeacherModel addTeacher(TeacherModel teacher);
    TeacherModel updateTeacher(TeacherModel teacher);
    void deleteTeacher(int id);
    void logicalDeleteTeacher(int id);
    void deleteTeachers(List<Integer> ids);
    void logicalDeleteTeachers(List<Integer> ids);
    List<TeacherModel> searchTeachers(String searchTerm);
    List<TeacherModel> filterTeachers(String department, String email, String phone);
    List<TeacherModel> findTeachersWithPagination(int page, int size);
    long getTotalActiveTeachersCount();
}
