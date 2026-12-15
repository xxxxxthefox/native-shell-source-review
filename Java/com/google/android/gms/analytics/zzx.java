package com.google.android.gms.analytics;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.internal.zzik;
import com.immersion.hapticmediasdk.HapticContentSDK;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
class zzx extends Thread implements zzf {
    private volatile boolean mClosed;
    private final GoogleAnalytics zzBN;
    private final LinkedBlockingQueue<Runnable> zzCJ;
    private volatile boolean zzCK;
    private volatile String zzCL;
    private volatile zzak zzCM;
    private final Lock zzCN;
    private final List<zzik> zzCO;

    private class zza implements Runnable {
        private zza() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zzx.this.zzCM.zzfa();
        }
    }

    private class zzb implements Runnable {
        private zzb() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zzx.this.zzCM.dispatch();
        }
    }

    private class zzc implements Runnable {
        private zzc() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zzx.this.zzCM.zzfh();
        }
    }

    private class zzd implements Runnable {
        private final Map<String, String> zzCQ;

        zzd(Map<String, String> map) {
            this.zzCQ = new HashMap(map);
            String str = map.get("&ht");
            if (str != null) {
                try {
                    Long.valueOf(str);
                } catch (NumberFormatException e) {
                    str = null;
                }
            }
            if (str == null) {
                this.zzCQ.put("&ht", Long.toString(System.currentTimeMillis()));
            }
        }

        private void zzA(Map<String, String> map) {
            zzg zzgVarZzgo = zzx.this.zzBN.zzgo();
            zzan.zza(map, "&an", zzgVarZzgo);
            zzan.zza(map, "&av", zzgVarZzgo);
            zzan.zza(map, "&aid", zzgVarZzgo);
            zzan.zza(map, "&aiid", zzgVarZzgo);
            map.put("&v", AppEventsConstants.EVENT_PARAM_VALUE_YES);
        }

        private boolean zzB(Map<String, String> map) {
            if (map.get("&sf") == null) {
                return false;
            }
            double dZza = zzan.zza(map.get("&sf"), 100.0d);
            if (dZza < 100.0d && zzx.zzan(map.get("&cid")) % HapticContentSDK.f15b04440444044404440444 >= dZza * 100.0d) {
                zzae.zzab(String.format("%s hit sampled out", map.get("&t") == null ? "unknown" : map.get("&t")));
                return true;
            }
            return false;
        }

        private String zzy(Map<String, String> map) {
            return (!map.containsKey("useSecure") || zzan.zze(map.get("useSecure"), true)) ? "https:" : "http:";
        }

        private void zzz(Map<String, String> map) {
            zzx.this.zzBN.getContext();
            com.google.android.gms.analytics.zza zzaVarZzgq = zzx.this.zzBN.zzgq();
            zzan.zza(map, "&adid", zzaVarZzgq);
            zzan.zza(map, "&ate", zzaVarZzgq);
        }

        @Override // java.lang.Runnable
        public void run() {
            zzz(this.zzCQ);
            if (TextUtils.isEmpty(this.zzCQ.get("&cid"))) {
                this.zzCQ.put("&cid", zzx.this.zzBN.zzgp().getValue("&cid"));
            }
            if (zzx.this.zzBN.getAppOptOut() || zzB(this.zzCQ)) {
                return;
            }
            if (!TextUtils.isEmpty(zzx.this.zzCL)) {
                zzy.zzfV().zzF(true);
                HitBuilders.HitBuilder campaignParamsFromUrl = new HitBuilders.HitBuilder().setCampaignParamsFromUrl(zzx.this.zzCL);
                zzx.this.zzCL = null;
                Map<String, String> mapBuild = campaignParamsFromUrl.build();
                zzy.zzfV().zzF(false);
                this.zzCQ.putAll(mapBuild);
            }
            zzA(this.zzCQ);
            zzx.this.zzCM.zzb(zzac.zzC(this.zzCQ), Long.valueOf(this.zzCQ.get("&ht")).longValue(), zzy(this.zzCQ), zzx.this.zzCO);
        }
    }

    zzx(GoogleAnalytics googleAnalytics, zzak zzakVar) {
        super("GAThread");
        this.zzCJ = new LinkedBlockingQueue<>();
        this.zzCO = new ArrayList();
        com.google.android.gms.common.internal.zzx.zzl(googleAnalytics);
        this.zzBN = googleAnalytics;
        this.zzCM = zzakVar;
        this.zzCO.add(new zzik("appendVersion", "&_v".substring(1), "ma4.0.6"));
        this.zzCN = new ReentrantLock();
        start();
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b4 -> B:66:0x002b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b6 -> B:66:0x002b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bc -> B:66:0x002b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e0 -> B:66:0x002b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e2 -> B:66:0x002b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00e8 -> B:66:0x002b). Please report as a decompilation issue!!! */
    static String zzH(Context context) throws Throwable {
        ?? OpenFileInput;
        Throwable th;
        String str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        try {
            try {
                OpenFileInput = context.openFileInput("gaInstallData");
                try {
                    byte[] bArr = new byte[8192];
                    int i = OpenFileInput.read(bArr, 0, 8192);
                    if (OpenFileInput.available() > 0) {
                        zzae.zzZ("Too much campaign data, ignoring it.");
                        OpenFileInput.close();
                        OpenFileInput = 0;
                        OpenFileInput = 0;
                        context.deleteFile("gaInstallData");
                        if (0 != 0) {
                            try {
                                OpenFileInput.close();
                            } catch (IOException e) {
                                String str2 = "Failed to close campaign data in stream: " + e;
                                zzae.zzZ(str2);
                                OpenFileInput = str2;
                            }
                        }
                    } else {
                        OpenFileInput.close();
                        FileInputStream fileInputStream = null;
                        context.deleteFile("gaInstallData");
                        if (i <= 0) {
                            String str3 = "Campaign file is empty.";
                            zzae.zzac("Campaign file is empty.");
                            OpenFileInput = str3;
                            if (0 != 0) {
                                try {
                                    fileInputStream.close();
                                    OpenFileInput = str3;
                                } catch (IOException e2) {
                                    String str4 = "Failed to close campaign data in stream: " + e2;
                                    zzae.zzZ(str4);
                                    OpenFileInput = str4;
                                }
                            }
                        } else {
                            String str5 = new String(bArr, 0, i);
                            zzae.zzaa("Campaign found: " + str5);
                            if (0 != 0) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e3) {
                                    zzae.zzZ("Failed to close campaign data in stream: " + e3);
                                }
                            }
                            str = str5;
                            OpenFileInput = str5;
                        }
                    }
                } catch (FileNotFoundException e4) {
                    zzae.zzaa("No campaign data found.");
                    str = str;
                    OpenFileInput = OpenFileInput;
                    if (OpenFileInput != 0) {
                        try {
                            OpenFileInput.close();
                            str = str;
                            OpenFileInput = OpenFileInput;
                        } catch (IOException e5) {
                            String str6 = "Failed to close campaign data in stream: " + e5;
                            zzae.zzZ(str6);
                            str = str;
                            OpenFileInput = str6;
                        }
                    }
                } catch (IOException e6) {
                    zzae.zzZ("Error reading campaign data.");
                    context.deleteFile("gaInstallData");
                    str = str;
                    OpenFileInput = OpenFileInput;
                    if (OpenFileInput != 0) {
                        try {
                            OpenFileInput.close();
                            str = str;
                            OpenFileInput = OpenFileInput;
                        } catch (IOException e7) {
                            String str7 = "Failed to close campaign data in stream: " + e7;
                            zzae.zzZ(str7);
                            str = str;
                            OpenFileInput = str7;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (OpenFileInput != 0) {
                    try {
                        OpenFileInput.close();
                    } catch (IOException e8) {
                        zzae.zzZ("Failed to close campaign data in stream: " + e8);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e9) {
            OpenFileInput = str;
            zzae.zzaa("No campaign data found.");
            str = str;
            OpenFileInput = OpenFileInput;
            if (OpenFileInput != 0) {
                OpenFileInput.close();
                str = str;
                OpenFileInput = OpenFileInput;
            }
        } catch (IOException e10) {
            OpenFileInput = str;
            zzae.zzZ("Error reading campaign data.");
            context.deleteFile("gaInstallData");
            str = str;
            OpenFileInput = OpenFileInput;
            if (OpenFileInput != 0) {
                OpenFileInput.close();
                str = str;
                OpenFileInput = OpenFileInput;
            }
        } catch (Throwable th3) {
            OpenFileInput = str;
            th = th3;
            if (OpenFileInput != 0) {
                OpenFileInput.close();
            }
            throw th;
        }
        return str;
    }

    static int zzan(String str) {
        int i = 1;
        if (!TextUtils.isEmpty(str)) {
            i = 0;
            for (int length = str.length() - 1; length >= 0; length--) {
                char cCharAt = str.charAt(length);
                i = ((i << 6) & 268435455) + cCharAt + (cCharAt << 14);
                int i2 = 266338304 & i;
                if (i2 != 0) {
                    i ^= i2 >> 21;
                }
            }
        }
        return i;
    }

    private void zzc(Runnable runnable) {
        this.zzCJ.add(runnable);
    }

    private String zzf(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        th.printStackTrace(printStream);
        printStream.flush();
        return new String(byteArrayOutputStream.toByteArray());
    }

    @Override // com.google.android.gms.analytics.zzf
    public void dispatch() {
        zzc(new zzb());
    }

    @Override // com.google.android.gms.analytics.zzf
    public Thread getThread() {
        return this;
    }

    protected synchronized void init() {
        if (this.zzCM == null) {
            this.zzCM = new zzw(this.zzBN.getContext(), this);
            this.zzCM.zzfM();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException e) {
            zzae.zzac("sleep interrupted in GAThread initialize");
        }
        try {
            init();
            this.zzCL = zzH(this.zzBN.getContext());
            zzae.zzab("Initialized GA Thread");
        } catch (Throwable th) {
            zzae.zzZ("Error initializing the GAThread: " + zzf(th));
            zzae.zzZ("Google Analytics will not start up.");
            this.zzCK = true;
        }
        while (!this.mClosed) {
            try {
                try {
                    Runnable runnableTake = this.zzCJ.take();
                    this.zzCN.lock();
                    try {
                        if (!this.zzCK) {
                            runnableTake.run();
                        }
                        this.zzCN.unlock();
                    } catch (Throwable th2) {
                        this.zzCN.unlock();
                        throw th2;
                    }
                } catch (InterruptedException e2) {
                    zzae.zzaa(e2.toString());
                }
            } catch (Throwable th3) {
                zzae.zzZ("Error on GAThread: " + zzf(th3));
                zzae.zzZ("Google Analytics is shutting down.");
                this.zzCK = true;
            }
        }
    }

    @Override // com.google.android.gms.analytics.zzf
    public void zzfa() {
        zzc(new zza());
    }

    @Override // com.google.android.gms.analytics.zzf
    public void zzfh() {
        zzc(new zzc());
    }

    @Override // com.google.android.gms.analytics.zzf
    public LinkedBlockingQueue<Runnable> zzfi() {
        return this.zzCJ;
    }

    @Override // com.google.android.gms.analytics.zzf
    public void zzfj() {
        init();
        ArrayList arrayList = new ArrayList();
        this.zzCJ.drainTo(arrayList);
        this.zzCN.lock();
        try {
            this.zzCK = true;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((Runnable) it.next()).run();
                } catch (Throwable th) {
                    zzae.zzZ("Error dispatching all events on exit, giving up: " + zzf(th));
                    this.zzCN.unlock();
                }
            }
            this.zzCN.unlock();
        } catch (Throwable th2) {
            this.zzCN.unlock();
            throw th2;
        }
    }

    @Override // com.google.android.gms.analytics.zzf
    public void zzx(Map<String, String> map) {
        zzc(new zzd(map));
    }
}
