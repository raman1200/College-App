package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

public class FacultyData {
    String image, name, post, email, degree, specialization, department;

    public FacultyData(String image, String name, String post, String email, String degree, String specialization, String department) {
        this.image = image;
        this.name = name;
        this.post = post;
        this.email = email;
        this.degree = degree;
        this.specialization = specialization;
        this.department = department;
    }

    public FacultyData() {
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
