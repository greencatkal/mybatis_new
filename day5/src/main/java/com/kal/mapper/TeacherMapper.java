package com.kal.mapper;

import com.kal.model.Teacher;

import java.util.List;

public interface TeacherMapper {
    void insert(List<Teacher> teachers);
    List<Teacher> selectBy(Teacher teacher);
    double selectAvg(Teacher teacher);
    void update(Teacher teacher);
    void delete(int[] id);
}
