package com.gigya.socialize.android.login.providers;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenTracker;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.GSPermissionResultHandler;
import com.gigya.socialize.android.ui.HostActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class FacebookProvider extends LoginProvider {
    private CallbackManager fbCallbackManager;
    private LoginManager fbLoginManager;
    private FragmentActivity permissionsActivity;
    private GSPermissionResultHandler permissionsHandler;
    private List<String> requestedPermissions;
    private static final String[] PUBLISH_PERMISSIONS = {"ads_management", "create_event", "manage_friendlists", "manage_notifications", "publish_actions", "publish_stream", "rsvp_event", "publish_pages", "manage_pages"};
    private static final String[] DEFAULT_FACEBOOK_READ_PERMISSIONS = {"email"};

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    public void clearSession() {
        if (getFacebookAccessToken() != null) {
            this.fbLoginManager.logOut();
        }
    }

    public FacebookProvider() throws Exception {
        try {
            FacebookSdk.sdkInitialize(GSAPI.getInstance().getContext());
            this.fbLoginManager = LoginManager.getInstance();
            this.fbCallbackManager = CallbackManager.Factory.create();
            new AccessTokenTracker() { // from class: com.gigya.socialize.android.login.providers.FacebookProvider.1
                @Override // com.facebook.AccessTokenTracker
                protected void onCurrentAccessTokenChanged(AccessToken oldAccessToken, AccessToken currentAccessToken) {
                    if (FacebookProvider.this.permissionsActivity != null) {
                        FacebookProvider.this.permissionsActivity.finish();
                        FacebookProvider.this.permissionsActivity = null;
                    }
                    FacebookProvider.this.reportExtendedToken(currentAccessToken);
                    FacebookProvider.this.permissionsHandler = null;
                }
            };
        } catch (Exception e) {
        }
    }

    public static boolean isConfigured() {
        try {
            Context context = GSAPI.getInstance().getContext();
            ApplicationInfo appInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            String fbAppId = (String) appInfo.metaData.get(FacebookSdk.APPLICATION_ID_PROPERTY);
            return isClassExist("com.facebook.login.LoginManager") && fbAppId != null;
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean isLoggedIn() {
        return getFacebookAccessToken() != null;
    }

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    public void login(final GSObject params, Boolean silent, final LoginProvider.ProviderCallback callback) {
        if (silent.booleanValue()) {
            fail(callback, "Silent login is not supported for this provider.");
            return;
        }
        final List<String> permissions = mergeLoginReadPermissions(params);
        AccessToken fbAccessToken = getFacebookAccessToken();
        if (fbAccessToken != null && isPermissionsGranted(permissions)) {
            success(callback, fbAccessToken.getToken(), fbAccessToken.getExpires().getTime());
        } else {
            createActivity(new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.login.providers.FacebookProvider.2
                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onCreate(final FragmentActivity activity, Bundle savedInstanceState) {
                    try {
                        FacebookProvider.this.fbLoginManager.setLoginBehavior(FacebookProvider.this.extractLoginBehavior(params));
                        FacebookProvider.this.fbLoginManager.registerCallback(FacebookProvider.this.fbCallbackManager, new FacebookCallback<LoginResult>() { // from class: com.gigya.socialize.android.login.providers.FacebookProvider.2.1
                            @Override // com.facebook.FacebookCallback
                            public void onSuccess(LoginResult loginResult) {
                                AccessToken fbAccessToken2 = FacebookProvider.getFacebookAccessToken();
                                activity.finish();
                                FacebookProvider.this.success(callback, fbAccessToken2.getToken(), fbAccessToken2.getExpires().getTime());
                                FacebookProvider.this.fbLoginManager.registerCallback(FacebookProvider.this.fbCallbackManager, null);
                            }

                            @Override // com.facebook.FacebookCallback
                            public void onCancel() {
                                activity.finish();
                                FacebookProvider.this.cancel(callback);
                                FacebookProvider.this.fbLoginManager.registerCallback(FacebookProvider.this.fbCallbackManager, null);
                            }

                            @Override // com.facebook.FacebookCallback
                            public void onError(FacebookException exception) {
                                activity.finish();
                                FacebookProvider.this.fail(callback, exception.getMessage());
                                FacebookProvider.this.fbLoginManager.registerCallback(FacebookProvider.this.fbCallbackManager, null);
                            }
                        });
                        FacebookProvider.this.fbLoginManager.logInWithReadPermissions(activity, permissions);
                    } catch (Exception exception) {
                        activity.finish();
                        FacebookProvider.this.fail(callback, exception.getMessage());
                    }
                }

                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
                    FacebookProvider.this.fbCallbackManager.onActivityResult(requestCode, resultCode, data);
                }

                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onCancel(FragmentActivity activity) {
                    FacebookProvider.this.cancel(callback);
                }

                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onStart(FragmentActivity activity) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LoginBehavior extractLoginBehavior(GSObject params) {
        String defaultBehavior = "SSO_WITH_FALLBACK";
        if (GSAPI.getInstance().getLoginBehavior() == GSAPI.LoginBehavior.WEBVIEW_DIALOG) {
            defaultBehavior = "SUPPRESS_SSO";
        }
        String loginBehavior = params.getString("facebookLoginBehavior", defaultBehavior);
        return LoginBehavior.valueOf(loginBehavior);
    }

    public void requestPermissions(final String type, final List<String> permissions, final GSPermissionResultHandler callback) {
        AccessToken fbAccessToken = getFacebookAccessToken();
        if (fbAccessToken == null) {
            callback.onResult(false, null, null);
        } else if (isPermissionsGranted(permissions)) {
            callback.onResult(true, null, new ArrayList());
        } else {
            this.permissionsHandler = callback;
            createActivity(new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.login.providers.FacebookProvider.3
                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onCreate(FragmentActivity activity, Bundle savedInstanceState) {
                    FacebookProvider.this.permissionsActivity = activity;
                    FacebookProvider.this.requestedPermissions = new ArrayList(permissions);
                    FacebookProvider.this.fbLoginManager.setDefaultAudience(DefaultAudience.FRIENDS);
                    if (type.equals("publish")) {
                        FacebookProvider.this.fbLoginManager.logInWithPublishPermissions(activity, permissions);
                    } else {
                        FacebookProvider.this.fbLoginManager.logInWithReadPermissions(activity, permissions);
                    }
                }

                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
                    FacebookProvider.this.fbCallbackManager.onActivityResult(requestCode, resultCode, data);
                }

                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onCancel(FragmentActivity activity) {
                    callback.onResult(false, null, null);
                }

                @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                public void onStart(FragmentActivity activity) {
                }
            });
        }
    }

    public void reportDeepLink(Intent intent) {
        if (intent.getAction().contains("com.facebook.application")) {
            GSAPI.getInstance().reportURIReferral(intent.getData(), "facebook");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportExtendedToken(AccessToken fbAccessToken) {
        try {
            GSObject params = new GSObject();
            params.put("providerSession", "{\"facebook\": { \"authToken\": \"" + fbAccessToken.getToken() + "\", \"tokenExpiration\": " + fbAccessToken.getExpires().getTime() + "}}");
            GSAPI.getInstance().sendRequest("refreshProviderSession", params, new GSResponseListener() { // from class: com.gigya.socialize.android.login.providers.FacebookProvider.4
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String method, GSResponse response, Object context) {
                    if (FacebookProvider.this.permissionsHandler != null) {
                        Boolean granted = true;
                        if (response.getErrorCode() != 0) {
                            FacebookProvider.this.permissionsHandler.onResult(false, new Exception(response.getErrorMessage()), null);
                            return;
                        }
                        List<String> declinedPermissions = new ArrayList<>();
                        if (FacebookProvider.this.requestedPermissions != null) {
                            declinedPermissions = FacebookProvider.this.getDeclinedPermissionsFromArray(FacebookProvider.this.requestedPermissions);
                            if (FacebookProvider.this.requestedPermissions.size() == declinedPermissions.size()) {
                                granted = false;
                            }
                        }
                        FacebookProvider.this.permissionsHandler.onResult(granted.booleanValue(), null, declinedPermissions);
                    }
                }
            }, null);
        } catch (Exception e) {
            if (this.permissionsHandler != null) {
                this.permissionsHandler.onResult(false, null, null);
            }
        }
    }

    private boolean isPermissionsGranted(List<String> permissions) {
        AccessToken fbAccessToken = getFacebookAccessToken();
        Set<String> grantedPermissions = fbAccessToken.getPermissions();
        for (String permission : permissions) {
            if (!grantedPermissions.contains(permission)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> getDeclinedPermissionsFromArray(List<String> permissions) {
        List<String> declinedPermissions = new ArrayList<>();
        Set<String> allDeclinedPermissions = getFacebookAccessToken().getDeclinedPermissions();
        for (String permission : permissions) {
            if (allDeclinedPermissions.contains(permission)) {
                declinedPermissions.add(permission);
            }
        }
        return declinedPermissions;
    }

    private List<String> mergeLoginReadPermissions(GSObject params) {
        List<String> permissions = new ArrayList<>();
        permissions.addAll(Arrays.asList(DEFAULT_FACEBOOK_READ_PERMISSIONS));
        String defaultPermissionsParam = params.getString("defaultPermissions", null);
        if (defaultPermissionsParam != null) {
            mergePermissions(permissions, Arrays.asList(defaultPermissionsParam.split(",")));
        }
        String extraPermissionsParam = params.getString("facebookReadPermissions", null);
        if (extraPermissionsParam != null) {
            mergePermissions(permissions, Arrays.asList(extraPermissionsParam.split(",")));
        }
        permissions.removeAll(Arrays.asList(PUBLISH_PERMISSIONS));
        return permissions;
    }

    private List<String> mergePermissions(List<String> permissions, List<String> extraPermissions) {
        for (String permission : extraPermissions) {
            if (!permissions.contains(permission)) {
                permissions.add(permission);
            }
        }
        return permissions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AccessToken getFacebookAccessToken() {
        return AccessToken.getCurrentAccessToken();
    }

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    protected void finish() {
    }
}
