package com.example.megaproject;

public class DocInfo {
    String username, emailaddress, phonenumber, password, adreesss,FCMToken;
    public DocInfo() {
    }

    public DocInfo(String emailaddress, String username, String phonenumber, String password, String adreesss) {
        this.username = username;
        this.emailaddress = emailaddress;
        this.phonenumber = phonenumber;
        this.password = password;
        this.adreesss = adreesss;
    }
    public DocInfo(String emailaddress, String username, String phonenumber, String adreesss) {
        this.username = username;
        this.emailaddress = emailaddress;
        this.phonenumber = phonenumber;
        this.adreesss = adreesss;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmailaddress() {
        return emailaddress;
    }

    public void setEmailaddress(String emailaddress) {
        this.emailaddress = emailaddress;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAdreesss() {
        return adreesss;
    }

    public void setAdreesss(String adreesss) {
        this.adreesss = adreesss;
    }

    public String getFCMToken() {
        return FCMToken;
    }

    public void setFCMToken(String FCMToken) {
        this.FCMToken = FCMToken;
    }
}
