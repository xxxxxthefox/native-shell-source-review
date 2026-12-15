package com.google.android.gms.analytics;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionReporter implements Thread.UncaughtExceptionHandler {
    private final Context mContext;
    private final Thread.UncaughtExceptionHandler zzBK;
    private final Tracker zzBL;
    private ExceptionParser zzBM;
    private GoogleAnalytics zzBN;

    public ExceptionReporter(Tracker tracker, Thread.UncaughtExceptionHandler originalHandler, Context context) {
        if (tracker == null) {
            throw new NullPointerException("tracker cannot be null");
        }
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        this.zzBK = originalHandler;
        this.zzBL = tracker;
        this.zzBM = new StandardExceptionParser(context, new ArrayList());
        this.mContext = context.getApplicationContext();
        zzae.zzab("ExceptionReporter created, original handler is " + (originalHandler == null ? "null" : originalHandler.getClass().getName()));
    }

    public ExceptionParser getExceptionParser() {
        return this.zzBM;
    }

    public void setExceptionParser(ExceptionParser exceptionParser) {
        this.zzBM = exceptionParser;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) {
        String description = "UncaughtException";
        if (this.zzBM != null) {
            description = this.zzBM.getDescription(t != null ? t.getName() : null, e);
        }
        zzae.zzab("Tracking Exception: " + description);
        this.zzBL.send(new HitBuilders.ExceptionBuilder().setDescription(description).setFatal(true).build());
        GoogleAnalytics googleAnalyticsZzfC = zzfC();
        googleAnalyticsZzfC.dispatchLocalHits();
        googleAnalyticsZzfC.zzfj();
        if (this.zzBK != null) {
            zzae.zzab("Passing exception to original handler.");
            this.zzBK.uncaughtException(t, e);
        }
    }

    GoogleAnalytics zzfC() {
        if (this.zzBN == null) {
            this.zzBN = GoogleAnalytics.getInstance(this.mContext);
        }
        return this.zzBN;
    }

    Thread.UncaughtExceptionHandler zzfD() {
        return this.zzBK;
    }
}
