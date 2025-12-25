package com.omveer.raman.dronacharyagroupofinstitutions.DataClasses;

public class AnnouncementData {
    String title, description, uploadedBy, time, imageUrl, date, uniqueId;
    String lastDate;

    public AnnouncementData(String title, String description, String uploadedBy, String time, String imageUrl) {
        this.title = title;
        this.description = description;
        this.uploadedBy = uploadedBy;
        this.time = time;
        this.imageUrl = imageUrl;
    }

    public AnnouncementData() {
    }

    public String getLastDate() {
        return lastDate;
    }

    public void setLastDate(String lastDate) {
        this.lastDate = lastDate;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
