package com.mpt.journal.entity;

import com.mpt.journal.model.TeacherModel;

public class TeacherEntity extends TeacherModel {

    public TeacherEntity(int id, String firstName, String lastName, String middleName, 
                        String department, String email, String phone) {
        super(id, firstName, lastName, middleName, department, email, phone);
    }
}
