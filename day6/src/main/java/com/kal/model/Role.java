package com.kal.model;

import lombok.Data;

import java.util.List;

@Data
public class Role {
    private Integer rid;
    private String rname;
    List<Permission> permissions;
}
