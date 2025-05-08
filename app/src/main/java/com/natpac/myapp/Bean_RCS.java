//Constructor class for inserting road cross section details in Excel
package com.natpac.myapp;

public class Bean_RCS {


    String pid, latlng, rcat, laneName, laned, lanet, sdlhs, sdrhs, fplhs, fprhs, fsw, cwwlhs, mdw, cwwrhs , ssw , rww, ts;

    Bean_RCS(String pid, String latlng, String rcat,String laneName,String laned,String lanet,String sdlhs,String sdrhs,String fplhs,String fprhs,String fsw,String cwwlhs,String mdw,String cwwrhs ,String ssw ,String rww, String ts) {
        this.pid = pid;
        this.latlng = latlng;
        this.rcat = rcat;
        this.laneName = laneName;
        this.laned = laned;
        this.lanet = lanet;
        this.sdlhs = sdlhs;
        this.sdrhs = sdrhs;
        this.fplhs = fplhs;
        this.fprhs = fprhs;
        this.fsw = fsw;
        this.cwwlhs = cwwlhs;
        this.mdw = mdw;
        this.cwwrhs = cwwrhs;
        this.ssw = ssw;
        this.rww = rww;
        this.ts= ts;

    }

    public String getpid() {
        return pid;
    }

    public String getlatlng() {
        return latlng;
    }

    public String getrcat() {
        return rcat;
    }

    public String getlaneName() {
        return laneName;
    }

    public String getlaned() {
        return laned;
    }

    public String getlanet() {
        return lanet;
    }

    public String getsdlhs() {
        return sdlhs;
    }

    public String getsdrhs() {
        return sdrhs;
    }

    public String getfplhs() {
        return fplhs;
    }

    public String getfprhs() {
        return fprhs;
    }

    public String getfsw() {
        return fsw;
    }

    public String getcwwlhs() {
        return cwwlhs;
    }

    public String getmdw() {
        return mdw;
    }

    public String getcwwrhs() {
        return cwwrhs;
    }

    public String getssw() {
        return ssw;
    }

    public String getrww() {
        return rww;
    }

    public String getts() {
        return ts;
    }

}
