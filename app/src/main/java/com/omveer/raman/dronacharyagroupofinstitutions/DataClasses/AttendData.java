package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

public class AttendData {
    String date;
    String sub;
    String isPresent;


    public AttendData(String date, String sub, String isPresent) {
        this.date = date;
        this.sub = sub;
        this.isPresent = isPresent;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSub() {
        return sub;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }

    public String getIsPresent() {
        return isPresent;
    }

    public void setIsPresent(String isPresent) {
        this.isPresent = isPresent;
    }

    public AttendData() {
    }
}
