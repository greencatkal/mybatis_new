package com.kal.test;

import com.kal.dao.StudentDao;
import com.kal.dao.TeacherDao;
import com.kal.dao.impl.StudentDaoImpl;
import com.kal.dao.impl.TeacherDaoImpl;
import com.kal.model.Student;
import com.kal.model.Teacher;

import java.util.List;

public class TestDao {
    public static void main(String[] args) {
        TeacherDao dao = new TeacherDaoImpl();
        dao.insertAll();
        List<Teacher> jiangSu = dao.selectJiangSu2();
        jiangSu.forEach(System.out::println);
        System.out.println("吉林平均工资"+dao.avgJiLinSal2());
        dao.rise_30_2();
        dao.delete_35_2();

    }
    /*public static void main(String[] args) {
        StudentDao dao = new StudentDaoImpl();
        list(dao);
        save(dao);
        update(dao);
        delete(dao);
    }
    public static void list(StudentDao dao){
        List<Student> list=dao.selectList();
        list.forEach(System.out::println);
    }
    public static void save(StudentDao dao){
        Student student=new Student(1,"杜甫",20,"男");
        System.out.println(dao.save(student)>0?"保存成功":"保存失败");
    }
    public static void update(StudentDao dao){
        Student student=dao.selectId(5);
        student.setName("陆游").setAge(25);
        System.out.println((dao.update(student) > 0 ? "更新成功" : "更新失败"));
    }
    public static void delete(StudentDao dao){
        System.out.println((dao.delete(5) > 0 ? "删除成功" : "删除失败"));
    }
*/}
