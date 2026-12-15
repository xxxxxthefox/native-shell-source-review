package com.native.client.http;

import android.util.Log;
import com.native.client.AndroidAppSettings;
import com.native.client.NativeSettings;
import com.native.client.managers.RbxReportingManager;
import com.native.client.managers.SessionManager;
import java.io.IOException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.CookieStore;
import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class WebkitCookieManagerProxy extends CookieManager {
    private static final String TAG = "native.webkitCookieMgr";
    private android.webkit.CookieManager webkitCookieManager;

    public WebkitCookieManagerProxy() {
        this(null, null);
    }

    WebkitCookieManagerProxy(CookieStore store, CookiePolicy cookiePolicy) {
        super(null, cookiePolicy);
        this.webkitCookieManager = android.webkit.CookieManager.getInstance();
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> responseHeaders) throws IOException {
        if (uri != null && responseHeaders != null) {
            String domain = uri.getHost();
            if (!AndroidAppSettings.DisableCookieDomainTrimming()) {
                domain = domain.replace("m.", "").replace("www.", "").replace("api.", "").replace("web.", "");
            }
            for (String headerKey : responseHeaders.keySet()) {
                if (headerKey != null && (headerKey.equalsIgnoreCase("Set-Cookie2") || headerKey.equalsIgnoreCase("Set-Cookie"))) {
                    for (String headerValue : responseHeaders.get(headerKey)) {
                        if (headerValue.contains(".ROBLOSECURITY")) {
                            getAndSetLatestCookieExpiration(headerValue);
                        }
                        if (headerValue.contains(".ROBLOSECURITY=;")) {
                            RbxReportingManager.fireAuthCookieFlush(System.currentTimeMillis(), uri.toString());
                        }
                        this.webkitCookieManager.setCookie(domain, headerValue);
                    }
                }
            }
            NativeSettings.saveNativeCookies(domain, android.webkit.CookieManager.getInstance().getCookie(domain));
        }
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> requestHeaders) throws IOException {
        if (uri == null || requestHeaders == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        String url = uri.toString();
        Map<String, List<String>> res = new HashMap<>();
        String cookie = this.webkitCookieManager.getCookie(url);
        if (cookie != null) {
            res.put("Cookie", Arrays.asList(cookie));
        }
        return res;
    }

    @Override // java.net.CookieManager
    public CookieStore getCookieStore() {
        throw new UnsupportedOperationException();
    }

    private static void getAndSetLatestCookieExpiration(String cookie) {
        if (cookie != null) {
            Log.i(TAG, "Cookie = " + cookie);
            Pattern pattern = Pattern.compile("([0-9]+-\\w+-[0-9][0-9][0-9][0-9]\\s[0-9][0-9]:[0-9][0-9]:[0-9][0-9]\\sGMT);");
            Matcher match = pattern.matcher(cookie);
            if (match.find()) {
                SimpleDateFormat f = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss z");
                try {
                    Date d = f.parse(match.group(1));
                    SessionManager.getInstance().setAuthCookieExpiration(Long.valueOf(d.getTime()));
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
