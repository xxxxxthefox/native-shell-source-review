package com.gigya.socialize;

import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SigUtils {
    public static String getOAuth1Signature(String baseString, String secret) throws MalformedURLException, InvalidKeyException, UnsupportedEncodingException {
        byte[] keyBytes = Base64.decode(secret);
        return calcSignature("HmacSHA1", baseString, keyBytes);
    }

    private static String calcSignature(String algorithmName, String text, byte[] key) throws InvalidKeyException, UnsupportedEncodingException {
        byte[] textData = text.getBytes("UTF-8");
        SecretKeySpec signingKey = new SecretKeySpec(key, algorithmName);
        try {
            Mac mac = Mac.getInstance(algorithmName);
            mac.init(signingKey);
            byte[] rawHmac = mac.doFinal(textData);
            return Base64.encodeToString(rawHmac, false);
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }

    public static String calcOAuth1BaseString(String httpMethod, String url, GSRequest request) throws MalformedURLException, UnsupportedEncodingException {
        StringBuilder normalizedUrl = new StringBuilder();
        URL u = new URL(url);
        normalizedUrl.append(u.getProtocol().toLowerCase());
        normalizedUrl.append("://");
        normalizedUrl.append(u.getHost().toLowerCase());
        if ((u.getProtocol().toUpperCase().equals("HTTP") && u.getPort() != 80 && u.getPort() != -1) || (u.getProtocol().toUpperCase().equals("HTTPS") && u.getPort() != 443 && u.getPort() != -1)) {
            normalizedUrl.append(':');
            normalizedUrl.append(u.getPort());
        }
        normalizedUrl.append(u.getPath());
        StringBuilder queryString = new StringBuilder();
        for (String key : request.getParams().getKeys()) {
            if (request.urlEncodedParam(key) != null) {
                queryString.append(key);
                queryString.append("=");
                queryString.append(request.urlEncodedParam(key));
                queryString.append("&");
            }
        }
        queryString.deleteCharAt(queryString.length() - 1);
        String baseString = httpMethod.toUpperCase() + "&" + GSRequest.UrlEncode(normalizedUrl.toString()) + "&" + GSRequest.UrlEncode(queryString.toString());
        return baseString;
    }
}
