package com.jsp.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "prototype")
public class Student {

//    field base DI
//    @Value(value="106")

    private int rollno;
    private String name;

    public Student(@Value(value="${rollno}") int rollno, @Value(value = "${name}") String name) {
        this.rollno = rollno;
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

//    setter based DI
//    @Value(value="106")
    public void setRollno(int rollno) {
        this.rollno = rollno;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
