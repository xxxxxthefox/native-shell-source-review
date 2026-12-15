package com.google.android.gms.analytics;

import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
interface zzf {
    void dispatch();

    Thread getThread();

    void zzfa();

    void zzfh();

    LinkedBlockingQueue<Runnable> zzfi();

    void zzfj();

    void zzx(Map<String, String> map);
}
