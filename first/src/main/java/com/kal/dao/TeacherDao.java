package com.kal.dao;

import com.kal.model.Student;
import com.kal.model.Teacher;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;

public interface TeacherDao {
    default SqlSession getSession() {
        try {
            return new SqlSessionFactoryBuilder().build(
                    Resources.getResourceAsStream("SqlMapConfig.xml")
            ).openSession();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    void insertAll();
    List<Teacher> selectJiangSu2();
    double avgJiLinSal2();
    void rise_30_2();
    void delete_35_2();
}
