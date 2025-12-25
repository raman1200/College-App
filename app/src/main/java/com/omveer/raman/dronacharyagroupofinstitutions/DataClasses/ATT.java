package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

public class ATT {
    String sub;
    String present;

    public ATT(String sub, String present) {
        this.sub = sub;
        this.present = present;
    }

    public String getSub() {
        return sub;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }

    public String getPresent() {
        return present;
    }

    public void setPresent(String present) {
        this.present = present;
    }
}
