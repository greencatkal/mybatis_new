package com.kal.dao.impl;

import com.kal.dao.StudentDao;
import com.kal.model.Student;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class StudentDaoImpl implements StudentDao {
    public int save(Student student){
        SqlSession session = getSession();
        int i = session.insert("insertObject", student);
        session.commit();
        session.close();
        return i;
    };
    public int delete(int id){
        SqlSession session = getSession();
        int i = session.delete("delete", id);
        session.commit();
        session.close();
        return i;
    };

    public int update(Student student) {
        SqlSession session = getSession();
        int i = session.update("update", student);
        session.commit();
        session.close();
        return i;
    }

    public List<Student> selectList() {
        SqlSession session = getSession();
        List<Student> list = session.selectList("selectList");
        session.close();
        return list;
    }

    public Student selectId(int id) {
        SqlSession session = getSession();
        Student student = session.selectOne("selectId", id);
        session.close();
        return student;
    }
}
