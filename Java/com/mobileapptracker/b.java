package com.mobileapptracker;

import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Parameters f792a;

    public static synchronized String a() {
        StringBuilder sb;
        f792a = Parameters.getInstance();
        sb = new StringBuilder();
        sb.append("connection_type=" + f792a.getConnectionType());
        a(sb, "age", f792a.getAge());
        a(sb, "altitude", f792a.getAltitude());
        a(sb, "android_id", f792a.getAndroidId());
        a(sb, "app_ad_tracking", f792a.getAppAdTrackingEnabled());
        a(sb, NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, f792a.getAppName());
        a(sb, "app_version", f792a.getAppVersion());
        a(sb, "country_code", f792a.getCountryCode());
        a(sb, "currency_code", f792a.getCurrencyCode());
        a(sb, "device_brand", f792a.getDeviceBrand());
        a(sb, "device_carrier", f792a.getDeviceCarrier());
        a(sb, "device_cpu_type", f792a.getDeviceCpuType());
        a(sb, "device_cpu_subtype", f792a.getDeviceCpuSubtype());
        a(sb, "device_model", f792a.getDeviceModel());
        a(sb, "device_id", f792a.getDeviceId());
        a(sb, "attribute_sub1", f792a.getEventAttribute1());
        a(sb, "attribute_sub2", f792a.getEventAttribute2());
        a(sb, "attribute_sub3", f792a.getEventAttribute3());
        a(sb, "attribute_sub4", f792a.getEventAttribute4());
        a(sb, "attribute_sub5", f792a.getEventAttribute5());
        a(sb, "content_id", f792a.getEventContentId());
        a(sb, "content_type", f792a.getEventContentType());
        a(sb, "date1", f792a.getEventDate1());
        a(sb, "date2", f792a.getEventDate2());
        a(sb, "level", f792a.getEventLevel());
        a(sb, "quantity", f792a.getEventQuantity());
        a(sb, "rating", f792a.getEventRating());
        a(sb, "search_string", f792a.getEventSearchString());
        a(sb, "existing_user", f792a.getExistingUser());
        a(sb, "facebook_user_id", f792a.getFacebookUserId());
        a(sb, "gender", f792a.getGender());
        a(sb, "google_aid", f792a.getGoogleAdvertisingId());
        a(sb, "google_ad_tracking_disabled", f792a.getGoogleAdTrackingLimited());
        a(sb, "google_user_id", f792a.getGoogleUserId());
        a(sb, "insdate", f792a.getInstallDate());
        a(sb, "installer", f792a.getInstaller());
        a(sb, "install_log_id", f792a.getInstallLogId());
        a(sb, "install_referrer", f792a.getInstallReferrer());
        a(sb, "is_paying_user", f792a.getIsPayingUser());
        a(sb, "language", f792a.getLanguage());
        a(sb, "last_open_log_id", f792a.getLastOpenLogId());
        a(sb, "latitude", f792a.getLatitude());
        a(sb, "longitude", f792a.getLongitude());
        a(sb, "mac_address", f792a.getMacAddress());
        a(sb, "mat_id", f792a.getMatId());
        a(sb, "mobile_country_code", f792a.getMCC());
        a(sb, "mobile_network_code", f792a.getMNC());
        a(sb, "open_log_id", f792a.getOpenLogId());
        a(sb, "os_version", f792a.getOsVersion());
        a(sb, "sdk_plugin", f792a.getPluginName());
        a(sb, "android_purchase_status", f792a.getPurchaseStatus());
        a(sb, "advertiser_ref_id", f792a.getRefId());
        a(sb, "revenue", f792a.getRevenue());
        a(sb, "screen_density", f792a.getScreenDensity());
        a(sb, "screen_layout_size", f792a.getScreenWidth() + "x" + f792a.getScreenHeight());
        a(sb, "sdk_version", f792a.getSdkVersion());
        a(sb, "truste_tpid", f792a.getTRUSTeId());
        a(sb, "twitter_user_id", f792a.getTwitterUserId());
        a(sb, "update_log_id", f792a.getUpdateLogId());
        a(sb, "conversion_user_agent", f792a.getUserAgent());
        a(sb, "user_email", f792a.getUserEmail());
        a(sb, AccessToken.USER_ID_KEY, f792a.getUserId());
        a(sb, "user_name", f792a.getUserName());
        return sb.toString();
    }

    public static synchronized String a(String str, Encryption encryption) {
        String string;
        StringBuilder sb = new StringBuilder(str);
        Parameters parameters = Parameters.getInstance();
        f792a = parameters;
        if (parameters != null) {
            String googleAdvertisingId = f792a.getGoogleAdvertisingId();
            if (googleAdvertisingId != null && !str.contains("&google_aid=")) {
                a(sb, "google_aid", googleAdvertisingId);
                a(sb, "google_ad_tracking_disabled", f792a.getGoogleAdTrackingLimited());
            }
            String installReferrer = f792a.getInstallReferrer();
            if (installReferrer != null && !str.contains("&install_referrer=")) {
                a(sb, "install_referrer", installReferrer);
            }
        }
        if (!str.contains("&system_date=")) {
            a(sb, "system_date", Long.toString(new Date().getTime() / 1000));
        }
        string = sb.toString();
        try {
            string = Encryption.bytesToHex(encryption.encrypt(string));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return string;
    }

    public static String a(boolean z, boolean z2, boolean z3) {
        f792a = Parameters.getInstance();
        StringBuilder sbAppend = new StringBuilder("https://").append(f792a.getAdvertiserId()).append(".");
        if (z) {
            sbAppend.append("debug.engine.mobileapptracking.com");
        } else {
            sbAppend.append("engine.mobileapptracking.com");
        }
        sbAppend.append("/serve?ver=").append(f792a.getSdkVersion());
        sbAppend.append("&transaction_id=").append(UUID.randomUUID().toString());
        a(sbAppend, "sdk", "android");
        a(sbAppend, NativeProtocol.WEB_DIALOG_ACTION, f792a.getAction());
        a(sbAppend, "advertiser_id", f792a.getAdvertiserId());
        a(sbAppend, "site_event_id", f792a.getEventId());
        a(sbAppend, "site_event_name", f792a.getEventName());
        a(sbAppend, "package_name", f792a.getPackageName());
        a(sbAppend, "referral_source", f792a.getReferralSource());
        a(sbAppend, "referral_url", f792a.getReferralUrl());
        a(sbAppend, "site_id", f792a.getSiteId());
        a(sbAppend, "tracking_id", f792a.getTrackingId());
        if (z2) {
            sbAppend.append("&attr_set=1");
        }
        a(sbAppend, "publisher_id", f792a.getPublisherId());
        a(sbAppend, "offer_id", f792a.getOfferId());
        a(sbAppend, "publisher_ref_id", f792a.getPublisherReferenceId());
        a(sbAppend, "publisher_sub_publisher", f792a.getPublisherSubPublisher());
        a(sbAppend, "publisher_sub_site", f792a.getPublisherSubSite());
        a(sbAppend, "publisher_sub_campaign", f792a.getPublisherSubCampaign());
        a(sbAppend, "publisher_sub_adgroup", f792a.getPublisherSubAdgroup());
        a(sbAppend, "publisher_sub_ad", f792a.getPublisherSubAd());
        a(sbAppend, "publisher_sub_keyword", f792a.getPublisherSubKeyword());
        a(sbAppend, "advertiser_sub_publisher", f792a.getAdvertiserSubPublisher());
        a(sbAppend, "advertiser_sub_site", f792a.getAdvertiserSubSite());
        a(sbAppend, "advertiser_sub_campaign", f792a.getAdvertiserSubCampaign());
        a(sbAppend, "advertiser_sub_adgroup", f792a.getAdvertiserSubAdgroup());
        a(sbAppend, "advertiser_sub_ad", f792a.getAdvertiserSubAd());
        a(sbAppend, "advertiser_sub_keyword", f792a.getAdvertiserSubKeyword());
        a(sbAppend, "publisher_sub1", f792a.getPublisherSub1());
        a(sbAppend, "publisher_sub2", f792a.getPublisherSub2());
        a(sbAppend, "publisher_sub3", f792a.getPublisherSub3());
        a(sbAppend, "publisher_sub4", f792a.getPublisherSub4());
        a(sbAppend, "publisher_sub5", f792a.getPublisherSub5());
        String allowDuplicates = f792a.getAllowDuplicates();
        if (allowDuplicates != null && Integer.parseInt(allowDuplicates) == 1) {
            sbAppend.append("&skip_dup=1");
        }
        if (z) {
            sbAppend.append("&debug=1");
        }
        if (z3) {
            sbAppend.append("&post_conversion=1");
        }
        return sbAppend.toString();
    }

    public static synchronized JSONObject a(JSONArray jSONArray, String str, String str2) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        if (jSONArray != null) {
            try {
                jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_DATA, jSONArray);
            } catch (JSONException e) {
                Log.d("MobileAppTracker", "Could not build JSON for event items or verification values");
                e.printStackTrace();
            }
        }
        if (str != null) {
            jSONObject.put("store_iap_data", str);
        }
        if (str2 != null) {
            jSONObject.put("store_iap_signature", str2);
        }
        return jSONObject;
    }

    private static synchronized void a(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            if (!str2.equals("")) {
                try {
                    sb.append("&" + str + "=" + URLEncoder.encode(str2, "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    Log.w("MobileAppTracker", "failed encoding value " + str2 + " for key " + str);
                    e.printStackTrace();
                }
            }
        }
    }
}
