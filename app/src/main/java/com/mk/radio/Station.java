package com.mk.radio;

import android.graphics.Color;
import android.view.View;

public class Station {

    final private String s1;
    final private String s2;
    final private String s3;
    final private int imgid;
    boolean active = false;
    View view;
    final String url;
    String imagefilename;

    public Station(int imgid, String s1, String s2, String s3, String url, String imagefilename) {
        this.s1 = s1;
        this.imgid = imgid;
        this.s2 = s2;
        this.s3 = s3;
        this.url = url;
        this.imagefilename = imagefilename;
    }

    public Station(int imgid, String s1, String s2, String s3, String url) {
        this.s1 = s1;
        this.imgid = imgid;
        this.s2 = s2;
        this.s3 = s3;
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public String getS1() {
        return s1;
    }

    public String getS2() {
        return s2;
    }

    public String getS3() {
        return s3;
    }

    public int getImgid() {
        return imgid;
    }

    public View getView() {
        return view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
        if(getView() != null) {
            getView().setBackgroundColor(active ? new Color().rgb(245, 222, 179): Color.BLACK);
            getView().invalidate();
        }
    }

}
