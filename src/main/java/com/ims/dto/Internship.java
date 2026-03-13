package com.ims.dto;

import java.sql.Date;

public class Internship {

    private int iid;
    private int cid;
    private String title;
    private String description;
    private double stipend;
    private String duration;
    private Date lastDate;

    public Internship() {}

    public int getIid() { return iid; }
    public void setIid(int iid) { this.iid = iid; }

    public int getCid() { return cid; }
    public void setCid(int cid) { this.cid = cid; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getStipend() { return stipend; }
    public void setStipend(double stipend) { this.stipend = stipend; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public Date getLastDate() { return lastDate; }
    public void setLastDate(Date lastDate) { this.lastDate = lastDate; }
}
