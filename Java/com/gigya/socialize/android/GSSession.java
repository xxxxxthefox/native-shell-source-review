package com.gigya.socialize.android;

import com.facebook.AccessToken;
import com.gigya.socialize.GSObject;

/* JADX INFO: loaded from: classes.dex */
public class GSSession {
    private long expirationTime;
    private String secret;
    private String token;

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getSecret() {
        return this.secret;
    }

    public void setToken(String value) {
        this.token = value;
    }

    public String getToken() {
        return this.token;
    }

    public void setExpirationTime(long expirationTime) {
        this.expirationTime = expirationTime;
    }

    public long getExpirationTime() {
        return this.expirationTime;
    }

    public GSSession() {
    }

    public GSSession(String token, String secret) {
        this(token, secret, Long.MAX_VALUE);
    }

    public GSSession(String token, String secret, long expirationSeconds) {
        setToken(token);
        setSecret(secret);
        if (expirationSeconds == -1 || expirationSeconds == Long.MAX_VALUE) {
            setExpirationTime(Long.MAX_VALUE);
        } else {
            setExpirationTime(System.currentTimeMillis() + Math.max(1000 * expirationSeconds, expirationSeconds));
        }
    }

    protected GSSession(GSObject params) {
        this(params.getString("access_token", null), params.getString("x_access_token_secret", null), params.getLong(AccessToken.EXPIRES_IN_KEY, -1L));
    }

    public boolean isValid() {
        return getToken() != null && System.currentTimeMillis() < getExpirationTime();
    }
}
