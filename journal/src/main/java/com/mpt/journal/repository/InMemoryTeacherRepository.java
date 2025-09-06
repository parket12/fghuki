package com.mpt.journal.repository;

import com.mpt.journal.model.TeacherModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository
public class InMemoryTeacherRepository {
    private List<TeacherModel> teachers = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public TeacherModel addTeacher(TeacherModel teacher) {
        teacher.setId(idCounter.getAndIncrement());
        teachers.add(teacher);
        return teacher;
    }

    public TeacherModel updateTeacher(TeacherModel teacher) {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getId() == teacher.getId()) {
                teachers.set(i, teacher);
                return teacher;
            }
        }
        return null;
    }

    public void deleteTeacher(int id) {
        teachers.removeIf(teacher -> teacher.getId() == id);
    }

    public void logicalDeleteTeacher(int id) {
        teachers.stream()
                .filter(teacher -> teacher.getId() == id)
                .findFirst()
                .ifPresent(teacher -> teacher.setDeleted(true));
    }

    public void deleteTeachers(List<Integer> ids) {
        teachers.removeIf(teacher -> ids.contains(teacher.getId()));
    }

    public void logicalDeleteTeachers(List<Integer> ids) {
        teachers.stream()
                .filter(teacher -> ids.contains(teacher.getId()))
                .forEach(teacher -> teacher.setDeleted(true));
    }

    public List<TeacherModel> findAllTeachers() {
        return new ArrayList<>(teachers);
    }

    public List<TeacherModel> findAllActiveTeachers() {
        return teachers.stream()
                .filter(teacher -> !teacher.isDeleted())
                .collect(Collectors.toList());
    }

    public TeacherModel findTeacherById(int id) {
        return teachers.stream()
                .filter(teacher -> teacher.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<TeacherModel> searchTeachers(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return findAllActiveTeachers();
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase();
        return teachers.stream()
                .filter(teacher -> !teacher.isDeleted())
                .filter(teacher -> 
                    teacher.getFirstName().toLowerCase().contains(lowerSearchTerm) ||
                    teacher.getLastName().toLowerCase().contains(lowerSearchTerm) ||
                    teacher.getMiddleName().toLowerCase().contains(lowerSearchTerm) ||
                    teacher.getDepartment().toLowerCase().contains(lowerSearchTerm) ||
                    teacher.getEmail().toLowerCase().contains(lowerSearchTerm) ||
                    teacher.getPhone().toLowerCase().contains(lowerSearchTerm)
                )
                .collect(Collectors.toList());
    }

    public List<TeacherModel> filterTeachers(String department, String email, String phone) {
        return teachers.stream()
                .filter(teacher -> !teacher.isDeleted())
                .filter(teacher -> department == null || department.isEmpty() || 
                        teacher.getDepartment().toLowerCase().contains(department.toLowerCase()))
                .filter(teacher -> email == null || email.isEmpty() || 
                        teacher.getEmail().toLowerCase().contains(email.toLowerCase()))
                .filter(teacher -> phone == null || phone.isEmpty() || 
                        teacher.getPhone().toLowerCase().contains(phone.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<TeacherModel> findTeachersWithPagination(int page, int size) {
        int start = page * size;
        
        if (start >= teachers.size()) {
            return new ArrayList<>();
        }
        
        return teachers.stream()
                .filter(teacher -> !teacher.isDeleted())
                .skip(start)
                .limit(size)
                .collect(Collectors.toList());
    }

    public long getTotalActiveTeachersCount() {
        return teachers.stream()
                .filter(teacher -> !teacher.isDeleted())
                .count();
    }
}
