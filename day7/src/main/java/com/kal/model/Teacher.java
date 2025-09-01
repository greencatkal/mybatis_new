package com.kal.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Teacher {

    private Integer id;

    private String name;

    private String addr;

    private Integer age;

    private String job;

    private Integer sal;

}