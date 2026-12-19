
package com.rc.jobassistant.model;

import java.sql.Timestamp;

public class Application {

    private int id;
    private int userId;
    private int jobId;
    private Timestamp applicationDate;
    private String status;

    public Application() {
    }

    public Application(int userId, int jobId, String status) {
        this.userId = userId;
        this.jobId = jobId;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public Timestamp getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Timestamp applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}