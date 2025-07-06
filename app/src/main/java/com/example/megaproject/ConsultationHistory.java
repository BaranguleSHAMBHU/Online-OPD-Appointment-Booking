package com.example.megaproject;

public class ConsultationHistory {
    String firstName;
    String email;
    String date;

    String time;

    public ConsultationHistory(){
    }

    public ConsultationHistory(String firstName, String email, String date, String time) {
        this.firstName = firstName;
        this.email = email;
        this.date = date;
        this.time = time;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
