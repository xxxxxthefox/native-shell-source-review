package com.gigya.socialize.android.login.providers;

import android.content.Context;
import android.content.Intent;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.GSAPI;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes.dex */
public class GigyaBrowserProvider extends GigyaProvider {
    @Override // com.gigya.socialize.android.login.providers.GigyaProvider
    public void login(final GSObject params, final LoginProvider.ProviderCallback callback) {
        params.remove("gmid");
        GSAPI.getInstance().sendRequest("socialize.getGmidTicket", (GSObject) null, true, new GSResponseListener() { // from class: com.gigya.socialize.android.login.providers.GigyaBrowserProvider.1
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String method, GSResponse response, Object context) {
                if (response.getErrorCode() == 0) {
                    params.put("gmidTicket", response.getString("gmidTicket", ""));
                }
                String url = GigyaBrowserProvider.this.getUrl(true, GSAPI.getInstance().getContext().getPackageName() + "://gsapi/login_result", params.getString("endPoint", "socialize.login"), GSAPI.getInstance().getAPIDomain(), params);
                WebLoginActivity.setCallback(new WebLoginActivity.WebLoginActivityCallback() { // from class: com.gigya.socialize.android.login.providers.GigyaBrowserProvider.1.1
                    @Override // com.gigya.socialize.android.login.providers.WebLoginActivity.WebLoginActivityCallback
                    public void onResponse(GSObject response2) {
                        if (callback != null) {
                            callback.onResponse(response2);
                        }
                    }
                });
                Context appContext = GSAPI.getInstance().getContext();
                Intent loginIntent = new Intent(appContext, (Class<?>) WebLoginActivity.class);
                loginIntent.putExtra("url", url);
                loginIntent.setFlags(DriveFile.MODE_READ_ONLY);
                appContext.startActivity(loginIntent);
            }
        }, (Object) null);
    }
}
