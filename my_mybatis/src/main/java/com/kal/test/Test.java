package com.kal.test;
import com.kal.mapper.StudentMapper;
import com.kal.model.Student;
import com.kal.util.SqlSession;
import com.kal.util.SqlSessionFactory;
import com.kal.util.SqlSessionFactoryBuilder;
import com.kal.util.Resources;
import java.io.InputStream;
import java.util.List;
public class Test {
    public static void main(String[] args) {
        InputStream inputStream=
                Resources.getResourceAsStream("SqlMapConfig.xml");
        SqlSessionFactoryBuilder builder=new SqlSessionFactoryBuilder();
        SqlSessionFactory factory=builder.build(inputStream);
        SqlSession session=factory.openSession();
        StudentMapper mapper=session.getMapper(StudentMapper.class);
        List<Student> list=mapper.selectList();

        list.forEach(System.out::println);
        session.close();
    }
}