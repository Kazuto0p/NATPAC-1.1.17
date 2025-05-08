//Constructor class for inserting road inventory details in Excel
package com.natpac.myapp;

public class Bean_RID {


    String pid, latlng, tname, pavt, shlt,shltr, fpt,fptr, sdt,sdtr,lu,lur, speed, ats, txs, bsr, nbs, sc, enc, slp, slt, sb, rm, rmks, ts;
    
    Bean_RID(String pid, String latlng, String tname, String pavt, String shlt, String shltr, String fpt, String fptr, String sdt, String sdtr, String lu, String lur, String speed, String ats, String txs, String bsr, String nbs, String sc, String enc, String slp, String slt, String sb, String rm, String rmks, String ts) {
        this.pid = pid;
        this.latlng = latlng;
        this.tname = tname;
        this.pavt = pavt;
        this.shlt = shlt;
        this.shltr = shltr;
        this.fpt = fpt;
        this.fptr = fptr;
        this.sdt = sdt;
        this.sdtr = sdtr;
        this.lu = lu;
        this.lur = lur;
        this.speed = speed;
        this.ats = ats;
        this.txs = txs;
        this.bsr = bsr;
        this.nbs = nbs;
        this.sc = sc;
        this.enc = enc;
        this.slp = slp;
        this.slt = slt;
        this.sb = sb;
        this.rm = rm;
        this.rmks = rmks;
        this.ts= ts;

    }

    public String getpid() {
        return pid;
    }

    public String getlatlng() {
        return latlng;
    }

    public String gettname() {
        return tname;
    }

    public String getpavt() {
        return pavt;
    }

    public String getshlt() {
        return shlt;
    }

    public String getshltr() {
        return shltr;
    }

    public String getfpt() {
        return fpt;
    }

    public String getfptr() {
        return fptr;
    }

    public String getsdt() {
        return sdt;
    }

    public String getsdtr() {
        return sdtr;
    }

    public String getlu() {
        return lu;
    }

    public String getlur() {
        return lur;
    }

    public String getspeed() {
        return speed;
    }

    public String getats() {
        return ats;
    }

    public String gettxs() {
        return txs;
    }

    public String getbsr() {
        return bsr;
    }

    public String getnbs() {
        return nbs;
    }

    public String getsc() {
        return sc;
    }

    public String getenc() {
        return enc;
    }

    public String getslp() {
        return slp;
    }

    public String getslt() {
        return slt;
    }

    public String getsb() {
        return sb;
    }

    public String getrm() {
        return rm;
    }

    public String getrmks() {
        return rmks;
    }

    public String getts() {
        return ts;
    }

}
