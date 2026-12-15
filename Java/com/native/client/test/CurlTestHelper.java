package com.native.client.test;

import android.util.Log;
import com.native.client.NativeSettings;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class CurlTestHelper {
    private final String TAG = "InstrumentationTest";

    private static native String doCurlRequestJNI(String str);

    private static native String getCookieStringJNI();

    private static native void initHttpJNI();

    public void init() {
        System.loadLibrary("native");
        NativeSettings.updateNativeSettings();
        initHttpJNI();
    }

    public void doCurlRequest(String url) {
        String response = doCurlRequestJNI(url);
        Log.v("InstrumentationTest", "CurlTestHelper.doCurlRequest() response!=null:" + (response != null));
    }

    public String getCookieString() {
        String curlCookiesString = getCookieStringJNI();
        Log.v("InstrumentationTest", "CurlTestHelper.getCookieString() s:" + curlCookiesString);
        String[] curlCookies = curlCookiesString.split(";");
        String cookieString = "";
        Pattern prefix = Pattern.compile("\tTRUE\t/\tFALSE\t\\d*\t(.*)");
        Log.v("InstrumentationTest", "CurlTestHelper.getCookieString() num:" + curlCookies.length);
        for (String cookie : curlCookies) {
            Matcher m = prefix.matcher(cookie);
            if (m.find()) {
                cookie = m.group(1).replaceFirst("\t", "=");
            }
            cookieString = cookieString + cookie + ";";
        }
        return cookieString;
    }
}
