package com.example.ucs067.studentmanagement;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.ArrayList;
import java.util.List;




@Entity
@Table(name = "students")
@SuppressWarnings({"JpaDataSourceORMInspection", "unused"})
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;


    @OneToMany(mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @JsonManagedReference
    private List<Course> courses = new ArrayList<>();


    // Default constructor
    public Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses.clear();
        if (courses != null) {
            courses.forEach(course -> {
                course.setStudent(this);
                this.courses.add(course);
            });
        }
    }

    public void addCourse(Course course) {
        if (course == null) {
            return;
        }
        this.courses.add(course);
        course.setStudent(this);
    }

    public void removeCourse(Course course) {
        if (course == null) {
            return;
        }
        this.courses.remove(course);
        course.setStudent(null);
    }

}