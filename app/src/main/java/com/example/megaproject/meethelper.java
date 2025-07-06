package com.example.megaproject;

public class meethelper {
    String link,docname,patname;

    public meethelper(String link, String docname, String patname) {
        this.link = link;
        this.docname = docname;
        this.patname = patname;
    }

    public String getDocname() {
        return docname;
    }

    public void setDocname(String docname) {
        this.docname = docname;
    }

    public String getPatname() {
        return patname;
    }

    public void setPatname(String patname) {
        this.patname = patname;
    }

    public meethelper() { }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}
