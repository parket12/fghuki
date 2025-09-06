package com.mpt.journal.service;


import com.mpt.journal.entity.StudentEntity;
import com.mpt.journal.model.StudentModel;

import java.util.List;

public interface StudentService {
    public List<StudentModel> findAllStudent();
    public List<StudentModel> findAllActiveStudents();
    public StudentModel findStudentById(int id);
    public StudentModel addStudent(StudentModel student);
    public StudentModel updateStudent(StudentModel student);
    public void deleteStudent(int id);
    public void logicalDeleteStudent(int id);
    public void deleteStudents(List<Integer> ids);
    public void logicalDeleteStudents(List<Integer> ids);
    public List<StudentModel> searchStudents(String searchTerm);
    public List<StudentModel> filterStudents(String name, String lastName, String firstName);
    public List<StudentModel> findStudentsWithPagination(int page, int size);
    public long getTotalActiveStudentsCount();
}
