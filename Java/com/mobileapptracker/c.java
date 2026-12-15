package com.mobileapptracker;

import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpProtocolParams;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpClient f813a;

    public c() {
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
        schemeRegistry.register(new Scheme("https", SSLSocketFactory.getSocketFactory(), 443));
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
        HttpProtocolParams.setContentCharset(basicHttpParams, "UTF-8");
        HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 60000);
        HttpConnectionParams.setSoTimeout(basicHttpParams, 60000);
        this.f813a = new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
    }

    public final JSONObject a(String str, JSONObject jSONObject, boolean z) {
        HttpResponse httpResponseExecute;
        if (jSONObject == null || jSONObject.length() == 0) {
            try {
                httpResponseExecute = this.f813a.execute(new HttpGet(str));
            } catch (Exception e) {
                if (z) {
                    Log.d("MobileAppTracker", "Request error with URL " + str);
                }
                e.printStackTrace();
                httpResponseExecute = null;
            }
        } else {
            try {
                StringEntity stringEntity = new StringEntity(jSONObject.toString());
                stringEntity.setContentType("application/json");
                HttpPost httpPost = new HttpPost(str);
                httpPost.setEntity(stringEntity);
                httpResponseExecute = this.f813a.execute(httpPost);
            } catch (Exception e2) {
                e2.printStackTrace();
                httpResponseExecute = null;
            }
        }
        if (httpResponseExecute != null) {
            try {
                StatusLine statusLine = httpResponseExecute.getStatusLine();
                Header firstHeader = httpResponseExecute.getFirstHeader("X-MAT-Responder");
                if (z) {
                    Log.d("MobileAppTracker", "Request completed with status " + statusLine.getStatusCode());
                }
                if (statusLine.getStatusCode() >= 200 && statusLine.getStatusCode() <= 299) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpResponseExecute.getEntity().getContent(), "UTF-8"));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line).append("\n");
                    }
                    bufferedReader.close();
                    if (sb.length() > 0) {
                        return new JSONObject(new JSONTokener(sb.toString()));
                    }
                } else if (statusLine.getStatusCode() == 400 && firstHeader != null) {
                    if (!z) {
                        return null;
                    }
                    Log.d("MobileAppTracker", "Request received 400 error from MAT server, won't be retried");
                    return null;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return new JSONObject();
    }
}
