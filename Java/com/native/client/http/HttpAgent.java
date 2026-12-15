package com.native.client.http;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.native.client.NativeSettings;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Array;
import java.net.CookieHandler;
import java.net.CookiePolicy;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class HttpAgent {
    private static final String TAG = "native.httpagent";
    public static final String XSRF_ERROR_MESSAGE = "XSRF Token Validation Failed";
    private static final String XSRF_HEADER_NAME = "X-CSRF-TOKEN";
    private static String mLatestXSRFToken = null;

    public static class HttpHeader {
        public String header;
        public String value;
    }

    public static void onCreate(Context context) {
        CookieSyncManager.createInstance(context);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieSyncManager.getInstance().startSync();
        WebkitCookieManagerProxy coreCookieManager = new WebkitCookieManagerProxy(null, CookiePolicy.ACCEPT_ALL);
        CookieHandler.setDefault(coreCookieManager);
    }

    public static void onPause(File cacheDir, String url) {
        CookieSyncManager.getInstance().stopSync();
    }

    public static void onResume() {
        CookieSyncManager.getInstance().startSync();
    }

    public static void onStop() {
        CookieSyncManager.getInstance().sync();
    }

    public static HttpURLConnection urlToConnection(String url, String post, HttpHeader[] headerList) throws IOException {
        return urlToConnection(url, post, headerList, false);
    }

    public static HttpURLConnection urlToConnection(String url, String post, HttpHeader[] headerList, boolean isXsrfRetry) throws IOException {
        URL urlObj = new URL(url);
        HttpURLConnection httpConnection = (HttpURLConnection) urlObj.openConnection();
        if (headerList != null && Array.getLength(headerList) > 0) {
            for (HttpHeader header : headerList) {
                httpConnection.setRequestProperty(header.header, header.value);
            }
        }
        httpConnection.setRequestProperty("User-Agent", NativeSettings.userAgent());
        httpConnection.setConnectTimeout(60000);
        httpConnection.setReadTimeout(60000);
        if (post != null) {
            httpConnection.setRequestMethod("POST");
            httpConnection.setDoOutput(true);
            httpConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
            if (mLatestXSRFToken != null) {
                httpConnection.setRequestProperty(XSRF_HEADER_NAME, mLatestXSRFToken);
            }
            OutputStreamWriter out = new OutputStreamWriter(httpConnection.getOutputStream());
            out.write(post);
            out.close();
        }
        int status = httpConnection.getResponseCode();
        if (status == 403 && XSRF_ERROR_MESSAGE.equals(httpConnection.getResponseMessage())) {
            String xsrfToken = httpConnection.getHeaderField(XSRF_HEADER_NAME);
            if (!isXsrfRetry && xsrfToken != null) {
                Log.i(TAG, "XSRF: got token. retrying");
                mLatestXSRFToken = xsrfToken;
                return urlToConnection(url, post, headerList, true);
            }
            if (isXsrfRetry) {
                Log.e(TAG, "XSRF Error: retry already attempted. Will not retry");
            } else {
                Log.e(TAG, "XSRF Error: token not present in response. Will not retry");
            }
        }
        if (status != 200) {
            Log.i(TAG, "User-Agent:" + httpConnection.getRequestProperty("User-Agent"));
            Log.i(TAG, "URL:" + url);
            Log.i(TAG, "HTTP Status:" + status);
            return httpConnection;
        }
        CookieSyncManager.getInstance().sync();
        return httpConnection;
    }

    public static HttpResponse readUrlToBytes(String url, String post, HttpHeader[] headerList) {
        HttpURLConnection httpConnection = null;
        HttpResponse response = new HttpResponse();
        long startTime = System.currentTimeMillis();
        if (post == null) {
            response.requestType = HttpResponse.RequestType.GET;
        } else {
            response.requestType = HttpResponse.RequestType.POST;
        }
        response.mUrl = url;
        try {
            try {
                httpConnection = urlToConnection(url, post, headerList);
                response.mResponseCode = httpConnection.getResponseCode();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                while (true) {
                    int length = httpConnection.getInputStream().read(buffer);
                    if (length == -1) {
                        break;
                    }
                    baos.write(buffer, 0, length);
                }
                response.setResponseBody(baos);
                if (httpConnection != null) {
                    httpConnection.disconnect();
                }
            } catch (IOException e) {
                Log.i(TAG, "readUrlToBytes:" + e.toString());
                Log.i(TAG, "url:" + url);
                if (post != null) {
                    Log.i(TAG, "post:" + post);
                }
                try {
                    ByteArrayOutputStream baos2 = new ByteArrayOutputStream();
                    byte[] buffer2 = new byte[1024];
                    while (true) {
                        int length2 = httpConnection.getErrorStream().read(buffer2);
                        if (length2 == -1) {
                            break;
                        }
                        baos2.write(buffer2, 0, length2);
                    }
                    response.setResponseBody(baos2);
                } catch (Exception e1) {
                    Log.i(TAG, "readUrlToBytes also failed to get errorStream, " + e1.toString());
                }
                if (httpConnection != null) {
                    httpConnection.disconnect();
                }
            }
            response.mResponseTime = System.currentTimeMillis() - startTime;
            return response;
        } catch (Throwable th) {
            if (httpConnection != null) {
                httpConnection.disconnect();
            }
            throw th;
        }
    }

    public static String readUrlToString(String url, String post, HttpHeader[] headerList) {
        return readUrlToBytes(url, post, headerList).responseBodyAsString();
    }

    public static HttpResponse readUrl(String url, String post, HttpHeader[] headerList) {
        return readUrlToBytes(url, post, headerList);
    }

    public static Bitmap readUrlToBitmap(String url) {
        Bitmap b = Bitmap.createBitmap(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 150, Bitmap.Config.ARGB_8888);
        try {
            Bitmap b2 = BitmapFactory.decodeStream(urlToConnection(url, null, null).getInputStream());
            return b2;
        } catch (IOException e) {
            e.printStackTrace();
            return b;
        }
    }

    public static HttpHeader getNativeHeader(String url) {
        HttpHeader header = new HttpHeader();
        header.header = "Cookie";
        Uri uri = Uri.parse(url);
        header.value = CookieManager.getInstance().getCookie(uri.getHost());
        return header;
    }
}
