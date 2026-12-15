package com.gigya.socialize.android.login.providers;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.ui.HostActivity;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.plus.Plus;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GooglePlusProvider extends LoginProvider {
    private static int GPLUS_CODE_RESOLVE_ERR = 32667;
    Activity currentActivity;
    GoogleApiClient googleClient;

    public static boolean isConfigured() {
        try {
            Context context = GSAPI.getInstance().getContext();
            Boolean exists = Boolean.valueOf(isClassExist("com.google.android.gms.common.GooglePlayServicesUtil") && GooglePlayServicesUtil.isGooglePlayServicesAvailable(context) == 0);
            return exists.booleanValue() && Build.VERSION.SDK_INT >= 8;
        } catch (Throwable th) {
            return false;
        }
    }

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    public void login(final GSObject params, Boolean silent, final LoginProvider.ProviderCallback callback) {
        if (silent.booleanValue()) {
            trySilentLogin(params, callback);
            return;
        }
        if (this.currentActivity != null) {
            this.currentActivity.finish();
        }
        createActivity(new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.login.providers.GooglePlusProvider.1
            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCreate(FragmentActivity activity, Bundle savedInstanceState) {
                GooglePlusProvider.this.currentActivity = activity;
                GooglePlusProvider.this.googleClient = GooglePlusProvider.this.buildGoogleApiClient(params, false, callback);
                GooglePlusProvider.this.googleClient.connect();
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
                if (requestCode == GooglePlusProvider.GPLUS_CODE_RESOLVE_ERR) {
                    if (resultCode == -1) {
                        GooglePlusProvider.this.googleClient.connect();
                    } else if (resultCode == 0) {
                        GooglePlusProvider.this.cancel(callback);
                    } else {
                        GooglePlusProvider.this.fail(callback, data.toString());
                    }
                }
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onCancel(FragmentActivity activity) {
                GooglePlusProvider.this.cancel(callback);
            }

            @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
            public void onStart(FragmentActivity activity) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GoogleApiClient buildGoogleApiClient(final GSObject params, final Boolean silent, final LoginProvider.ProviderCallback callback) {
        GoogleApiClient.Builder builder = new GoogleApiClient.Builder(GSAPI.getInstance().getContext(), new GoogleApiClient.ConnectionCallbacks() { // from class: com.gigya.socialize.android.login.providers.GooglePlusProvider.2
            @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
            public void onConnected(Bundle bundle) {
                String email = Plus.AccountApi.getAccountName(GooglePlusProvider.this.googleClient);
                GooglePlusProvider.this.getGplusToken(params, email, silent, callback);
            }

            @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
            public void onConnectionSuspended(int i) {
            }
        }, new GoogleApiClient.OnConnectionFailedListener() { // from class: com.gigya.socialize.android.login.providers.GooglePlusProvider.3
            @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
            public void onConnectionFailed(ConnectionResult connectionResult) {
                if (!silent.booleanValue()) {
                    GooglePlusProvider.this.tryResolveConnectionFailed(connectionResult, callback);
                    return;
                }
                GSObject error = new GSObject();
                error.put("errorCode", 403012);
                error.put("errorMessage", "Login failed - user has not authorized Google+ app.");
                GooglePlusProvider.this.fail(callback, error);
            }
        });
        builder.addApi(Plus.API);
        for (String scope : getScopes(params)) {
            builder.addScope(new Scope(scope.trim()));
        }
        return builder.build();
    }

    public void trySilentLogin(GSObject params, LoginProvider.ProviderCallback callback) {
        this.googleClient = buildGoogleApiClient(params, true, callback);
        this.googleClient.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryResolveConnectionFailed(ConnectionResult result, LoginProvider.ProviderCallback callback) {
        if (result.hasResolution()) {
            try {
                result.startResolutionForResult(this.currentActivity, GPLUS_CODE_RESOLVE_ERR);
                return;
            } catch (IntentSender.SendIntentException e) {
                fail(callback, e.getMessage());
                return;
            }
        }
        fail(callback, result.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getGPlusTokenBlocking(GSObject params, String email) throws IOException, GoogleAuthException {
        String scope = "oauth2:" + TextUtils.join(" ", getScopes(params));
        return GoogleAuthUtil.getToken(GSAPI.getInstance().getContext(), email, scope);
    }

    private List<String> getScopes(GSObject params) {
        List<String> scopes = new ArrayList<>(Arrays.asList(params.getString("defaultPermissions", "https://www.googleapis.com/auth/plus.login,https://www.googleapis.com/auth/userinfo.email").split(",")));
        String extraPermissionsParam = params.getString("googlePlusExtraPermissions", null);
        if (extraPermissionsParam != null) {
            List<String> extraPermissions = Arrays.asList(extraPermissionsParam.split(","));
            scopes.addAll(extraPermissions);
        }
        return scopes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateGplusToken(String token) throws Exception {
        URL url = new URL("https://www.googleapis.com/oauth2/v1/userinfo?access_token=" + token);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        int serverCode = con.getResponseCode();
        return serverCode != 401;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.gigya.socialize.android.login.providers.GooglePlusProvider$4] */
    public void getGplusToken(final GSObject params, final String email, final Boolean silent, final LoginProvider.ProviderCallback callback) {
        new AsyncTask<Void, Void, Object>() { // from class: com.gigya.socialize.android.login.providers.GooglePlusProvider.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Object doInBackground(Void... params1) {
                String token = null;
                try {
                    token = GooglePlusProvider.this.getGPlusTokenBlocking(params, email);
                } catch (UserRecoverableAuthException e) {
                    return e;
                } catch (GoogleAuthException e2) {
                } catch (IOException e3) {
                }
                if (token != null) {
                    try {
                        if (!GooglePlusProvider.this.validateGplusToken(token)) {
                            GoogleAuthUtil.invalidateToken(GSAPI.getInstance().getContext(), token);
                            token = GooglePlusProvider.this.getGPlusTokenBlocking(params, email);
                        }
                    } catch (Exception e4) {
                        return e4;
                    }
                }
                return token;
            }

            @Override // android.os.AsyncTask
            protected void onPostExecute(Object result) {
                if (result != null) {
                    if ((result instanceof UserRecoverableAuthException) && !silent.booleanValue()) {
                        if (GooglePlusProvider.this.googleClient.isConnected()) {
                            GooglePlusProvider.this.googleClient.disconnect();
                        }
                        GooglePlusProvider.this.currentActivity.startActivityForResult(((UserRecoverableAuthException) result).getIntent(), GooglePlusProvider.GPLUS_CODE_RESOLVE_ERR);
                        return;
                    } else if (result instanceof Exception) {
                        GooglePlusProvider.this.fail(callback, ((Exception) result).toString());
                        return;
                    } else if (result instanceof String) {
                        GooglePlusProvider.this.success(callback, (String) result, -1L);
                        return;
                    } else {
                        GooglePlusProvider.this.fail(callback, "");
                        return;
                    }
                }
                GooglePlusProvider.this.fail(callback, "");
            }
        }.execute(new Void[0]);
    }

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    protected void finish() {
        if (this.googleClient.isConnected()) {
            this.googleClient.disconnect();
        }
        if (this.currentActivity != null) {
            this.currentActivity.finish();
            this.currentActivity = null;
        }
    }
}
