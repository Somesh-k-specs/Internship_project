package com.ims.dao;

import com.ims.dto.Student;

public interface StudentDAO {

    boolean save(Student student);

    Student getById(int sid);
    public int getStudentIdByUserId(int userId);
    boolean profileExists(int userId);
}
