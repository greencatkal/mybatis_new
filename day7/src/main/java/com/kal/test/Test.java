package com.kal.test;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.kal.mapper.TeacherMapper;
import com.kal.model.Teacher;
import com.kal.model.TeacherExample;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;

public class Test {
    public static void main(String[] args) throws IOException {
        SqlSession session = new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsStream("SqlMapConfig.xml")
        ).openSession();
        TeacherMapper mapper = session.getMapper(TeacherMapper.class);
        mapper.insert(new Teacher(null,"张丽","江苏省南京市",32,"销售员",7000));
        mapper.insert(new Teacher(null,"张伟","江苏省苏州市",26,"职员",5000));
        mapper.insert(new Teacher(null,"王晓","上海市",30,"区域总监",20000));
        mapper.insert(new Teacher(null,"赵敏","上海市",25,"财务",10000));
        session.commit();
        PageHelper.startPage(0,3);
        TeacherExample example = new TeacherExample();
        example.createCriteria().andAddrLike("江苏省%");
        List<Teacher> teachers = mapper.selectByExample(example);
        PageInfo<Teacher> page=new PageInfo<>(teachers);
        List<Teacher> list=page.getList();
        list.forEach(System.out::println);
        Teacher teacher=new Teacher().setSal(1000);
        TeacherExample example1=new TeacherExample();
        example1.createCriteria().andAgeGreaterThan(27).andJobEqualTo("销售员");
        mapper.updateByExampleSelective(teacher,example1);
        session.commit();
        TeacherExample example2=new TeacherExample();
        example2.createCriteria().andAddrLike("陕西省%");
        mapper.deleteByExample(example2);
        session.commit();
        session.close();
    }
}
