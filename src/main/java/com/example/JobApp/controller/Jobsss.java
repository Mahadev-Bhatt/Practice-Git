package com.example.JobApp.controller;


import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class Jobsss{
    @Id
    private  int jobid;
    private String jobname;
    private String jobdescription;

    public Jobsss(int jobid, String jobname, String jobdescription) {
        this.jobid = jobid;
        this.jobname = jobname;
        this.jobdescription = jobdescription;
    }

    public String getJobdescription() {
        return jobdescription;
    }

    public void setJobdescription(String jobdescription) {
        this.jobdescription = jobdescription;
    }

    public int getJobid() {
        return this. jobid;
    }

    public void setJobid(int jobid) {
        this.jobid = jobid;
    }
    public void getjobid(int jobid){
        this.jobid=jobid;
    }
    public int getMarks()
    {
        return this.getMarks();
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }
}
