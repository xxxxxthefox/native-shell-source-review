package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class GoogleCloudMessaging {
    public static final String ERROR_MAIN_THREAD = "MAIN_THREAD";
    public static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    public static final String MESSAGE_TYPE_DELETED = "deleted_messages";
    public static final String MESSAGE_TYPE_MESSAGE = "gcm";
    public static final String MESSAGE_TYPE_SEND_ERROR = "send_error";
    public static final String REGISTRATION_ID = "registration_id";
    static GoogleCloudMessaging zzakX;
    private PendingIntent zzakY;
    private Context zzlN;
    private static String zzakT = null;
    public static int zzakU = 5000000;
    public static int zzakV = 6500000;
    public static int zzakW = 7000000;
    private static final AtomicInteger zzala = new AtomicInteger(1);
    private final BlockingQueue<Intent> zzalb = new LinkedBlockingQueue();
    private Map<String, Handler> zzakZ = Collections.synchronizedMap(new HashMap());
    final Messenger zzalc = new Messenger(new Handler(Looper.getMainLooper()) { // from class: com.google.android.gms.gcm.GoogleCloudMessaging.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg == null || !(msg.obj instanceof Intent)) {
                Log.w("GCM", "Dropping invalid message");
            }
            Intent intent = (Intent) msg.obj;
            if ("com.google.android.c2dm.intent.REGISTRATION".equals(intent.getAction())) {
                GoogleCloudMessaging.this.zzalb.add(intent);
            } else {
                if (GoogleCloudMessaging.this.zzj(intent)) {
                    return;
                }
                intent.setPackage(GoogleCloudMessaging.this.zzlN.getPackageName());
                GoogleCloudMessaging.this.zzlN.sendBroadcast(intent);
            }
        }
    });

    public static synchronized GoogleCloudMessaging getInstance(Context context) {
        if (zzakX == null) {
            zzakX = new GoogleCloudMessaging();
            zzakX.zzlN = context.getApplicationContext();
        }
        return zzakX;
    }

    public static String zzZ(Context context) {
        if (zzakT == null) {
            zzakT = GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_PACKAGE;
        }
        return zzakT;
    }

    private String zza(Intent intent, String str) throws IOException {
        if (intent == null) {
            throw new IOException(ERROR_SERVICE_NOT_AVAILABLE);
        }
        String stringExtra = intent.getStringExtra(str);
        if (stringExtra != null) {
            return stringExtra;
        }
        String stringExtra2 = intent.getStringExtra("error");
        if (stringExtra2 != null) {
            throw new IOException(stringExtra2);
        }
        throw new IOException(ERROR_SERVICE_NOT_AVAILABLE);
    }

    private void zza(String str, String str2, long j, int i, Bundle bundle) throws IOException {
        if (str == null) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        zzk(intent);
        intent.setPackage(zzZ(this.zzlN));
        intent.putExtra("google.to", str);
        intent.putExtra("google.message_id", str2);
        intent.putExtra("google.ttl", Long.toString(j));
        intent.putExtra("google.delay", Integer.toString(i));
        this.zzlN.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public static int zzaa(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(zzZ(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zzj(Intent intent) {
        Handler handlerRemove;
        String stringExtra = intent.getStringExtra("In-Reply-To");
        if (stringExtra == null && intent.hasExtra("error")) {
            stringExtra = intent.getStringExtra("google.message_id");
        }
        if (stringExtra == null || (handlerRemove = this.zzakZ.remove(stringExtra)) == null) {
            return false;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = intent;
        return handlerRemove.sendMessage(messageObtain);
    }

    private String zzpd() {
        return "google.rpc" + String.valueOf(zzala.getAndIncrement());
    }

    private Intent zzt(Bundle bundle) throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException(ERROR_MAIN_THREAD);
        }
        if (zzaa(this.zzlN) < 0) {
            throw new IOException("Google Play Services missing");
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage(zzZ(this.zzlN));
        zzk(intent);
        intent.putExtra("google.message_id", zzpd());
        intent.putExtras(bundle);
        intent.putExtra("google.messenger", this.zzalc);
        this.zzlN.startService(intent);
        try {
            return this.zzalb.poll(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IOException(e.getMessage());
        }
    }

    public void close() {
        zzpe();
    }

    public String getMessageType(Intent intent) {
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
            return null;
        }
        String stringExtra = intent.getStringExtra("message_type");
        return stringExtra == null ? MESSAGE_TYPE_MESSAGE : stringExtra;
    }

    public synchronized String register(String... senderIds) throws IOException {
        Bundle bundle;
        String strZzd = zzd(senderIds);
        bundle = new Bundle();
        bundle.putString("sender", strZzd);
        return zza(zzt(bundle), REGISTRATION_ID);
    }

    public void send(String to, String msgId, long timeToLive, Bundle data) throws IOException {
        zza(to, msgId, timeToLive, -1, data);
    }

    public void send(String to, String msgId, Bundle data) throws IOException {
        send(to, msgId, -1L, data);
    }

    public synchronized void unregister() throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException(ERROR_MAIN_THREAD);
        }
        Intent intent = new Intent("com.google.android.c2dm.intent.UNREGISTER");
        intent.setPackage(zzZ(this.zzlN));
        intent.putExtra("google.messenger", this.zzalc);
        zzk(intent);
        this.zzlN.startService(intent);
        try {
            zza(this.zzalb.poll(30000L, TimeUnit.MILLISECONDS), "unregistered");
        } catch (InterruptedException e) {
            throw new IOException(e.getMessage());
        }
    }

    String zzd(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("No senderIds");
        }
        StringBuilder sb = new StringBuilder(strArr[0]);
        for (int i = 1; i < strArr.length; i++) {
            sb.append(',').append(strArr[i]);
        }
        return sb.toString();
    }

    synchronized void zzk(Intent intent) {
        if (this.zzakY == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzakY = PendingIntent.getBroadcast(this.zzlN, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzakY);
    }

    synchronized void zzpe() {
        if (this.zzakY != null) {
            this.zzakY.cancel();
            this.zzakY = null;
        }
    }
}
