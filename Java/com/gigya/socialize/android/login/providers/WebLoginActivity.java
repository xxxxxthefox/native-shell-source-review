package com.gigya.socialize.android.login.providers;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;

/* JADX INFO: loaded from: classes.dex */
public class WebLoginActivity extends Activity {
    protected static WebLoginActivityCallback callback;
    private Boolean justCreated;
    private Uri loginUrl;

    protected interface WebLoginActivityCallback {
        void onResponse(GSObject gSObject);
    }

    public static void setCallback(WebLoginActivityCallback callback2) {
        callback = callback2;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String urlString;
        super.onCreate(savedInstanceState);
        this.justCreated = true;
        if (savedInstanceState == null && getIntent() != null && (urlString = getIntent().getExtras().getString("url")) != null) {
            this.loginUrl = Uri.parse(urlString);
            Intent browserIntent = new Intent("android.intent.action.VIEW", this.loginUrl);
            browserIntent.setFlags(1073741824);
            startActivity(browserIntent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.justCreated.booleanValue()) {
            if (callback != null) {
                GSObject result = new GSObject();
                result.put("errorCode", 200001);
                result.put("errorMessage", "Login process did not complete");
                callback.onResponse(result);
            }
            finish();
            return;
        }
        this.justCreated = false;
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String packageName = GSAPI.getInstance().getContext().getPackageName();
        Uri data = intent.getData();
        if (data != null && data.getScheme().equals(packageName) && data.getHost().equals("gsapi") && callback != null) {
            GSObject response = new GSObject();
            response.parseQueryString(data.getEncodedFragment());
            callback.onResponse(response);
            finish();
        }
    }
}
