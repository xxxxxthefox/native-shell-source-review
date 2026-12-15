package com.native.client.http;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class HttpResponse {
    int mResponseCode;
    public RequestType requestType;
    private String mResponseString = null;
    String mUrl = null;
    private byte[] mResponseRaw = null;
    long mResponseTime = 0;

    enum RequestType {
        GET,
        POST
    }

    void setResponseBody(ByteArrayOutputStream boas) {
        this.mResponseRaw = boas.toByteArray();
        try {
            this.mResponseString = new String(this.mResponseRaw, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            this.mResponseString = "";
        }
    }

    public String responseBodyAsString() {
        return this.mResponseString == null ? "" : this.mResponseString;
    }

    public byte[] responseBodyAsBytes() {
        return this.mResponseRaw;
    }

    public int responseCode() {
        return this.mResponseCode;
    }

    public String url() {
        return this.mUrl;
    }

    public String toString() {
        String str = "HTTP Response for URL: " + this.mUrl + "\nRequest Type: " + this.requestType + "\nResponse Body: " + this.mResponseString + "\nResponse Code: " + this.mResponseCode;
        return str;
    }

    public long responseTime() {
        return this.mResponseTime;
    }
}
