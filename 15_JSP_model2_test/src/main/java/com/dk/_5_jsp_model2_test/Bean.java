package com.dk._5_jsp_model2_test;

public class Bean {
    private String name;
    private String age;
    private String gender;
    private String interest2;


    public Bean(String name, String age, String gender, String interest2) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.interest2 = interest2;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getInterest2() {
        return interest2;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setInterest2(String interest2) {
        this.interest2 = interest2;
    }

    @Override
    public String toString() {
        return "Bean{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", gender='" + gender + '\'' +
                ", interest2='" + interest2 + '\'' +
                '}';
    }
}
