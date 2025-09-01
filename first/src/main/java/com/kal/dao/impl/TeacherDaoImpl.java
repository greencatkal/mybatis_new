package com.kal.dao.impl;

import com.kal.dao.TeacherDao;
import com.kal.model.Student;
import com.kal.model.Teacher;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class TeacherDaoImpl implements TeacherDao {
    public void insertAll(){
        SqlSession session = getSession();
        int i = session.insert("insertAll");
        session.commit();
        session.close();
    };

    public List<Teacher> selectJiangSu2(){
        SqlSession session = getSession();
        List<Teacher> list = session.selectList("selectJiangSu2");
        session.close();
        return list;
    };
    public double avgJiLinSal2(){
        SqlSession session = getSession();
        double avg = session.selectOne("avgJiLinSal2");
        session.close();
        return avg;
    };
    public void rise_30_2(){
        SqlSession session = getSession();
        session.update("rise_30_2");
        session.commit();
        session.close();
    };
    public void delete_35_2(){
        SqlSession session = getSession();
        session.update("delete_35_2");
        session.commit();
        session.close();
    };
}
