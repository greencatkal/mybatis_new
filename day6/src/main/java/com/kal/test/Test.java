package com.kal.test;

import com.kal.mapper.UserMapper;
import com.kal.model.Permission;
import com.kal.model.Role;
import com.kal.model.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) throws IOException {
        SqlSession session = new SqlSessionFactoryBuilder().build(
                Resources.getResourceAsStream("SqlMapConfig.xml")).openSession();
        UserMapper userMapper = session.getMapper(UserMapper.class);
        Scanner scanner = new Scanner(System.in);
        User user = new User();
        System.out.println("请输入用户名和密码");
        String uname = scanner.nextLine();
        String upwd = scanner.nextLine();
        user.setUname(uname);
        user.setPwd(upwd);
        User userCheck=userMapper.findUserByNameAndPwd(user);
        if(userCheck==null){
            System.out.println("用户名或密码错误");
            System.exit(0);
        }
        List<Role> roles = userCheck.getRoles();
        for(Role role:roles){
            System.out.println(role.getRname());
            List<Permission> permissions = role.getPermissions();
            for(Permission permission:permissions){
                System.out.println("<a href='"+permission.getUrl()+"'>"+permission.getPname()+"</a>");
            }
        }
    }
}
