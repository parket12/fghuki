package com.mpt.journal.entity;

import com.mpt.journal.model.CourseModel;

public class CourseEntity extends CourseModel {

    public CourseEntity(int id, String name, String description, int credits, 
                       String semester, int year) {
        super(id, name, description, credits, semester, year);
    }
}
