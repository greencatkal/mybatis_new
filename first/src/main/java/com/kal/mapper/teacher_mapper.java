package com.kal.mapper;

import com.kal.model.Teacher;

import java.util.List;

public interface teacher_mapper {
    void insertAll();
    List<Teacher> selectJiangSu2();
    double avgJiLinSal2();
    void rise_30_2();
    void delete_35_2();
}
