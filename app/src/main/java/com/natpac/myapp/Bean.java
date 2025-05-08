//Constructor class for inserting point details in Excel
package com.natpac.myapp;

public class Bean {

    String pid, latlng, type, desc,ts,img;

    Bean(String pid, String latlng, String type, String desc, String ts, String img) {
        this.pid = pid;
        this.latlng = latlng;
        this.type = type;
        this.desc = desc;
        this.ts = ts;
        this.img = img;
    }

    public String getpid() {
        return pid;
    }

    public String getlatlng() {
        return latlng;
    }

    public String gettype() {
        return type;
    }

    public String getdesc() {
        return desc;
    }

    public String getts() {
        return ts;
    }

    public String getimg() {
        return img;
    }
}
