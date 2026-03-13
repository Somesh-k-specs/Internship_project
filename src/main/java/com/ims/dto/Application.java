package com.ims.dto;

import java.sql.Date;

public class Application {

    private int aid;
    private int iid;
    private int sid;
    private String status;
    private Date applyDate;

    // 🔹 new fields
    private String title;
    private String companyName;
    private int stipend;

    public Application() {}

    public int getAid() { return aid; }
    public void setAid(int aid) { this.aid = aid; }

    public int getIid() { return iid; }
    public void setIid(int iid) { this.iid = iid; }

    public int getSid() { return sid; }
    public void setSid(int sid) { this.sid = sid; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getApplyDate() { return applyDate; }
    public void setApplyDate(Date applyDate) { this.applyDate = applyDate; }

    // 🔹 getters & setters for new fields

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public int getStipend() { return stipend; }
    public void setStipend(int stipend) { this.stipend = stipend; }
}