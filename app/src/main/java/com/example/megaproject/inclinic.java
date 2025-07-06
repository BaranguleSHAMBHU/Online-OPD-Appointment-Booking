package com.example.megaproject;

public class inclinic {
    String firstName;
    String email;
    String number;
    String cat;

    String date;

    String time;
    public inclinic(){
    }

    public inclinic(String firstName, String email, String number, String cat,String date,String time) {
        this.firstName = firstName;
        this.email = email;
        this.number = number;
        this.cat = cat;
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

    public String getNumber() {
        return number;
    }


    public void setNumber(String number) {
        this.number = number;
    }

    public String getCat() {
        return cat;
    }

    public void setCat(String cat) {
        this.cat = cat;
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
