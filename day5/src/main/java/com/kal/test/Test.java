package com.kal.test;

import com.kal.mapper.TeacherMapper;
import com.kal.model.Teacher;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) throws IOException {
        SqlSession session = new SqlSessionFactoryBuilder().build(Resources.getResourceAsStream("SqlMapConfig.xml")).openSession();
        TeacherMapper mapper = session.getMapper(TeacherMapper.class);
        List<Teacher> teachers = new ArrayList<Teacher>();
        teachers.add(new Teacher(1, "张三", "江苏省南京市", 35, "区域总监", 20000));
        teachers.add(new Teacher(2, "李四", "江苏省苏州市", 32, "销售经理", 15000));
        teachers.add(new Teacher(3, "王五", "四川省成都市", 26, "销售员", 8000));
        teachers.add(new Teacher(4, "赵六", "吉林省长春市", 27, "财务", 10000));
        teachers.add(new Teacher(5, "刘七", "吉林省吉林市", 24, "销售员", 6000));
        teachers.add(new Teacher(6, "吴八", "陕西省西安市", 31, "销售员", 7000));
        mapper.insert(teachers);
        session.commit();
        List<Teacher> city = mapper.selectBy(new Teacher().setAddr("江苏%"));
        city.forEach(System.out::println);
        double avg = mapper.selectAvg(new Teacher().setAddr("吉林%"));
        System.out.println(avg);
        mapper.update(new Teacher().setJob("销售员"));
        session.commit();
        mapper.delete(new int[]{1, 2, 4});
        session.commit();
        session.close();

    }
}
