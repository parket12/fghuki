package com.mpt.journal.service;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.repository.InMemoryTeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryTeacherServiceImpl implements TeacherService {

    private final InMemoryTeacherRepository teacherRepository;

    public InMemoryTeacherServiceImpl(InMemoryTeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public List<TeacherModel> findAllTeachers() {
        return teacherRepository.findAllTeachers();
    }

    @Override
    public List<TeacherModel> findAllActiveTeachers() {
        return teacherRepository.findAllActiveTeachers();
    }

    @Override
    public TeacherModel findTeacherById(int id) {
        return teacherRepository.findTeacherById(id);
    }

    @Override
    public TeacherModel addTeacher(TeacherModel teacher) {
        return teacherRepository.addTeacher(teacher);
    }

    @Override
    public TeacherModel updateTeacher(TeacherModel teacher) {
        return teacherRepository.updateTeacher(teacher);
    }

    @Override
    public void deleteTeacher(int id) {
        teacherRepository.deleteTeacher(id);
    }

    @Override
    public void logicalDeleteTeacher(int id) {
        teacherRepository.logicalDeleteTeacher(id);
    }

    @Override
    public void deleteTeachers(List<Integer> ids) {
        teacherRepository.deleteTeachers(ids);
    }

    @Override
    public void logicalDeleteTeachers(List<Integer> ids) {
        teacherRepository.logicalDeleteTeachers(ids);
    }

    @Override
    public List<TeacherModel> searchTeachers(String searchTerm) {
        return teacherRepository.searchTeachers(searchTerm);
    }

    @Override
    public List<TeacherModel> filterTeachers(String department, String email, String phone) {
        return teacherRepository.filterTeachers(department, email, phone);
    }

    @Override
    public List<TeacherModel> findTeachersWithPagination(int page, int size) {
        return teacherRepository.findTeachersWithPagination(page, size);
    }

    @Override
    public long getTotalActiveTeachersCount() {
        return teacherRepository.getTotalActiveTeachersCount();
    }
}
