package org.example.springwebmvc;

public class Student {
    private int id;
    private String name;
    private Integer age;

    public Student(Integer id, String name, Integer age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Student() {
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }


    public String toString() {
        return "Student{id = " + id + ", name = " + name + ", age = " + age + "}";
    }
}
