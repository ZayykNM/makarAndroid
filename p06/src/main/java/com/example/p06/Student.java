package com.example.p06;
import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
public class Student extends Human {
    private String group;
    Student() {
    }
    public Student(String name, String group) {
        super(name);
        this.group = group;
    }
    public Student(String name, String lastName, String group) {
        super(name, lastName);
        this.group = group;
    }
    public Student(String name, String lastName, Integer age, String group) {
        super(name, lastName, age);
        this.group = group;
    }
    public String getGroup() {
        return group;
    }
    public void setGroup(String group) {
        this.group = group;
    }

    @NonNull
    @SuppressLint("DefaultLocale")
    @Override
    public String toString() {
        return String.format("Student = {firstName: %s, lastName: %s, age: %d, group: %s}",
                this.firstName, this.lastName, this.age, this.group);
    }
}