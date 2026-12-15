package com.native.client;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.util.Log;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.common.Scopes;
import com.native.client.managers.SessionManager;
import com.native.iab.Purchase;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NativeSettings {
    private static final String TAG = "native.config";
    private static Context mContext = null;
    private static String mVersion = "version missing";
    private static boolean mFakeUserAgent = true;
    private static String mFakeUserAgentString = null;
    private static String mActualUserAgentString = null;
    private static String mUserAgentSuffix = null;
    private static boolean isSw500dp = false;
    private static String mBaseUrl = null;
    private static String mBaseMobileUrl = null;
    private static boolean mEnableBreakpad = false;
    private static boolean mCleanupBreakpadDumps = true;
    private static String mWebViewURLOverride = null;
    private static boolean mUseWebURLOverride = false;
    private static String mCacheDirectory = null;
    private static String mFilesDirectory = null;
    private static int mNDKProfilerFrequency = 0;
    private static String mDeviceNotSupported = null;
    private static boolean mDeviceNotSupportedSkippable = true;
    private static File mNativeCookiesTmpFile = null;
    private static boolean mIsInternalBuild = false;
    private static boolean mGooglePlayServicesAvailable = false;
    static SharedPreferences mKeyValues = null;
    static String eventsData = null;
    public static boolean isUserUnder13 = false;
    private static boolean mEmailNotificationEnabled = false;
    private static boolean mPasswordNotificationEnabled = false;
    private static String mUserEmail = null;
    public static boolean userHasPassword = true;
    private static boolean mFirstLaunch = true;
    public static String mDeviceId = "";
    public static String mBrowserTrackerId = "";
    public static int mDeviceDensity = 0;
    static boolean dontReloadMorePage = false;

    private static native boolean nativeEnableNDKProfiler(int i);

    private static native void nativeInitBreakpad(boolean z);

    private static native void nativeInitFastLog();

    private static native void nativeLocaleDecimalPoint(Byte b);

    private static native void nativeSetBaseUrl(String str);

    private static native void nativeSetCacheDirectory(String str);

    private static native void nativeSetCookiesForDomain(String str, String str2);

    private static native void nativeSetExceptionReasonFilename(String str);

    private static native void nativeSetFilesDirectory(String str);

    private static native void nativeSetHttpProxy(String str, long j);

    private static native void nativeSetPlatformUserAgent(String str);

    private static native void nativeSetNativeVersion(String str);

    public static SharedPreferences getKeyValues() {
        return mKeyValues;
    }

    public static String version() {
        return mVersion;
    }

    public static boolean isInternalBuild() {
        return mIsInternalBuild;
    }

    public static boolean isTablet() {
        return isSw500dp;
    }

    public static boolean isPhone() {
        return !isSw500dp;
    }

    public static String baseUrl() {
        return "http://" + (isTablet() ? mBaseUrl : mBaseMobileUrl);
    }

    public static String baseUrlWWW() {
        return "http://" + mBaseUrl;
    }

    public static String baseUrlSecure() {
        return "https://" + (isTablet() ? mBaseUrl : mBaseMobileUrl);
    }

    public static String baseUrlSecureWWW() {
        return "https://" + mBaseUrl;
    }

    public static String baseUrlAPI() {
        return mBaseUrl.replace("www.", "https://api.");
    }

    static String baseUrlInternalDebug() {
        return "http://" + mKeyValues.getString("internalDebugUrl", "failed");
    }

    public static boolean isTestSite() {
        String bUrl = isTablet() ? mBaseUrl : mBaseMobileUrl;
        if (bUrl.indexOf(".nativelabs.com") != -1) {
            return true;
        }
        return false;
    }

    static String baseURLNoHttp() {
        return mBaseUrl;
    }

    static void setBaseUrlDebug(String newUrl) {
        mBaseUrl = newUrl;
        updateSharedPrefs("BaseUrl", newUrl);
    }

    static void setBaseMobileUrlDebug(String newUrl) {
        mBaseMobileUrl = newUrl;
        updateSharedPrefs("BaseMobileUrl", newUrl);
    }

    static boolean enableBreakpad() {
        return mEnableBreakpad;
    }

    static boolean cleanupBreakpadDumps() {
        return mCleanupBreakpadDumps;
    }

    static String webViewURLOverride() {
        return mWebViewURLOverride;
    }

    static boolean useWebURLOverride() {
        return mUseWebURLOverride;
    }

    static String userAgentSuffix() {
        return mUserAgentSuffix;
    }

    static void updateSharedPrefs(String key, String value) {
        try {
            SharedPreferences.Editor editor = mKeyValues.edit();
            editor.putString(key, value);
            editor.putString("internalDebugUrl", value);
            editor.apply();
        } catch (Exception e) {
            Log.e(TAG, "Error setting SharedPrefs: " + e.toString());
        }
    }

    static String userAgentNotFaked() {
        if (mActualUserAgentString != null) {
            return mActualUserAgentString;
        }
        long memory = Utils.getDeviceTotalMegabytes();
        Point screenSize = Utils.getScreenSize(mContext);
        Point dpi = Utils.getScreenDpi(mContext);
        Point dpsz = Utils.getScreenDpSize(mContext);
        String deviceName = Utils.getDeviceName();
        String androidVersion = Build.VERSION.RELEASE;
        String webKitVersion = Utils.getWebkitVersion(mContext);
        String phoneOrTablet = Utils.isDevicePhone(mContext) ? "Phone" : "Tablet";
        mActualUserAgentString = Utils.format("Mozilla/5.0 (%dMB; %dx%d; %dx%d; %dx%d; %s; %s) %s (KHTML, like Gecko)  NATIVE Android App %s %s Hybrid()", Long.valueOf(memory), Integer.valueOf(screenSize.x), Integer.valueOf(screenSize.y), Integer.valueOf(dpi.x), Integer.valueOf(dpi.y), Integer.valueOf(dpsz.x), Integer.valueOf(dpsz.y), deviceName, androidVersion, webKitVersion, mVersion, phoneOrTablet);
        return mActualUserAgentString;
    }

    public static String userAgent() {
        return mFakeUserAgent ? mFakeUserAgentString : userAgentNotFaked();
    }

    public static String loginUrl() {
        return baseUrlSecureWWW() + "mobileapi/login/";
    }

    public static String loginApiUrl() {
        return baseUrlAPI() + "login/v1";
    }

    public static String logoutUrl() {
        return baseUrlSecureWWW() + "mobileapi/logout";
    }

    public static String logoutApiUrl() {
        return baseUrlAPI() + "sign-out/v1";
    }

    public static String userInfoUrl() {
        return Utils.format("%smobileapi/userinfo", baseUrlSecure());
    }

    public static String accountInfoApiUrl() {
        return baseUrlAPI() + "users/account-info";
    }

    public static String balanceApiUrl() {
        return baseUrlAPI() + "my/balance";
    }

    public static String loginCaptchaValidateUrl() {
        return baseUrlAPI() + "captcha/validate/login";
    }

    public static String signupCaptchaValidateUrl() {
        return baseUrlAPI() + "captcha/validate/signup";
    }

    public static String signUpUrl() {
        return baseUrlSecureWWW() + "mobileapi/securesignup";
    }

    public static String signUpApiUrl() {
        return baseUrlAPI() + "signup/v1";
    }

    public static String signUpUrlArgs(String userName, String password, String gender, String dateOfBirth, String email) {
        return Utils.format("userName=%s&password=%s&gender=%s&dateOfBirth=%s&email=%s", userName, password, gender, dateOfBirth, email);
    }

    static String usernameCheckUrl(String userName) {
        return Utils.format("%sUserCheck/checkifinvalidusernameforsignup?username=%s", baseUrlSecureWWW(), userName);
    }

    static String usernameCheckUrlXBOX(String userName) {
        return Utils.format("%ssignup/is-username-valid?username=%s", baseUrlAPI(), userName);
    }

    static String passwordCheckUrl() {
        return baseUrlSecureWWW() + "UserCheck/validatepasswordforsignup";
    }

    static String passwordCheckUrlArgs(String userName, String password) {
        return Utils.format("password=%s&username=%s", password, userName);
    }

    static String passwordCheckUrlXBOX(String userName, String password) {
        return Utils.format("%ssignup/is-password-valid?username=%s&password=%s", baseUrlAPI(), userName, password);
    }

    static String recommendUsernameUrl(String userName) {
        return Utils.format("%sUserCheck/getrecommendedusername?usernameToTry=%s", baseUrlSecureWWW(), userName);
    }

    public static String captchaUrl() {
        return baseUrlWWW() + "mobile-captcha";
    }

    public static String captchaFailedUrl() {
        return captchaUrl() + "?";
    }

    public static String captchaSolvedUrl() {
        return baseUrlWWW() + "mobile-captcha-solved";
    }

    static String homeUrl() {
        return baseUrlSecureWWW() + "home";
    }

    static String gamesUrl() {
        return baseUrlWWW() + "games";
    }

    static String gamesUrlBroken() {
        return baseUrlWWW() + (AndroidAppSettings.UseNewWebGamesPage() ? "games" : "games/list");
    }

    static String catalogUrl() {
        return baseUrl() + (isTablet() ? "catalog/" : "catalog/");
    }

    static String characterUrl() {
        return baseUrl() + "My/Character.aspx";
    }

    static String tradeUrl() {
        return baseUrl() + "My/Money.aspx";
    }

    static String forumUrl() {
        return "http://www.native.com/Forum/default.aspx";
    }

    static String blogUrl() {
        return "http://blog.native.com/";
    }

    static String helpUrl() {
        return "https://en.help.native.com/hc/en-us";
    }

    static String settingsUrl() {
        return baseUrlSecureWWW() + "my/account";
    }

    static String buildersClubUrl() {
        return baseUrl() + "mobile-app-upgrades/";
    }

    static String robuxOnlyUrl() {
        return baseUrlSecureWWW() + "mobile-app-upgrades/native-ios/robux";
    }

    static String buildersClubOnlyUrl() {
        return baseUrlSecureWWW() + "mobile-app-upgrades/native-ios/bc";
    }

    static String messagesUrl() {
        return baseUrl() + (isTablet() ? "my/messages/#!/inbox" : "inbox");
    }

    static String groupsUrl() {
        return baseUrl() + (isTablet() ? "My/Groups.aspx" : "my-groups");
    }

    static String leaderboardsUrl() {
        return baseUrl() + "leaderboards";
    }

    static String inventoryUrl() {
        return getUsersPageUrl("inventory");
    }

    static String profileUrl() {
        return getUsersPageUrl(Scopes.PROFILE);
    }

    static String friendsUrl() {
        return getUsersPageUrl(NativeProtocol.AUDIENCE_FRIENDS);
    }

    static String searchUsersUrl(String term) {
        return baseUrl() + (isTablet() ? "users/search?keyword=" : "people?search=") + term;
    }

    static String searchGamesUrl(String q) {
        return baseUrlWWW() + "games/?Keyword=" + q;
    }

    static String searchCatalogUrl(String q) {
        return baseUrl() + "catalog/browse.aspx?CatalogContext=1&Keyword=" + q;
    }

    static String upgradeCheckUrl() {
        return baseUrlWWW() + "mobileapi/check-app-version?appVersion=" + (Build.BRAND.equals("Amazon") ? "AppAmazonV" : "AppAndroidV") + version();
    }

    static String getUsersPageUrl(String page) {
        int userId = SessionManager.getInstance().getUserId();
        return userId != -1 ? baseUrlSecureWWW() + "users/" + userId + "/" + page : baseUrlSecureWWW() + "users/" + page;
    }

    static String loginWebUrl() {
        return baseUrl() + "Login";
    }

    static String WWWLoginWebUrl() {
        return baseUrlWWW() + "Login";
    }

    static String secureLoginWebUrl() {
        return baseUrlSecure() + "Login";
    }

    static String newLoginWebUrl() {
        return baseUrl() + "newlogin";
    }

    static String secureWWWNewLoginWebUrl() {
        return baseUrlSecureWWW() + "NewLogin";
    }

    public static boolean isLoginRequiredWebUrl(String url) {
        boolean isLoginUrl = url.startsWith(loginWebUrl()) || url.startsWith(WWWLoginWebUrl()) || url.startsWith(secureLoginWebUrl()) || url.startsWith(newLoginWebUrl()) || url.startsWith(secureWWWNewLoginWebUrl());
        return isLoginUrl & (url.contains("Login/FulfillConstraint.aspx") ? false : true);
    }

    static String appSettingsUrl() {
        return "http://clientsettings.api." + baseURLNoHttp().replace("www.", "") + "Setting/QuietGet/AndroidAppSettings/?apiKey=76E5A40C-3AE1-4028-9F10-7C62520BD94F";
    }

    public static void setUserEmail(String newEmail) {
        mUserEmail = newEmail;
    }

    static String verifyPurchaseReceiptUrlForGoogle(Purchase p, boolean isRetry) {
        return baseUrlSecure() + "mobileapi/google-purchase?packageName=" + p.getPackageName() + "&productId=" + p.getSku() + "&orderId=" + p.getOrderId() + "&isRetry=" + isRetry + "&token=" + p.getToken();
    }

    static String verifyPurchaseReceiptUrlForAmazon(String receiptId, String userId, boolean isRetry) {
        return baseUrlSecure() + "mobileapi/amazon-purchase?receiptId=" + receiptId + "&amazonUserId=" + userId + "&isRetry=" + isRetry;
    }

    static String validatePurchaseUrl() {
        return baseUrlSecureWWW() + "mobileapi/validate-mobile-purchase";
    }

    static String validatePurchaseParams(String productId) {
        return Utils.format("productId=%s", productId);
    }

    public static String eventsUrl() {
        return baseUrlWWW() + "sponsoredpage/list-json";
    }

    static String changePasswordUrl() {
        return baseUrlSecureWWW() + "account/changepassword";
    }

    static String changePasswordParams(String oldPw, String newPw, String confirmPw) {
        return Utils.format("oldPassword=%s&newPassword=%s&confirmNewPassword=%s", oldPw, newPw, confirmPw);
    }

    static String changeEmailUrl() {
        return baseUrlSecureWWW() + "account/changeemail";
    }

    static String changeEmailParams(String newEmail, String currPassword) {
        return Utils.format("emailAddress=%s&password=%s", newEmail, currPassword);
    }

    public static String userAgeBracketUrl() {
        return baseUrlSecureWWW() + "my/account/json";
    }

    public static String accountNotificationsUrl() {
        return baseUrlAPI() + "notifications/account";
    }

    public static void setAccountNotificationSettings(JSONObject json) {
        mEmailNotificationEnabled = json.optBoolean("EmailNotificationEnabled", false);
        mPasswordNotificationEnabled = json.optBoolean("PasswordNotificationEnabled", false);
    }

    public static boolean isEmailNotificationEnabled() {
        return mEmailNotificationEnabled;
    }

    public static void disableEmailNotification() {
        mEmailNotificationEnabled = false;
    }

    public static boolean isPasswordNotificationEnabled() {
        return mPasswordNotificationEnabled;
    }

    public static void disablePasswordNotification() {
        mPasswordNotificationEnabled = false;
    }

    public static String getUserEmail() {
        return (mUserEmail == null || mUserEmail.equals("null")) ? "" : mUserEmail;
    }

    public static String getSanitizedUserEmail() {
        return Utils.sanitizeEmailAddress(getUserEmail());
    }

    public static String userHasPasswordUrl() {
        return baseUrlAPI() + "social/has-user-set-password";
    }

    public static String deviceIDUrl() {
        return baseUrlAPI() + "device/initialize";
    }

    public static boolean isFirstLaunch() {
        return mFirstLaunch;
    }

    public static void finishedFirstLaunch() {
        mFirstLaunch = false;
    }

    private static String rbxAnalyticsUrl() {
        return "http://ecsv2.native.com/pe.png?t=mobile&lt=" + String.format("%tFT%<tT.%<tLZ", Calendar.getInstance(TimeZone.getTimeZone("Z"))) + "&mdid=" + mDeviceId;
    }

    private static String rbxAnalyticsTestUrl() {
        return "http://ecsv2.sitetest3.nativelabs.com/pe.png?t=mobile&lt=" + String.format("%tFT%<tT.%<tLZ", Calendar.getInstance(TimeZone.getTimeZone("Z"))) + "&mdid=" + mDeviceId;
    }

    public static String evtAppLaunchUrl(String ctx) {
        return rbxAnalyticsUrl() + "&evt=appLaunch&ctx=" + ctx + "&appStoreSource=google";
    }

    public static String evtScreenLoadedUrl(String ctx) {
        return rbxAnalyticsUrl() + "&evt=screenLoaded&ctx=" + ctx;
    }

    public static String evtButtonClickUrl(String ctx, String btn) {
        return rbxAnalyticsUrl() + "&evt=buttonClick&ctx=" + ctx + "&btn=" + btn;
    }

    public static String evtButtonClickUrl(String ctx, String btn, String custom) {
        return rbxAnalyticsUrl() + "&evt=buttonClick&ctx=" + ctx + "&btn=" + btn + "&cstm=" + custom;
    }

    public static String evtFormFieldUrl(String ctx, String input, boolean vis) {
        return rbxAnalyticsUrl() + "&evt=formValidation&ctx=" + ctx + "&input=" + input;
    }

    public static String evtFormFieldUrl(String ctx, String input, boolean vis, String msg) {
        return rbxAnalyticsUrl() + "&evt=formValidation&ctx=" + ctx + "&input=" + input + "&vis=" + vis + "&msg=" + msg;
    }

    public static String evtClientSideError(String ctx, String error) {
        return rbxAnalyticsUrl() + "&evt=clientSideError&ctx=" + ctx + "&error=" + error;
    }

    public static String evtClientSideError(String ctx, String error, String cstm) {
        return rbxAnalyticsUrl() + "&evt=clientSideError&ctx=" + ctx + "&error=" + error + "&cstm=" + cstm;
    }

    public static String socialLoginUrl() {
        return baseUrlAPI() + "social/postlogin?";
    }

    public static String socialLoginParams(String UIDSignature, String signatureTimestamp, String UID, String provider, String loginProvider, String loginProviderUID, String birthDay, String birthMonth, String birthYear) {
        return "UIDSignature=" + UIDSignature + "&signatureTimestamp=" + signatureTimestamp + "&UID=" + UID + "&provider=" + provider + "&loginProvider=" + loginProvider + "&loginProviderUID=" + loginProviderUID + "&birthDay=" + birthDay + "&birthMonth=" + birthMonth + "&birthYear=" + birthYear;
    }

    public static String socialSignupUrl() {
        return baseUrlAPI() + "social/signup?";
    }

    public static String socialSignupParams(String userName, String gigyaUid, String birthday, String gender, String email) {
        return "username=" + userName + "&gigyaUid=" + gigyaUid + "&birthday=" + birthday + "&gender=" + gender + "&email=" + email;
    }

    public static String socialConnectUrl() {
        return baseUrlSecureWWW() + "social/update-info";
    }

    public static String socialDisconnectUrl() {
        return baseUrlSecureWWW() + "social/disconnect";
    }

    public static String socialDisconnectParams(String network) {
        return "provider=" + network;
    }

    public static String socialAuthDataUrl() {
        return baseUrlAPI() + "social/get-uidsignature-timestamp";
    }

    public static String ephemeralCounterParams(String counterName, int amount) {
        return "&counterName=" + counterName + "&amount=" + amount;
    }

    public static String ephemeralCounterUrl() {
        return mBaseUrl.replace("www.", "http://ephemeralcounters.api.") + "v1.1/Counters/Increment/?apiKey=76E5A40C-3AE1-4028-9F10-7C62520BD94F";
    }

    public static void saveNativeCookies(String domain, String cookies) {
        if (domain != null && cookies != null) {
            Utils.writeToFile(mNativeCookiesTmpFile, domain + "\n" + cookies);
        }
    }

    static String exceptionReasonFilename() {
        return "exception_reason.txt";
    }

    static String deviceNotSupportedString() {
        return mDeviceNotSupported;
    }

    static boolean deviceNotSupportedSkippable() {
        return mDeviceNotSupportedSkippable;
    }

    static void initConfig(Context c) throws IOException {
        mContext = c;
        mKeyValues = mContext.getSharedPreferences("prefs", 4);
        try {
            JSONObject j = Utils.loadJson(c, R.raw.native_settings);
            mFakeUserAgent = j.getBoolean("FakeUserAgent");
            mFakeUserAgentString = j.getString("FakeUserAgentString");
            mUserAgentSuffix = j.getString("UserAgentSuffix");
            mBaseUrl = j.getString("BaseUrl");
            mBaseMobileUrl = j.getString("BaseMobileUrl");
            mEnableBreakpad = j.getBoolean("EnableBreakpad");
            mCleanupBreakpadDumps = j.optBoolean("CleanupBreakpadDumps", true);
            mWebViewURLOverride = j.optString("WebViewURLOverride", null);
            mUseWebURLOverride = j.optBoolean("UseURLOverride", false);
            mNDKProfilerFrequency = j.getInt("NDKProfilerFrequency");
            mIsInternalBuild = j.optBoolean("InternalBuild", false);
            if (mIsInternalBuild) {
                mBaseUrl = mKeyValues.getString("internalDebugUrl", baseUrl());
            }
            try {
                PackageInfo pinfo = ((Application) mContext).getPackageManager().getPackageInfo(mContext.getPackageName(), 0);
                mVersion = pinfo.versionName;
                mDeviceDensity = c.getResources().getDisplayMetrics().densityDpi;
                if (!Utils.getDeviceHasNEON()) {
                    mDeviceNotSupported = "Requires NEON instructions";
                    mDeviceNotSupportedSkippable = false;
                } else if (Utils.getScreenDpi(mContext).x < 180) {
                    mDeviceNotSupported = "";
                } else if (Build.MODEL.equals("SM\u00ad-T210R")) {
                    mDeviceNotSupported = "SM\u00ad-T210R";
                }
                isSw500dp = c.getResources().getBoolean(R.bool.sw500dp);
                mFilesDirectory = mContext.getFilesDir().getAbsolutePath();
                String cacheDir = initCacheDirectory(mContext);
                initCookiesTempFile(cacheDir);
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("Cannot Read Package Info for Version String: " + e.getMessage());
            }
        } catch (JSONException e2) {
            throw new IOException("Cannot parse JSON resource: res/raw/native_settings: " + e2.getMessage());
        }
    }

    public static String initCacheDirectory(Context context) {
        mCacheDirectory = context.getCacheDir().getAbsolutePath();
        return mCacheDirectory;
    }

    public static File initCookiesTempFile(String cacheDir) {
        mNativeCookiesTmpFile = new File(cacheDir, "2345sd-2345234-cookies.txt");
        return mNativeCookiesTmpFile;
    }

    public static void enableNDKProfiler(boolean enable) {
        if (enable) {
            boolean doesExist = nativeEnableNDKProfiler(mNDKProfilerFrequency);
            if (doesExist) {
                Log.e(TAG, "Setting NDK Profiler frequency: " + mNDKProfilerFrequency);
                return;
            }
            return;
        }
        boolean doesExist2 = nativeEnableNDKProfiler(0);
        if (doesExist2) {
            Utils.chmod(mFilesDirectory + "/gmon.out", 493);
        }
    }

    public static void updateNativeSettings() {
        nativeSetExceptionReasonFilename(exceptionReasonFilename());
        if (baseUrl() == null) {
            throw new NullPointerException("Missing baseUrl()");
        }
        if (mIsInternalBuild) {
            nativeSetBaseUrl(baseUrlInternalDebug());
        } else {
            nativeSetBaseUrl(baseUrlWWW());
        }
        if (mCacheDirectory == null) {
            throw new NullPointerException("Missing cacheDirectory");
        }
        nativeSetCacheDirectory(mCacheDirectory);
        nativeSetFilesDirectory(mFilesDirectory);
        nativeSetPlatformUserAgent(userAgent());
        nativeSetNativeVersion(version());
        if (enableBreakpad()) {
            nativeInitBreakpad(cleanupBreakpadDumps());
        }
        String proxyHost = System.getProperty("http.proxyHost", "");
        long proxyPort = Long.getLong("http.proxyPort", 0L).longValue();
        nativeSetHttpProxy(proxyHost, proxyPort);
        if (mNativeCookiesTmpFile != null) {
            List<String> lines = Utils.readTextFile(mNativeCookiesTmpFile.toString());
            if (lines.size() > 0) {
                Log.i(TAG, "Setting NATIVE cookies for domain " + lines.get(0) + " to " + lines.get(1));
                nativeSetCookiesForDomain(lines.get(0), lines.get(1));
            }
        }
        nativeInitFastLog();
    }
}
