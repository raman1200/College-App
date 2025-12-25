package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

import java.util.ArrayList;

public class GalleryData {
    String event;
    ArrayList<String> imageList;

    public GalleryData(String event, ArrayList<String> imageList) {
        this.event = event;
        this.imageList = imageList;
    }

    public GalleryData() {
    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public ArrayList<String> getImageList() {
        return imageList;
    }

    public void setImageList(ArrayList<String> imageList) {
        this.imageList = imageList;
    }
}
