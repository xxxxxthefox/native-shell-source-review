package com.mobileapptracker;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.location.Location;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.WindowManager;
import com.facebook.AccessToken;
import com.facebook.appevents.AppEventsConstants;
import java.io.File;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class Parameters {
    private static Parameters b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f764a;
    private String c = null;
    private String d = null;
    private String e = null;
    private String f = null;
    private String g = null;
    private String h = null;
    private String i = null;
    private String j = null;
    private String k = null;
    private String l = null;
    private String m = null;
    private String n = null;
    private String o = null;
    private String p = null;
    private String q = null;
    private String r = null;
    private String s = null;
    private String t = null;
    private String u = null;
    private String v = null;
    private String w = null;
    private String x = null;
    private String y = null;
    private String z = null;
    private String A = null;
    private String B = null;
    private String C = null;
    private String D = null;
    private String E = null;
    private String F = null;
    private String G = null;
    private String H = null;
    private String I = null;
    private String J = null;
    private String K = null;
    private String L = null;
    private String M = null;
    private String N = null;
    private String O = null;
    private String P = null;
    private String Q = null;
    private String R = null;
    private String S = null;
    private Location T = null;
    private String U = null;
    private String V = null;
    private String W = null;
    private String X = null;
    private String Y = null;
    private String Z = null;
    private String aa = null;
    private String ab = null;
    private String ac = null;
    private String ad = null;
    private String ae = null;
    private String af = null;
    private String ag = null;
    private String ah = null;
    private String ai = null;
    private String aj = null;
    private String ak = null;
    private String al = null;
    private String am = null;
    private String an = null;
    private String ao = null;
    private String ap = null;
    private String aq = null;
    private String ar = null;
    private String as = null;
    private String at = null;
    private String au = null;
    private String av = null;
    private String aw = null;
    private String ax = null;
    private String ay = null;
    private String az = null;
    private String aA = null;
    private String aB = null;
    private String aC = null;
    private String aD = null;
    private String aE = null;
    private String aF = null;
    private String aG = null;
    private String aH = null;

    private synchronized String a(String str, String str2) {
        return this.f764a.getSharedPreferences(str, 0).getString(str2, "");
    }

    private synchronized void a(String str, String str2, String str3) {
        this.f764a.getSharedPreferences(str, 0).edit().putString(str2, str3).commit();
    }

    private synchronized boolean a(Context context, String str) {
        boolean z;
        int width;
        int height;
        try {
            setAdvertiserId(str.trim());
            setCurrencyCode("USD");
            new Handler(Looper.getMainLooper()).post(new bt(this, this.f764a));
            String packageName = this.f764a.getPackageName();
            setPackageName(packageName);
            PackageManager packageManager = this.f764a.getPackageManager();
            try {
                setAppName(packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
                setInstallDate(Long.toString(new Date(new File(packageManager.getApplicationInfo(packageName, 0).sourceDir).lastModified()).getTime() / 1000));
            } catch (PackageManager.NameNotFoundException e) {
            }
            try {
                setAppVersion(Integer.toString(packageManager.getPackageInfo(packageName, 0).versionCode));
            } catch (PackageManager.NameNotFoundException e2) {
                setAppVersion(AppEventsConstants.EVENT_PARAM_VALUE_NO);
            }
            setInstaller(packageManager.getInstallerPackageName(packageName));
            setDeviceModel(Build.MODEL);
            setDeviceBrand(Build.MANUFACTURER);
            setDeviceCpuType(System.getProperty("os.arch"));
            setOsVersion(Build.VERSION.RELEASE);
            setScreenDensity(Float.toString(context.getResources().getDisplayMetrics().density));
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (Build.VERSION.SDK_INT >= 13) {
                Point point = new Point();
                windowManager.getDefaultDisplay().getSize(point);
                width = point.x;
                height = point.y;
            } else {
                width = windowManager.getDefaultDisplay().getWidth();
                height = windowManager.getDefaultDisplay().getHeight();
            }
            setScreenWidth(Integer.toString(width));
            setScreenHeight(Integer.toString(height));
            if (((ConnectivityManager) this.f764a.getSystemService("connectivity")).getNetworkInfo(1).isConnected()) {
                setConnectionType("WIFI");
            } else {
                setConnectionType("mobile");
            }
            setLanguage(Locale.getDefault().getDisplayLanguage(Locale.US));
            TelephonyManager telephonyManager = (TelephonyManager) this.f764a.getSystemService("phone");
            if (telephonyManager != null) {
                if (telephonyManager.getNetworkCountryIso() != null) {
                    setCountryCode(telephonyManager.getNetworkCountryIso());
                }
                setDeviceCarrier(telephonyManager.getNetworkOperatorName());
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null) {
                    try {
                        String strSubstring = networkOperator.substring(0, 3);
                        String strSubstring2 = networkOperator.substring(3);
                        setMCC(strSubstring);
                        setMNC(strSubstring2);
                    } catch (IndexOutOfBoundsException e3) {
                    }
                }
            } else {
                setCountryCode(Locale.getDefault().getCountry());
            }
            String matId = getMatId();
            if (matId == null || matId.length() == 0) {
                setMatId(UUID.randomUUID().toString());
            }
            z = true;
        } catch (Exception e4) {
            Log.d("MobileAppTracker", "MobileAppTracker initialization failed");
            e4.printStackTrace();
            z = false;
        }
        return z;
    }

    public static Parameters getInstance() {
        return b;
    }

    public static void init(Context context, String advertiserId, String str) {
        if (b == null) {
            Parameters parameters = new Parameters();
            b = parameters;
            parameters.f764a = context;
            b.a(context, advertiserId);
        }
    }

    public void clear() {
        b = null;
    }

    public synchronized String getAction() {
        return this.c;
    }

    public synchronized String getAdvertiserId() {
        return this.d;
    }

    public synchronized String getAdvertiserSubAd() {
        return this.av;
    }

    public synchronized String getAdvertiserSubAdgroup() {
        return this.au;
    }

    public synchronized String getAdvertiserSubCampaign() {
        return this.at;
    }

    public synchronized String getAdvertiserSubKeyword() {
        return this.aw;
    }

    public synchronized String getAdvertiserSubPublisher() {
        return this.ar;
    }

    public synchronized String getAdvertiserSubSite() {
        return this.as;
    }

    public synchronized String getAge() {
        return this.e;
    }

    public synchronized String getAllowDuplicates() {
        return this.f;
    }

    public synchronized String getAltitude() {
        return this.g;
    }

    public synchronized String getAndroidId() {
        return this.h;
    }

    public synchronized String getAppAdTrackingEnabled() {
        return this.i;
    }

    public synchronized String getAppName() {
        return this.j;
    }

    public synchronized String getAppVersion() {
        return this.k;
    }

    public synchronized String getConnectionType() {
        return this.l;
    }

    public synchronized String getCountryCode() {
        return this.m;
    }

    public synchronized String getCurrencyCode() {
        return this.n;
    }

    public synchronized String getDeviceBrand() {
        return this.o;
    }

    public synchronized String getDeviceCarrier() {
        return this.p;
    }

    public synchronized String getDeviceCpuSubtype() {
        return this.r;
    }

    public synchronized String getDeviceCpuType() {
        return this.q;
    }

    public synchronized String getDeviceId() {
        return this.s;
    }

    public synchronized String getDeviceModel() {
        return this.t;
    }

    public synchronized String getEventAttribute1() {
        return this.u;
    }

    public synchronized String getEventAttribute2() {
        return this.v;
    }

    public synchronized String getEventAttribute3() {
        return this.w;
    }

    public synchronized String getEventAttribute4() {
        return this.x;
    }

    public synchronized String getEventAttribute5() {
        return this.y;
    }

    public synchronized String getEventContentId() {
        return this.z;
    }

    public synchronized String getEventContentType() {
        return this.A;
    }

    public synchronized String getEventDate1() {
        return this.B;
    }

    public synchronized String getEventDate2() {
        return this.C;
    }

    public synchronized String getEventId() {
        return this.D;
    }

    public synchronized String getEventLevel() {
        return this.E;
    }

    public synchronized String getEventName() {
        return this.F;
    }

    public synchronized String getEventQuantity() {
        return this.G;
    }

    public synchronized String getEventRating() {
        return this.H;
    }

    public synchronized String getEventSearchString() {
        return this.I;
    }

    public synchronized String getExistingUser() {
        return this.J;
    }

    public synchronized String getFacebookUserId() {
        return this.K;
    }

    public synchronized String getGender() {
        return this.L;
    }

    public synchronized String getGoogleAdTrackingLimited() {
        return this.N;
    }

    public synchronized String getGoogleAdvertisingId() {
        return this.M;
    }

    public synchronized String getGoogleUserId() {
        return this.O;
    }

    public synchronized String getInstallDate() {
        return this.P;
    }

    public synchronized String getInstallLogId() {
        return a("mat_log_id_install", "logId");
    }

    public synchronized String getInstallReferrer() {
        return a("mat_referrer", "referrer");
    }

    public synchronized String getInstaller() {
        return this.Q;
    }

    public synchronized String getIsPayingUser() {
        return a("mat_is_paying_user", "mat_is_paying_user");
    }

    public synchronized String getLanguage() {
        return this.R;
    }

    public synchronized String getLastOpenLogId() {
        return a("mat_log_id_last_open", "logId");
    }

    public synchronized String getLatitude() {
        return this.S;
    }

    public synchronized Location getLocation() {
        return this.T;
    }

    public synchronized String getLongitude() {
        return this.U;
    }

    public synchronized String getMCC() {
        return this.W;
    }

    public synchronized String getMNC() {
        return this.X;
    }

    public synchronized String getMacAddress() {
        return this.V;
    }

    public synchronized String getMatId() {
        return a("mat_id", "mat_id");
    }

    public synchronized String getOfferId() {
        return this.ao;
    }

    public synchronized String getOpenLogId() {
        return a("mat_log_id_open", "logId");
    }

    public synchronized String getOsVersion() {
        return this.Y;
    }

    public synchronized String getPackageName() {
        return this.Z;
    }

    public synchronized String getPluginName() {
        return this.aa;
    }

    public synchronized String getPublisherId() {
        return this.ap;
    }

    public synchronized String getPublisherReferenceId() {
        return this.aq;
    }

    public synchronized String getPublisherSub1() {
        return this.aD;
    }

    public synchronized String getPublisherSub2() {
        return this.aE;
    }

    public synchronized String getPublisherSub3() {
        return this.aF;
    }

    public synchronized String getPublisherSub4() {
        return this.aG;
    }

    public synchronized String getPublisherSub5() {
        return this.aH;
    }

    public synchronized String getPublisherSubAd() {
        return this.aB;
    }

    public synchronized String getPublisherSubAdgroup() {
        return this.aA;
    }

    public synchronized String getPublisherSubCampaign() {
        return this.az;
    }

    public synchronized String getPublisherSubKeyword() {
        return this.aC;
    }

    public synchronized String getPublisherSubPublisher() {
        return this.ax;
    }

    public synchronized String getPublisherSubSite() {
        return this.ay;
    }

    public synchronized String getPurchaseStatus() {
        return this.ab;
    }

    public synchronized String getRefId() {
        return this.ae;
    }

    public synchronized String getReferralSource() {
        return this.ac;
    }

    public synchronized String getReferralUrl() {
        return this.ad;
    }

    public synchronized String getRevenue() {
        return this.af;
    }

    public synchronized String getScreenDensity() {
        return this.ag;
    }

    public synchronized String getScreenHeight() {
        return this.ah;
    }

    public synchronized String getScreenWidth() {
        return this.ai;
    }

    public synchronized String getSdkVersion() {
        return "3.3.2";
    }

    public synchronized String getSiteId() {
        return this.aj;
    }

    public synchronized String getTRUSTeId() {
        return this.al;
    }

    public synchronized String getTrackingId() {
        return this.ak;
    }

    public synchronized String getTwitterUserId() {
        return this.am;
    }

    public synchronized String getUpdateLogId() {
        return a("mat_log_id_update", "logId");
    }

    public synchronized String getUserAgent() {
        return this.an;
    }

    public synchronized String getUserEmail() {
        return a("mat_user_ids", "user_email");
    }

    public synchronized String getUserId() {
        return a("mat_user_ids", AccessToken.USER_ID_KEY);
    }

    public synchronized String getUserName() {
        return a("mat_user_ids", "user_name");
    }

    public synchronized void resetAfterRequest() {
        setEventId(null);
        setEventName(null);
        setRevenue(null);
        setCurrencyCode("USD");
        setRefId(null);
        setEventContentType(null);
        setEventContentId(null);
        setEventLevel(null);
        setEventQuantity(null);
        setEventSearchString(null);
        setEventRating(null);
        setEventDate1(null);
        setEventDate2(null);
        setEventAttribute1(null);
        setEventAttribute2(null);
        setEventAttribute3(null);
        setEventAttribute4(null);
        setEventAttribute5(null);
        setPublisherId(null);
        setOfferId(null);
        setPublisherReferenceId(null);
        setPublisherSub1(null);
        setPublisherSub2(null);
        setPublisherSub3(null);
        setPublisherSub4(null);
        setPublisherSub5(null);
        setPublisherSubAd(null);
        setPublisherSubAdgroup(null);
        setPublisherSubCampaign(null);
        setPublisherSubKeyword(null);
        setPublisherSubPublisher(null);
        setPublisherSubSite(null);
        setAdvertiserSubAd(null);
        setAdvertiserSubAdgroup(null);
        setAdvertiserSubCampaign(null);
        setAdvertiserSubKeyword(null);
        setAdvertiserSubPublisher(null);
        setAdvertiserSubSite(null);
    }

    public synchronized void setAction(String action) {
        this.c = action;
    }

    public synchronized void setAdvertiserId(String advertiserId) {
        this.d = advertiserId;
    }

    public synchronized void setAdvertiserSubAd(String subAd) {
        this.av = subAd;
    }

    public synchronized void setAdvertiserSubAdgroup(String subAdgroup) {
        this.au = subAdgroup;
    }

    public synchronized void setAdvertiserSubCampaign(String subCampaign) {
        this.at = subCampaign;
    }

    public synchronized void setAdvertiserSubKeyword(String subKeyword) {
        this.aw = subKeyword;
    }

    public synchronized void setAdvertiserSubPublisher(String subPublisher) {
        this.ar = subPublisher;
    }

    public synchronized void setAdvertiserSubSite(String subSite) {
        this.as = subSite;
    }

    public synchronized void setAge(String age) {
        this.e = age;
    }

    public synchronized void setAllowDuplicates(String allowDuplicates) {
        this.f = allowDuplicates;
    }

    public synchronized void setAltitude(String altitude) {
        this.g = altitude;
    }

    public synchronized void setAndroidId(String androidId) {
        this.h = androidId;
    }

    public synchronized void setAppAdTrackingEnabled(String adTrackingEnabled) {
        this.i = adTrackingEnabled;
    }

    public synchronized void setAppName(String app_name) {
        this.j = app_name;
    }

    public synchronized void setAppVersion(String appVersion) {
        this.k = appVersion;
    }

    public synchronized void setConnectionType(String connection_type) {
        this.l = connection_type;
    }

    public synchronized void setCountryCode(String countryCode) {
        this.m = countryCode;
    }

    public synchronized void setCurrencyCode(String currencyCode) {
        this.n = currencyCode;
    }

    public synchronized void setDeviceBrand(String deviceBrand) {
        this.o = deviceBrand;
    }

    public synchronized void setDeviceCarrier(String carrier) {
        this.p = carrier;
    }

    public synchronized void setDeviceCpuSubtype(String cpuType) {
        this.r = cpuType;
    }

    public synchronized void setDeviceCpuType(String cpuType) {
        this.q = cpuType;
    }

    public synchronized void setDeviceId(String deviceId) {
        this.s = deviceId;
    }

    public synchronized void setDeviceModel(String model) {
        this.t = model;
    }

    public synchronized void setEventAttribute1(String value) {
        this.u = value;
    }

    public synchronized void setEventAttribute2(String value) {
        this.v = value;
    }

    public synchronized void setEventAttribute3(String value) {
        this.w = value;
    }

    public synchronized void setEventAttribute4(String value) {
        this.x = value;
    }

    public synchronized void setEventAttribute5(String value) {
        this.y = value;
    }

    public synchronized void setEventContentId(String contentId) {
        this.z = contentId;
    }

    public synchronized void setEventContentType(String contentType) {
        this.A = contentType;
    }

    public synchronized void setEventDate1(String date) {
        this.B = date;
    }

    public synchronized void setEventDate2(String date) {
        this.C = date;
    }

    public synchronized void setEventId(String eventId) {
        this.D = eventId;
    }

    public synchronized void setEventLevel(String level) {
        this.E = level;
    }

    public synchronized void setEventName(String eventName) {
        this.F = eventName;
    }

    public synchronized void setEventQuantity(String quantity) {
        this.G = quantity;
    }

    public synchronized void setEventRating(String rating) {
        this.H = rating;
    }

    public synchronized void setEventSearchString(String searchString) {
        this.I = searchString;
    }

    public synchronized void setExistingUser(String existingUser) {
        this.J = existingUser;
    }

    public synchronized void setFacebookUserId(String fb_user_id) {
        this.K = fb_user_id;
    }

    public synchronized void setGender(String gender) {
        this.L = gender;
    }

    public synchronized void setGoogleAdTrackingLimited(String limited) {
        this.N = limited;
    }

    public synchronized void setGoogleAdvertisingId(String adId) {
        this.M = adId;
    }

    public synchronized void setGoogleUserId(String google_user_id) {
        this.O = google_user_id;
    }

    public synchronized void setInstallDate(String installDate) {
        this.P = installDate;
    }

    public synchronized void setInstallReferrer(String installReferrer) {
        a("mat_referrer", "referrer", installReferrer);
    }

    public synchronized void setInstaller(String installer) {
        this.Q = installer;
    }

    public synchronized void setIsPayingUser(String isPayingUser) {
        a("mat_is_paying_user", "mat_is_paying_user", isPayingUser);
    }

    public synchronized void setLanguage(String language) {
        this.R = language;
    }

    public synchronized void setLastOpenLogId(String logId) {
        a("mat_log_id_last_open", "logId", logId);
    }

    public synchronized void setLatitude(String latitude) {
        this.S = latitude;
    }

    public synchronized void setLocation(Location location) {
        this.T = location;
    }

    public synchronized void setLongitude(String longitude) {
        this.U = longitude;
    }

    public synchronized void setMCC(String mcc) {
        this.W = mcc;
    }

    public synchronized void setMNC(String mnc) {
        this.X = mnc;
    }

    public synchronized void setMacAddress(String mac_address) {
        this.V = mac_address;
    }

    public synchronized void setMatId(String matId) {
        a("mat_id", "mat_id", matId);
    }

    public synchronized void setOfferId(String offerId) {
        this.ao = offerId;
    }

    public synchronized void setOpenLogId(String logId) {
        a("mat_log_id_open", "logId", logId);
    }

    public synchronized void setOsVersion(String osVersion) {
        this.Y = osVersion;
    }

    public synchronized void setPackageName(String packageName) {
        this.Z = packageName;
    }

    public synchronized void setPluginName(String str) {
        this.aa = null;
    }

    public synchronized void setPublisherId(String publisherId) {
        this.ap = publisherId;
    }

    public synchronized void setPublisherReferenceId(String publisherRefId) {
        this.aq = publisherRefId;
    }

    public synchronized void setPublisherSub1(String sub1) {
        this.aD = sub1;
    }

    public synchronized void setPublisherSub2(String sub2) {
        this.aE = sub2;
    }

    public synchronized void setPublisherSub3(String sub3) {
        this.aF = sub3;
    }

    public synchronized void setPublisherSub4(String sub4) {
        this.aG = sub4;
    }

    public synchronized void setPublisherSub5(String sub5) {
        this.aH = sub5;
    }

    public synchronized void setPublisherSubAd(String subAd) {
        this.aB = subAd;
    }

    public synchronized void setPublisherSubAdgroup(String subAdgroup) {
        this.aA = subAdgroup;
    }

    public synchronized void setPublisherSubCampaign(String subCampaign) {
        this.az = subCampaign;
    }

    public synchronized void setPublisherSubKeyword(String subKeyword) {
        this.aC = subKeyword;
    }

    public synchronized void setPublisherSubPublisher(String subPublisher) {
        this.ax = subPublisher;
    }

    public synchronized void setPublisherSubSite(String subSite) {
        this.ay = subSite;
    }

    public synchronized void setPurchaseStatus(String purchaseStatus) {
        this.ab = purchaseStatus;
    }

    public synchronized void setRefId(String refId) {
        this.ae = refId;
    }

    public synchronized void setReferralSource(String referralPackage) {
        this.ac = referralPackage;
    }

    public synchronized void setReferralUrl(String referralUrl) {
        this.ad = referralUrl;
    }

    public synchronized void setRevenue(String revenue) {
        this.af = revenue;
    }

    public synchronized void setScreenDensity(String density) {
        this.ag = density;
    }

    public synchronized void setScreenHeight(String screenheight) {
        this.ah = screenheight;
    }

    public synchronized void setScreenWidth(String screenwidth) {
        this.ai = screenwidth;
    }

    public synchronized void setSiteId(String siteId) {
        this.aj = siteId;
    }

    public synchronized void setTRUSTeId(String tpid) {
        this.al = tpid;
    }

    public synchronized void setTrackingId(String trackingId) {
        this.ak = trackingId;
    }

    public synchronized void setTwitterUserId(String twitter_user_id) {
        this.am = twitter_user_id;
    }

    public synchronized void setUserEmail(String user_email) {
        a("mat_user_ids", "user_email", user_email);
    }

    public synchronized void setUserId(String user_id) {
        a("mat_user_ids", AccessToken.USER_ID_KEY, user_id);
    }

    public synchronized void setUserName(String user_name) {
        a("mat_user_ids", "user_name", user_name);
    }
}
