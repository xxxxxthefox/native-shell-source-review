package com.google.ads.interactivemedia.v3.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class r extends ImageView implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.b.a.c f571a;
    private final t b;
    private final String c;

    public r(Context context, t tVar, com.google.ads.interactivemedia.v3.b.a.c cVar, String str) {
        super(context);
        this.b = tVar;
        this.f571a = cVar;
        this.c = str;
        setOnClickListener(this);
        a();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.ads.interactivemedia.v3.b.r$1] */
    private void a() {
        new AsyncTask<Void, Void, Bitmap>() { // from class: com.google.ads.interactivemedia.v3.b.r.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Exception f572a = null;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Bitmap doInBackground(Void... voidArr) {
                try {
                    return BitmapFactory.decodeStream(new URL(r.this.f571a.src).openConnection().getInputStream());
                } catch (Exception e) {
                    this.f572a = e;
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Bitmap bitmap) {
                if (bitmap == null) {
                    String strValueOf = String.valueOf(String.valueOf(r.this.f571a.src));
                    String strValueOf2 = String.valueOf(String.valueOf(this.f572a));
                    Log.e("IMASDK", new StringBuilder(strValueOf.length() + 33 + strValueOf2.length()).append("Loading image companion ").append(strValueOf).append(" failed: ").append(strValueOf2).toString());
                } else {
                    r.this.b();
                    r.this.setImageBitmap(bitmap);
                }
            }
        }.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        HashMap map = new HashMap();
        map.put("companionId", this.f571a.companionId);
        this.b.b(new s(s.b.displayContainer, s.c.companionView, this.c, map));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        this.b.b(this.f571a.clickThroughUrl);
    }
}
