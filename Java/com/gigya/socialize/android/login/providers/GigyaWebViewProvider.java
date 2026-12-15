package com.gigya.socialize.android.login.providers;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.ui.HostActivity;
import com.gigya.socialize.android.ui.WebViewFragment;

/* JADX INFO: loaded from: classes.dex */
public class GigyaWebViewProvider extends GigyaProvider {
    public Boolean isTransparent = false;
    private WebViewFragment webviewDialog;

    @Override // com.gigya.socialize.android.login.providers.GigyaProvider
    public void login(final GSObject params, final LoginProvider.ProviderCallback callback) {
        createActivity(new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.login.providers.GigyaWebViewProvider.1
            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCreate(final FragmentActivity activity, Bundle savedInstanceState) {
                String fragmentTag = params.getString("provider", "provider") + "WebViewFragment";
                if (activity.getSupportFragmentManager().findFragmentByTag(fragmentTag) == null) {
                    String url = GigyaWebViewProvider.this.getUrl(true, "gsapi://login_result", params.getString("endPoint", "socialize.login"), GSAPI.getInstance().getAPIDomain(), params);
                    GigyaWebViewProvider.this.webviewDialog = WebViewFragment.create(activity, fragmentTag, params.getString("captionText", ""), url, "gsapi://login_result", new WebViewFragment.WebViewFragmentHandler() { // from class: com.gigya.socialize.android.login.providers.GigyaWebViewProvider.1.1
                        @Override // com.gigya.socialize.android.ui.WebViewFragment.WebViewFragmentHandler
                        public void onResult(GSObject result) {
                            callback.onResponse(result);
                            activity.finish();
                        }
                    }, GigyaWebViewProvider.this.isTransparent);
                    GigyaWebViewProvider.this.webviewDialog.setRetainInstance(true);
                }
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCancel(FragmentActivity activity) {
                GigyaWebViewProvider.this.cancel(callback);
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onStart(FragmentActivity activity) {
            }
        });
    }
}
