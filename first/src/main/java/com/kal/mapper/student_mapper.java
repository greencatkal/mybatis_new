package com.kal.mapper;

import com.kal.model.Student;

import java.util.List;

public interface student_mapper {
    void insert(Student student);
    void update(Student student);
    void delete(int id);
    List<Student> selectList();
    Student selectId(int id);
}
