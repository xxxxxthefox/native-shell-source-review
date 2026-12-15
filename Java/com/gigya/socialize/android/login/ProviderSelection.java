package com.gigya.socialize.android.login;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import com.facebook.internal.ServerProtocol;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSRequest;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.GSLoginRequest;
import com.gigya.socialize.android.ui.HostActivity;
import com.gigya.socialize.android.ui.WebViewFragment;

/* JADX INFO: loaded from: classes.dex */
public class ProviderSelection {
    private static final String GSAPIURL_RESULT = "gsapi://result/";
    private boolean disableSelection = false;
    private WebViewFragment fragment;
    private Integer hostActivityId;

    public interface ProviderSelectionHandler {
        void onCancel(ProviderSelection providerSelection, FragmentActivity fragmentActivity);

        void onError(ProviderSelection providerSelection, FragmentActivity fragmentActivity, GSObject gSObject);

        void onSelect(ProviderSelection providerSelection, FragmentActivity fragmentActivity, String str, String str2);

        void onShow(ProviderSelection providerSelection, FragmentActivity fragmentActivity);
    }

    public void setDisableSelection(boolean disableSelection) {
        this.disableSelection = disableSelection;
    }

    public String getUrl(GSLoginRequest.LoginRequestType mode, GSObject params) {
        GSObject serverParams = new GSObject();
        serverParams.put("apiKey", GSAPI.getInstance().getAPIKey());
        serverParams.put("requestType", mode.toString());
        serverParams.put("enabledProviders", params.getString("enabledProviders", null));
        serverParams.put("disabledProviders", params.getString("disabledProviders", null));
        serverParams.put("lang", params.getString("lang", null));
        serverParams.put("cid", params.getString("cid", null));
        serverParams.put("sdk", GSAPI.VERSION);
        serverParams.put("lastLoginProvider", GSAPI.getInstance().getLastLoginProvider());
        serverParams.put(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, GSAPIURL_RESULT);
        serverParams.put("sdk", GSAPI.VERSION);
        if (mode.equals(GSLoginRequest.LoginRequestType.addConnection)) {
            serverParams.put("oauth_token", GSAPI.getInstance().getSession().getToken());
        }
        String qs = GSRequest.buildQS(serverParams);
        return String.format("%s://%s.%s/%s?%s", "https", "socialize", GSAPI.getInstance().getAPIDomain(), "gs/mobile/loginui.aspx", qs);
    }

    public void show() {
        HostActivity activity = HostActivity.getActivity(this.hostActivityId);
        this.fragment.show(activity);
    }

    public void finish() {
        HostActivity activity = HostActivity.getActivity(this.hostActivityId);
        activity.finish();
    }

    public void showProgressDialog(String title) {
        HostActivity activity = HostActivity.getActivity(this.hostActivityId);
        activity.showProgressDialog(title);
    }

    public void dismissProgressDialog() {
        HostActivity activity = HostActivity.getActivity(this.hostActivityId);
        activity.dismissProgressDialog();
    }

    public void show(final GSLoginRequest.LoginRequestType mode, final GSObject params, final ProviderSelectionHandler callback) {
        this.hostActivityId = HostActivity.create(GSAPI.getInstance().getContext(), new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.login.ProviderSelection.1
            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCreate(final FragmentActivity activity, Bundle savedInstanceState) {
                if (savedInstanceState == null) {
                    String defaultTitle = mode.equals(GSLoginRequest.LoginRequestType.addConnection) ? "Add A Connection" : "Sign In";
                    String title = params.getString("captionText", defaultTitle);
                    ProviderSelection.this.fragment = (WebViewFragment) activity.getSupportFragmentManager().findFragmentByTag("GigyaWebViewFragment");
                    if (ProviderSelection.this.fragment == null) {
                        ProviderSelection.this.fragment = WebViewFragment.create(activity, "GigyaWebViewFragment", title, ProviderSelection.this.getUrl(mode, params), ProviderSelection.GSAPIURL_RESULT, new WebViewFragment.WebViewFragmentHandler() { // from class: com.gigya.socialize.android.login.ProviderSelection.1.1
                            @Override // com.gigya.socialize.android.ui.WebViewFragment.WebViewFragmentHandler
                            public void onResult(GSObject result) {
                                if (result.getInt("errorCode", 0) == 0) {
                                    if (!ProviderSelection.this.disableSelection) {
                                        callback.onSelect(ProviderSelection.this, activity, result.getString("provider", ""), result.getString("displayName", ""));
                                        return;
                                    }
                                    return;
                                }
                                callback.onError(ProviderSelection.this, activity, result);
                            }
                        }, false);
                        ProviderSelection.this.fragment.setRetainInstance(true);
                    }
                }
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCancel(FragmentActivity activity) {
                callback.onCancel(ProviderSelection.this, activity);
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onStart(FragmentActivity activity) {
                callback.onShow(ProviderSelection.this, activity);
            }
        });
    }
}
