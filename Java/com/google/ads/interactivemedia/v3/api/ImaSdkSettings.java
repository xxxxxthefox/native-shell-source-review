package com.google.ads.interactivemedia.v3.api;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class ImaSdkSettings {
    private transient String language = "en";
    private String ppid;

    public String getPpid() {
        return this.ppid;
    }

    public void setPpid(String ppid) {
        this.ppid = ppid;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String toString() {
        String strValueOf = String.valueOf(String.valueOf(this.ppid));
        String strValueOf2 = String.valueOf(String.valueOf(this.language));
        return new StringBuilder(strValueOf.length() + 33 + strValueOf2.length()).append("ImaSdkSettings [ppid=").append(strValueOf).append(", language=").append(strValueOf2).append("]").toString();
    }
}
