package com.mpt.journal.repository;

import com.mpt.journal.model.StudentModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository

//Репозиторий отвечает за хранение и управление данными студентов в памяти. Он предоставляет методы для выполнения операций(обычные CRUD действия с данными)
public class InMemoryStudentRepository {
    private List<StudentModel> students = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1); // Генерация уникального ID

    public StudentModel addStudent(StudentModel student) {
        student.setId(idCounter.getAndIncrement()); // Установка уникального ID
        students.add(student);
        return student;
    }

    public StudentModel updateStudent(StudentModel student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return student;
            }
        }
        return null; // Студент не найден
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    public List<StudentModel> findAllStudents() {
        return new ArrayList<>(students);
    }

    public StudentModel findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void logicalDeleteStudent(int id) {
        students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .ifPresent(student -> student.setDeleted(true));
    }

    public void deleteStudents(List<Integer> ids) {
        students.removeIf(student -> ids.contains(student.getId()));
    }

    public void logicalDeleteStudents(List<Integer> ids) {
        students.stream()
                .filter(student -> ids.contains(student.getId()))
                .forEach(student -> student.setDeleted(true));
    }

    public List<StudentModel> findAllActiveStudents() {
        return students.stream()
                .filter(student -> !student.isDeleted())
                .collect(Collectors.toList());
    }

    public List<StudentModel> searchStudents(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return findAllActiveStudents();
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase();
        return students.stream()
                .filter(student -> !student.isDeleted())
                .filter(student -> 
                    student.getName().toLowerCase().contains(lowerSearchTerm) ||
                    student.getLastName().toLowerCase().contains(lowerSearchTerm) ||
                    student.getFirstName().toLowerCase().contains(lowerSearchTerm) ||
                    student.getMiddleName().toLowerCase().contains(lowerSearchTerm)
                )
                .collect(Collectors.toList());
    }

    public List<StudentModel> filterStudents(String name, String lastName, String firstName) {
        return students.stream()
                .filter(student -> !student.isDeleted())
                .filter(student -> name == null || name.isEmpty() || 
                        student.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(student -> lastName == null || lastName.isEmpty() || 
                        student.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .filter(student -> firstName == null || firstName.isEmpty() || 
                        student.getFirstName().toLowerCase().contains(firstName.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<StudentModel> findStudentsWithPagination(int page, int size) {
        int start = page * size;
        int end = Math.min(start + size, students.size());
        
        if (start >= students.size()) {
            return new ArrayList<>();
        }
        
        return students.stream()
                .filter(student -> !student.isDeleted())
                .skip(start)
                .limit(size)
                .collect(Collectors.toList());
    }

    public long getTotalActiveStudentsCount() {
        return students.stream()
                .filter(student -> !student.isDeleted())
                .count();
    }
}
