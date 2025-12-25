package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

public class AttendanceData {
    String name;
    String rollNo;
    String present;

    public AttendanceData() {
    }

    public AttendanceData(String name, String rollNo, String present) {
        this.name = name;
        this.rollNo = rollNo;
        this.present = present;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getPresent() {
        return present;
    }

    public void setPresent(String present) {
        this.present = present;
    }
}
