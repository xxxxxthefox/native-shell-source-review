package com.gigya.socialize.android.login;

import com.facebook.internal.NativeProtocol;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.login.providers.FacebookProvider;
import com.gigya.socialize.android.login.providers.GigyaBrowserProvider;
import com.gigya.socialize.android.login.providers.GigyaProvider;
import com.gigya.socialize.android.login.providers.GigyaWebViewProvider;
import com.gigya.socialize.android.login.providers.GooglePlusProvider;
import com.gigya.socialize.android.login.providers.LoginProvider;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class LoginProviderFactory {
    private ConcurrentHashMap<String, LoginProvider> providers = new ConcurrentHashMap<>();
    private GigyaProvider webProvider;

    public LoginProviderFactory() {
        if (FacebookProvider.isConfigured()) {
            try {
                this.providers.put("facebook", new FacebookProvider());
            } catch (Exception e) {
            }
        }
        if (GooglePlusProvider.isConfigured()) {
            try {
                this.providers.put("googleplus", new GooglePlusProvider());
            } catch (Exception e2) {
            }
        }
        updateWebProvider();
    }

    public void updateWebProvider() {
        GSAPI.LoginBehavior behavior = GSAPI.getInstance().getLoginBehavior();
        if (behavior == GSAPI.LoginBehavior.BROWSER) {
            this.webProvider = new GigyaBrowserProvider();
        } else if (behavior == GSAPI.LoginBehavior.WEBVIEW_DIALOG) {
            this.webProvider = new GigyaWebViewProvider();
        }
    }

    public void validatePermissions(GSObject config) {
        for (String providerName : this.providers.keySet()) {
            GSObject permissions = config.getObject(NativeProtocol.RESULT_ARGS_PERMISSIONS, null);
            Boolean hasPermissions = Boolean.valueOf((permissions == null || permissions.getArray(providerName, null) == null) ? false : true);
            if (!hasPermissions.booleanValue()) {
                this.providers.remove(providerName);
            }
        }
    }

    public ConcurrentHashMap<String, LoginProvider> getLoginProviders() {
        return this.providers;
    }

    public LoginProvider getLoginProvider(String name) {
        LoginProvider provider = this.providers.get(name.toLowerCase());
        return provider != null ? this.providers.get(name.toLowerCase()) : this.webProvider;
    }

    public boolean hasLoginProvider(String name) {
        LoginProvider provider = this.providers.get(name.toLowerCase());
        return provider != null;
    }
}
