package com.example.megaproject;

public class ConsaltImage {
    String url,date;
    String docname;

    String email;

    public ConsaltImage() {
    }

    public ConsaltImage(String url,String docname, String email,String date) {
        this.url = url;
        this.docname = docname;
        this.email = email;
        this.date = date;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDocname() {
        return docname;
    }

    public void setDocname(String docname) {
        this.docname = docname;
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

}
