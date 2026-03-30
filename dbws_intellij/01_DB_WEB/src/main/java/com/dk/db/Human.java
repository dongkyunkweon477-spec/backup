package com.dk.db;

import jdk.jfr.DataAmount;





public class Human {

    // 결과에서 뭘 쓸지 생각 or db
private String name;
private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }
}













