package com.example.myapplication.model;

import java.util.ArrayList;

public class Job {

    String publisherid;
    String companyname;
    String jobname;
    String location;
    String hours;
    String description;
    String id;

    public ArrayList<String> getAppliers() {
        return appliers;
    }

    public void addApplier(String applierId) {
        this.appliers.add(applierId);
    }

    ArrayList<String> appliers = new ArrayList<String>();


    public Job() {
    }

    @Override
    public String toString() {
        return "Job{" +
                "publisherid='" + publisherid + '\'' +
                ", companyname='" + companyname + '\'' +
                ", jobname='" + jobname + '\'' +
                ", location='" + location + '\'' +
                ", hours='" + hours + '\'' +
                ", description='" + description + '\'' +
                ", id='" + id + '\'' +
                ", appliers=" + appliers +
                '}';
    }

    public Job(String publisherid, String companyname, String jobname, String location, String hours, String description, String id) {
        this.publisherid = publisherid;
        this.companyname = companyname;
        this.jobname = jobname;
        this.location = location;
        this.hours = hours;
        this.description = description;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPublisherid() {
        return publisherid;
    }

    public void setPublisherid(String publisherid) {
        this.publisherid = publisherid;
    }

    public String getCompanyname() {
        return companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getHours() {
        return hours;
    }

    public void setHours(String hours) {
        this.hours = hours;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
