package com.kal.test;
import com.kal.model.Teacher;
import com.kal.util.SessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;
public class TestQuery {
    public static void main(String[] args) {
        SqlSession session=SessionUtil.getSession(true);

        List<Teacher> list = session.selectList("selectAllT");
        list.forEach(System.out::println);

        List<Teacher> jiangsu = session.selectList("selectJiangSu");
        System.out.println("江苏省员工有：");
        jiangsu.forEach(System.out::println);

        Double avgJiLin = session.selectOne("avgJiLinSal");
        String avgJiLinStr = String.format("%.2f", avgJiLin);
        System.out.println("吉林员工平均工资："+avgJiLinStr);

        session.update("rise_30");
        session.delete("delete_35");

        list = session.selectList("selectAllT");
        list.forEach(System.out::println);

    }
}