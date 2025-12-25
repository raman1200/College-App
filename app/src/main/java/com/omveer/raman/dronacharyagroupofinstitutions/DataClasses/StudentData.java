package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

public class StudentData {

    String uid, collegeRollNo, universityRollNo, name, fatherName, email, password;

    public StudentData(String uid, String collegeRollNo, String universityRollNo, String name, String fatherName, String email, String password) {
        this.uid = uid;
        this.collegeRollNo = collegeRollNo;
        this.universityRollNo = universityRollNo;
        this.name = name;
        this.fatherName = fatherName;
        this.email = email;
        this.password = password;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getCollegeRollNo() {
        return collegeRollNo;
    }

    public void setCollegeRollNo(String collegeRollNo) {
        this.collegeRollNo = collegeRollNo;
    }

    public String getUniversityRollNo() {
        return universityRollNo;
    }

    public void setUniversityRollNo(String universityRollNo) {
        this.universityRollNo = universityRollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public StudentData() {
    }

}
