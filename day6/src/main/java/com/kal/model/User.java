package com.kal.model;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class User {
    private Integer uid;
    private String uname;
    private String pwd;
    private Date lastTime;
    private List<Role> roles;
}
