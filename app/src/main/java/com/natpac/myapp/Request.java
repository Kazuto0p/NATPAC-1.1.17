package com.natpac.myapp;



public class Request {
    public String fileName;
    public String status;
    public String userId;
    public String username;

    public Request() {
        // Default constructor required for calls to DataSnapshot.getValue(Request.class)
    }

    public Request(String fileName, String status, String userId, String username) {
        this.fileName = fileName;
        this.status = status;
        this.userId = userId;
        this.username = username;
    }

    // Getter and setter methods can be added if needed

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
