package com.ims.dto;

public class Student {
    private int sid;
    private String college;
    private String branch;
    private double cgpa;
    private String skills;
    private String resume;
    private int userId;

    // getters setters
    public int getSid(){return sid;}
    public void setSid(int sid){this.sid=sid;}

    public String getCollege(){return college;}
    public void setCollege(String college){this.college=college;}

    public String getBranch(){return branch;}
    public void setBranch(String branch){this.branch=branch;}

    public double getCgpa(){return cgpa;}
    public void setCgpa(double cgpa){this.cgpa=cgpa;}

    public String getSkills(){return skills;}
    public void setSkills(String skills){this.skills=skills;}

    public String getResume(){return resume;}
    public void setResume(String resume){this.resume=resume;}
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}