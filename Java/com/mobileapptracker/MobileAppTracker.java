package com.mobileapptracker;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.facebook.GraphResponse;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.ServerProtocol;
import com.mobileapptracker.MATEventQueue.Add;
import com.mobileapptracker.MATEventQueue.Dump;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MobileAppTracker {
    public static final int GENDER_FEMALE = 1;
    public static final int GENDER_MALE = 0;
    private static volatile MobileAppTracker g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f763a = "heF9BATUfWuISyO8";
    private c b;
    private Encryption c;
    private boolean d;
    private boolean e;
    protected MATEventQueue eventQueue;
    private ExecutorService f;
    protected boolean initialized;
    protected boolean isRegistered;
    protected Context mContext;
    protected MATTestRequest matRequest;
    protected MATResponse matResponse;
    protected BroadcastReceiver networkStateReceiver;
    protected Parameters params;
    protected ExecutorService pubQueue;

    protected MobileAppTracker() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 A[Catch: all -> 0x00b0, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x001a, B:11:0x0022, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:37:0x00bb, B:22:0x0058, B:24:0x0067, B:25:0x0071, B:27:0x0095, B:28:0x009a, B:30:0x00a4, B:31:0x00a9, B:20:0x0044, B:21:0x004b, B:36:0x00b3, B:38:0x00c3, B:40:0x00c7, B:41:0x00d7), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[Catch: all -> 0x00b0, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x001a, B:11:0x0022, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:37:0x00bb, B:22:0x0058, B:24:0x0067, B:25:0x0071, B:27:0x0095, B:28:0x009a, B:30:0x00a4, B:31:0x00a9, B:20:0x0044, B:21:0x004b, B:36:0x00b3, B:38:0x00c3, B:40:0x00c7, B:41:0x00d7), top: B:43:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[Catch: all -> 0x00b0, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x001a, B:11:0x0022, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:37:0x00bb, B:22:0x0058, B:24:0x0067, B:25:0x0071, B:27:0x0095, B:28:0x009a, B:30:0x00a4, B:31:0x00a9, B:20:0x0044, B:21:0x004b, B:36:0x00b3, B:38:0x00c3, B:40:0x00c7, B:41:0x00d7), top: B:43:0x0001 }] */
    public synchronized void a(Object obj, JSONArray jSONArray, double d, String str, String str2, String str3, String str4, boolean z) {
        String strA;
        String strA2;
        JSONObject jSONObjectA;
        if (this.initialized) {
            dumpQueue();
            this.params.setAction("conversion");
            Date date = new Date();
            if (obj instanceof String) {
                if (!obj.equals("close")) {
                    if (obj.equals("open") || obj.equals("install") || obj.equals("update") || obj.equals("session")) {
                        if (z) {
                            this.params.setAction("install");
                        } else {
                            this.params.setAction("session");
                        }
                        date = new Date(date.getTime() + 5000);
                    } else {
                        this.params.setEventName((String) obj);
                    }
                    this.params.setRevenue(Double.toString(d));
                    if (d > 0.0d) {
                        this.params.setIsPayingUser(Integer.toString(1));
                    }
                    this.params.setCurrencyCode(str);
                    this.params.setRefId(str2);
                    strA = b.a(this.d, this.e, z);
                    strA2 = b.a();
                    jSONObjectA = b.a(jSONArray, str3, str4);
                    if (this.matRequest != null) {
                        this.matRequest.constructedRequest(strA, strA2, jSONObjectA);
                    }
                    addEventToQueue(strA, strA2, jSONObjectA, date);
                    dumpQueue();
                    if (this.matResponse != null) {
                        this.matResponse.enqueuedActionWithRefId(str2);
                    }
                    this.params.resetAfterRequest();
                }
            } else if (obj instanceof Integer) {
                this.params.setEventId(Integer.toString(((Integer) obj).intValue()));
                this.params.setRevenue(Double.toString(d));
                if (d > 0.0d) {
                    this.params.setIsPayingUser(Integer.toString(1));
                }
                this.params.setCurrencyCode(str);
                this.params.setRefId(str2);
                strA = b.a(this.d, this.e, z);
                strA2 = b.a();
                jSONObjectA = b.a(jSONArray, str3, str4);
                if (this.matRequest != null) {
                    this.matRequest.constructedRequest(strA, strA2, jSONObjectA);
                }
                addEventToQueue(strA, strA2, jSONObjectA, date);
                dumpQueue();
                if (this.matResponse != null) {
                    this.matResponse.enqueuedActionWithRefId(str2);
                }
                this.params.resetAfterRequest();
            } else {
                Log.d("MobileAppTracker", "Received invalid event name or id value, not measuring event");
            }
        }
    }

    private void c() {
        Date date = null;
        while (this.params == null) {
            if (date == null) {
                date = new Date(new Date().getTime() + 1000);
            }
            if (date.before(new Date())) {
                Log.w("MobileAppTracker", "after waiting 1 s, params is still null -- will probably lead to NullPointerException");
                return;
            }
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
            }
        }
    }

    public static synchronized MobileAppTracker getInstance() {
        return g;
    }

    public static void init(Context context, String advertiserId, String conversionKey) {
        MobileAppTracker mobileAppTracker = new MobileAppTracker();
        g = mobileAppTracker;
        mobileAppTracker.mContext = context.getApplicationContext();
        g.pubQueue = Executors.newSingleThreadExecutor();
        g.pubQueue.execute(new d(advertiserId, conversionKey));
    }

    public static boolean isOnline(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    final void a() {
        a("install", (JSONArray) null, 0.0d, (String) null, (String) null, (String) null, (String) null, true);
    }

    protected void addEventToQueue(String link, String data, JSONObject postBody, Date runDate) {
        ExecutorService executorService = this.f;
        MATEventQueue mATEventQueue = this.eventQueue;
        mATEventQueue.getClass();
        executorService.execute(mATEventQueue.new Add(link, data, postBody, runDate));
    }

    protected void dumpQueue() {
        if (isOnline(this.mContext)) {
            ExecutorService executorService = this.f;
            MATEventQueue mATEventQueue = this.eventQueue;
            mATEventQueue.getClass();
            executorService.execute(mATEventQueue.new Dump());
        }
    }

    public String getAction() {
        c();
        return this.params.getAction();
    }

    public String getAdvertiserId() {
        c();
        return this.params.getAdvertiserId();
    }

    public int getAge() {
        c();
        return Integer.parseInt(this.params.getAge());
    }

    public double getAltitude() {
        c();
        return Double.parseDouble(this.params.getAltitude());
    }

    public boolean getAppAdTrackingEnabled() {
        c();
        return Integer.parseInt(this.params.getAppAdTrackingEnabled()) == 1;
    }

    public String getAppName() {
        c();
        return this.params.getAppName();
    }

    public int getAppVersion() {
        c();
        return Integer.parseInt(this.params.getAppVersion());
    }

    public String getConnectionType() {
        c();
        return this.params.getConnectionType();
    }

    public String getCountryCode() {
        c();
        return this.params.getCountryCode();
    }

    public String getCurrencyCode() {
        c();
        return this.params.getCurrencyCode();
    }

    public String getDeviceBrand() {
        c();
        return this.params.getDeviceBrand();
    }

    public String getDeviceCarrier() {
        c();
        return this.params.getDeviceCarrier();
    }

    public String getDeviceModel() {
        c();
        return this.params.getDeviceModel();
    }

    public String getEventAttribute1() {
        c();
        return this.params.getEventAttribute1();
    }

    public String getEventAttribute2() {
        c();
        return this.params.getEventAttribute2();
    }

    public String getEventAttribute3() {
        c();
        return this.params.getEventAttribute3();
    }

    public String getEventAttribute4() {
        c();
        return this.params.getEventAttribute4();
    }

    public String getEventAttribute5() {
        c();
        return this.params.getEventAttribute5();
    }

    public String getEventId() {
        c();
        return this.params.getEventId();
    }

    public String getEventName() {
        c();
        return this.params.getEventName();
    }

    public boolean getExistingUser() {
        c();
        return Integer.parseInt(this.params.getExistingUser()) == 1;
    }

    public String getFacebookUserId() {
        c();
        return this.params.getFacebookUserId();
    }

    public int getGender() {
        c();
        return Integer.parseInt(this.params.getGender());
    }

    public boolean getGoogleAdTrackingLimited() {
        c();
        return Integer.parseInt(this.params.getGoogleAdTrackingLimited()) != 0;
    }

    public String getGoogleAdvertisingId() {
        c();
        return this.params.getGoogleAdvertisingId();
    }

    public String getGoogleUserId() {
        c();
        return this.params.getGoogleUserId();
    }

    public long getInstallDate() {
        c();
        return Long.parseLong(this.params.getInstallDate());
    }

    public String getInstallLogId() {
        c();
        return this.params.getInstallLogId();
    }

    public String getInstallReferrer() {
        c();
        return this.params.getInstallReferrer();
    }

    public boolean getIsPayingUser() {
        c();
        return this.params.getIsPayingUser().equals(AppEventsConstants.EVENT_PARAM_VALUE_YES);
    }

    public String getLanguage() {
        c();
        return this.params.getLanguage();
    }

    public String getLastOpenLogId() {
        c();
        return this.params.getLastOpenLogId();
    }

    public double getLatitude() {
        c();
        return Double.parseDouble(this.params.getLatitude());
    }

    public double getLongitude() {
        c();
        return Double.parseDouble(this.params.getLongitude());
    }

    public String getMCC() {
        c();
        return this.params.getMCC();
    }

    public String getMNC() {
        c();
        return this.params.getMNC();
    }

    public String getMatId() {
        c();
        return this.params.getMatId();
    }

    public String getOpenLogId() {
        c();
        return this.params.getOpenLogId();
    }

    public String getOsVersion() {
        c();
        return this.params.getOsVersion();
    }

    public String getPackageName() {
        c();
        return this.params.getPackageName();
    }

    public String getPluginName() {
        c();
        return this.params.getPluginName();
    }

    public String getRefId() {
        c();
        return this.params.getRefId();
    }

    public String getReferralSource() {
        c();
        return this.params.getReferralSource();
    }

    public String getReferralUrl() {
        c();
        return this.params.getReferralUrl();
    }

    public Double getRevenue() {
        c();
        return Double.valueOf(Double.parseDouble(this.params.getRevenue()));
    }

    public String getSDKVersion() {
        c();
        return this.params.getSdkVersion();
    }

    public String getScreenDensity() {
        c();
        return this.params.getScreenDensity();
    }

    public String getScreenHeight() {
        c();
        return this.params.getScreenHeight();
    }

    public String getScreenWidth() {
        c();
        return this.params.getScreenWidth();
    }

    public String getSiteId() {
        c();
        return this.params.getSiteId();
    }

    public String getTRUSTeId() {
        c();
        return this.params.getTRUSTeId();
    }

    public String getTwitterUserId() {
        c();
        return this.params.getTwitterUserId();
    }

    public String getUpdateLogId() {
        c();
        return this.params.getUpdateLogId();
    }

    public String getUserAgent() {
        c();
        return this.params.getUserAgent();
    }

    public String getUserEmail() {
        c();
        return this.params.getUserEmail();
    }

    public String getUserId() {
        c();
        return this.params.getUserId();
    }

    public String getUserName() {
        c();
        return this.params.getUserName();
    }

    protected void initAll(String advertiserId, String conversionKey) {
        Parameters.init(this.mContext, advertiserId, conversionKey);
        this.params = Parameters.getInstance();
        this.f = Executors.newSingleThreadExecutor();
        this.b = new c();
        this.c = new Encryption(conversionKey.trim(), "heF9BATUfWuISyO8");
        this.initialized = false;
        this.isRegistered = false;
        this.d = false;
        this.e = false;
        this.eventQueue = new MATEventQueue(this.mContext, g);
        dumpQueue();
        this.networkStateReceiver = new o(this);
        if (this.isRegistered) {
            try {
                this.mContext.unregisterReceiver(this.networkStateReceiver);
            } catch (IllegalArgumentException e) {
            }
            this.isRegistered = false;
        }
        this.mContext.registerReceiver(this.networkStateReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.isRegistered = true;
        this.initialized = true;
    }

    protected boolean makeRequest(String link, String data, JSONObject postBody) {
        if (this.d) {
            Log.d("MobileAppTracker", "Sending event to server...");
        }
        JSONObject jSONObjectA = this.b.a(link + "&data=" + b.a(data, this.c), postBody, this.d);
        if (jSONObjectA == null) {
            if (this.matResponse == null) {
                return true;
            }
            this.matResponse.didFailWithError(jSONObjectA);
            return true;
        }
        if (!jSONObjectA.has(GraphResponse.SUCCESS_KEY)) {
            if (this.d) {
                Log.d("MobileAppTracker", "Request failed, event will remain in queue");
            }
            return false;
        }
        if (this.matResponse != null) {
            try {
                if (jSONObjectA.getString(GraphResponse.SUCCESS_KEY).equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE)) {
                    this.matResponse.didSucceedWithData(jSONObjectA);
                } else {
                    this.matResponse.didFailWithError(jSONObjectA);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return false;
            }
        }
        try {
            if (jSONObjectA.getString("site_event_type").equals("open")) {
                String string = jSONObjectA.getString("log_id");
                if (getOpenLogId().equals("")) {
                    this.params.setOpenLogId(string);
                }
                this.params.setLastOpenLogId(string);
            }
        } catch (JSONException e2) {
        }
        if (!this.d) {
            return true;
        }
        Log.d("MobileAppTracker", "Server response: " + jSONObjectA.toString());
        if (jSONObjectA.length() <= 0) {
            return true;
        }
        try {
            if (jSONObjectA.has("log_action") && !jSONObjectA.getString("log_action").equals("null")) {
                JSONObject jSONObject = jSONObjectA.getJSONObject("log_action");
                if (jSONObject.has("conversion")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("conversion");
                    if (jSONObject2.has("status")) {
                        if (jSONObject2.getString("status").equals("rejected")) {
                            Log.d("MobileAppTracker", "Event was rejected by server: status code " + jSONObject2.getString("status_code"));
                        } else {
                            Log.d("MobileAppTracker", "Event was accepted by server");
                        }
                    }
                }
            } else if (jSONObjectA.has("options")) {
                JSONObject jSONObject3 = jSONObjectA.getJSONObject("options");
                if (jSONObject3.has("conversion_status")) {
                    Log.d("MobileAppTracker", "Event was " + jSONObject3.getString("conversion_status") + " by server");
                }
            }
            return true;
        } catch (JSONException e3) {
            Log.d("MobileAppTracker", "Server response status could not be parsed");
            e3.printStackTrace();
            return true;
        }
    }

    public void measureAction(int eventId) {
        this.pubQueue.execute(new bg(this, eventId));
    }

    public void measureAction(int eventId, double revenue, String currency) {
        measureAction(eventId, (List) null, revenue, currency, (String) null, (String) null, (String) null);
    }

    public void measureAction(int eventId, double revenue, String currency, String refId) {
        measureAction(eventId, (List) null, revenue, currency, refId, (String) null, (String) null);
    }

    public void measureAction(int eventId, List list, double revenue, String currency, String refId) {
        measureAction(eventId, list, revenue, currency, refId, (String) null, (String) null);
    }

    public void measureAction(int eventId, List list, double revenue, String currency, String refId, String purchaseData, String purchaseSignature) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= list.size()) {
                    break;
                }
                jSONArray.put(((MATEventItem) list.get(i2)).toJSON());
                i = i2 + 1;
            }
        }
        this.pubQueue.execute(new bq(this, eventId, jSONArray, revenue, currency, refId, purchaseData, purchaseSignature));
    }

    public void measureAction(String eventName) {
        this.pubQueue.execute(new ak(this, eventName));
    }

    public void measureAction(String eventName, double revenue, String currency) {
        measureAction(eventName, (List) null, revenue, currency, (String) null, (String) null, (String) null);
    }

    public void measureAction(String eventName, double revenue, String currency, String refId) {
        measureAction(eventName, (List) null, revenue, currency, refId, (String) null, (String) null);
    }

    public void measureAction(String eventName, List list, double revenue, String currency, String refId) {
        measureAction(eventName, list, revenue, currency, refId, (String) null, (String) null);
    }

    public void measureAction(String eventName, List list, double revenue, String currency, String refId, String purchaseData, String purchaseSignature) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= list.size()) {
                    break;
                }
                jSONArray.put(((MATEventItem) list.get(i2)).toJSON());
                i = i2 + 1;
            }
        }
        this.pubQueue.execute(new av(this, eventName, jSONArray, revenue, currency, refId, purchaseData, purchaseSignature));
    }

    public void measureSession() {
        this.pubQueue.execute(new z(this));
    }

    public void setAdvertiserSubAd(String subAd) {
        this.pubQueue.execute(new br(this, subAd));
    }

    public void setAdvertiserSubAdgroup(String subAdgroup) {
        this.pubQueue.execute(new bs(this, subAdgroup));
    }

    public void setAdvertiserSubCampaign(String subCampaign) {
        this.pubQueue.execute(new e(this, subCampaign));
    }

    public void setAdvertiserSubKeyword(String subKeyword) {
        this.pubQueue.execute(new f(this, subKeyword));
    }

    public void setAdvertiserSubPublisher(String subPublisher) {
        this.pubQueue.execute(new g(this, subPublisher));
    }

    public void setAdvertiserSubSite(String subSite) {
        this.pubQueue.execute(new h(this, subSite));
    }

    public void setAge(int age) {
        this.pubQueue.execute(new i(this, age));
    }

    public void setAllowDuplicates(boolean allow) {
        this.pubQueue.execute(new bo(this, allow));
    }

    public void setAltitude(double altitude) {
        this.pubQueue.execute(new j(this, altitude));
    }

    public void setAndroidId(String androidId) {
        this.pubQueue.execute(new k(this, androidId));
    }

    public void setAppAdTrackingEnabled(boolean adTrackingEnabled) {
        this.pubQueue.execute(new l(this, adTrackingEnabled));
    }

    public void setCurrencyCode(String currency_code) {
        this.pubQueue.execute(new m(this, currency_code));
    }

    public void setDebugMode(boolean debug) {
        this.pubQueue.execute(new bp(this, debug));
    }

    public void setDeviceId(String deviceId) {
        this.pubQueue.execute(new n(this, deviceId));
    }

    public void setEventAttribute1(String value) {
        this.pubQueue.execute(new x(this, value));
    }

    public void setEventAttribute2(String value) {
        this.pubQueue.execute(new y(this, value));
    }

    public void setEventAttribute3(String value) {
        this.pubQueue.execute(new aa(this, value));
    }

    public void setEventAttribute4(String value) {
        this.pubQueue.execute(new ab(this, value));
    }

    public void setEventAttribute5(String value) {
        this.pubQueue.execute(new ac(this, value));
    }

    public void setEventContentId(String contentId) {
        this.pubQueue.execute(new q(this, contentId));
    }

    public void setEventContentType(String contentType) {
        this.pubQueue.execute(new p(this, contentType));
    }

    public void setEventDate1(Date date) {
        this.pubQueue.execute(new v(this, date));
    }

    public void setEventDate2(Date date) {
        this.pubQueue.execute(new w(this, date));
    }

    public void setEventLevel(int level) {
        this.pubQueue.execute(new r(this, level));
    }

    public void setEventQuantity(int quantity) {
        this.pubQueue.execute(new s(this, quantity));
    }

    public void setEventRating(float rating) {
        this.pubQueue.execute(new u(this, rating));
    }

    public void setEventSearchString(String searchString) {
        this.pubQueue.execute(new t(this, searchString));
    }

    public void setExistingUser(boolean existing) {
        this.pubQueue.execute(new ad(this, existing));
    }

    public void setFacebookUserId(String fb_user_id) {
        this.pubQueue.execute(new ae(this, fb_user_id));
    }

    public void setGender(int gender) {
        this.pubQueue.execute(new af(this, gender));
    }

    public void setGoogleAdvertisingId(String adId, boolean isLATEnabled) {
        this.pubQueue.execute(new ag(this, adId, isLATEnabled ? 1 : 0));
    }

    public void setGoogleUserId(String google_user_id) {
        this.pubQueue.execute(new ah(this, google_user_id));
    }

    public void setInstallReferrer(String referrer) {
        this.pubQueue.execute(new ai(this, referrer));
    }

    public void setIsPayingUser(boolean isPayingUser) {
        this.pubQueue.execute(new aj(this, isPayingUser));
    }

    public void setLatitude(double latitude) {
        this.pubQueue.execute(new al(this, latitude));
    }

    public void setLocation(Location location) {
        this.pubQueue.execute(new am(this, location));
    }

    public void setLongitude(double longitude) {
        this.pubQueue.execute(new an(this, longitude));
    }

    public void setMATResponse(MATResponse response) {
        this.matResponse = response;
    }

    public void setMacAddress(String macAddress) {
        this.pubQueue.execute(new ao(this, macAddress));
    }

    public void setOfferId(String offerId) {
        this.pubQueue.execute(new ap(this, offerId));
    }

    public void setPackageName(String package_name) {
        this.pubQueue.execute(new aq(this, package_name));
    }

    public void setPluginName(String plugin_name) {
        if (Arrays.asList(a.f765a).contains(plugin_name)) {
            this.pubQueue.execute(new bn(this, plugin_name));
        } else if (this.d) {
            throw new IllegalArgumentException("Plugin name not acceptable");
        }
    }

    public void setPublisherId(String publisherId) {
        this.e = true;
        this.pubQueue.execute(new ar(this, publisherId));
    }

    public void setPublisherReferenceId(String publisherRefId) {
        this.pubQueue.execute(new as(this, publisherRefId));
    }

    public void setPublisherSub1(String sub1) {
        this.pubQueue.execute(new ba(this, sub1));
    }

    public void setPublisherSub2(String sub2) {
        this.pubQueue.execute(new bb(this, sub2));
    }

    public void setPublisherSub3(String sub3) {
        this.pubQueue.execute(new bc(this, sub3));
    }

    public void setPublisherSub4(String sub4) {
        this.pubQueue.execute(new bd(this, sub4));
    }

    public void setPublisherSub5(String sub5) {
        this.pubQueue.execute(new be(this, sub5));
    }

    public void setPublisherSubAd(String subAd) {
        this.pubQueue.execute(new at(this, subAd));
    }

    public void setPublisherSubAdgroup(String subAdgroup) {
        this.pubQueue.execute(new au(this, subAdgroup));
    }

    public void setPublisherSubCampaign(String subCampaign) {
        this.pubQueue.execute(new aw(this, subCampaign));
    }

    public void setPublisherSubKeyword(String subKeyword) {
        this.pubQueue.execute(new ax(this, subKeyword));
    }

    public void setPublisherSubPublisher(String subPublisher) {
        this.pubQueue.execute(new ay(this, subPublisher));
    }

    public void setPublisherSubSite(String subSite) {
        this.pubQueue.execute(new az(this, subSite));
    }

    public void setReferralSources(Activity act) {
        this.pubQueue.execute(new bf(this, act));
    }

    public void setSiteId(String site_id) {
        this.pubQueue.execute(new bh(this, site_id));
    }

    public void setTRUSTeId(String tpid) {
        this.pubQueue.execute(new bi(this, tpid));
    }

    public void setTwitterUserId(String twitter_user_id) {
        this.pubQueue.execute(new bj(this, twitter_user_id));
    }

    public void setUserEmail(String user_email) {
        this.pubQueue.execute(new bk(this, user_email));
    }

    public void setUserId(String user_id) {
        this.pubQueue.execute(new bl(this, user_id));
    }

    public void setUserName(String user_name) {
        this.pubQueue.execute(new bm(this, user_name));
    }
}
