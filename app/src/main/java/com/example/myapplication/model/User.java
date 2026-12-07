package com.example.myapplication.model;

import java.util.ArrayList;

public class User {

    String id, name, phone_number, city, cv , imageUri ,email;
    ArrayList<String> savedjobs = new ArrayList<String>();

    public User() {
    }
    public User(User user) {
        this.name =user.getName();
        this.phone_number =user.getPhone_number();
        this.city = user.getCity();
        this.cv = user.getCv();
        this.imageUri = user.getImageUrl();
        this.email = user.getEmail();
        this.id = user.getId();
this.savedjobs = user.getSavedjobs();
    }

    public User(String id, String name, String phonenumber, String email, String city, String cv, String imageUri) {
       this.id = id;
        this.name = name;
        this.phone_number = phonenumber;
        this.city = city;
        this.cv = cv;
        this.imageUri = imageUri;
        this.email = email;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUri;
    }

    public void setImageUrl(String imageUri) {
        this.imageUri = imageUri;
    }

    public ArrayList<String> getSavedjobs() {
        return savedjobs;
    }

    public void savejob(String jobId) {
        this.savedjobs.add(jobId);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCv() {
        return cv;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }


    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", phone_number='" + phone_number + '\'' +
                ", city='" + city + '\'' +
                ", cv='" + cv + '\'' +
                ", imageUri='" + imageUri + '\'' +
                ", email='" + email + '\'' +
                ", savedjobs=" + savedjobs +
                '}';
    }
}
