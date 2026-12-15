package com.google.android.gms.common.images;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import android.widget.ImageView;
import com.google.android.gms.internal.zzkm;
import com.google.android.gms.internal.zzkv;
import com.google.android.gms.internal.zzme;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class ImageManager {
    private static final Object zzOl = new Object();
    private static HashSet<Uri> zzOm = new HashSet<>();
    private static ImageManager zzOn;
    private static ImageManager zzOo;
    private final Context mContext;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService zzOp = Executors.newFixedThreadPool(4);
    private final zzb zzOq;
    private final zzkm zzOr;
    private final Map<com.google.android.gms.common.images.zza, ImageReceiver> zzOs;
    private final Map<Uri, ImageReceiver> zzOt;
    private final Map<Uri, Long> zzOu;

    private final class ImageReceiver extends ResultReceiver {
        private final Uri mUri;
        private final ArrayList<com.google.android.gms.common.images.zza> zzOv;

        ImageReceiver(Uri uri) {
            super(new Handler(Looper.getMainLooper()));
            this.mUri = uri;
            this.zzOv = new ArrayList<>();
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int resultCode, Bundle resultData) {
            ImageManager.this.zzOp.execute(ImageManager.this.new zzc(this.mUri, (ParcelFileDescriptor) resultData.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }

        public void zzb(com.google.android.gms.common.images.zza zzaVar) {
            com.google.android.gms.common.internal.zzb.zzbd("ImageReceiver.addImageRequest() must be called in the main thread");
            this.zzOv.add(zzaVar);
        }

        public void zzc(com.google.android.gms.common.images.zza zzaVar) {
            com.google.android.gms.common.internal.zzb.zzbd("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.zzOv.remove(zzaVar);
        }

        public void zziH() {
            Intent intent = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
            intent.putExtra("com.google.android.gms.extras.uri", this.mUri);
            intent.putExtra("com.google.android.gms.extras.resultReceiver", this);
            intent.putExtra("com.google.android.gms.extras.priority", 3);
            ImageManager.this.mContext.sendBroadcast(intent);
        }
    }

    public interface OnImageLoadedListener {
        void onImageLoaded(Uri uri, Drawable drawable, boolean z);
    }

    private static final class zza {
        static int zza(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }
    }

    private static final class zzb extends zzkv<com.google.android.gms.common.images.zza.C0024zza, Bitmap> {
        public zzb(Context context) {
            super(zzO(context));
        }

        private static int zzO(Context context) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (int) (((((context.getApplicationInfo().flags & 1048576) != 0) && zzme.zzkd()) ? zza.zza(activityManager) : activityManager.getMemoryClass()) * 1048576 * 0.33f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzkv
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public int sizeOf(com.google.android.gms.common.images.zza.C0024zza c0024zza, Bitmap bitmap) {
            return bitmap.getHeight() * bitmap.getRowBytes();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzkv
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, com.google.android.gms.common.images.zza.C0024zza c0024zza, Bitmap bitmap, Bitmap bitmap2) {
            super.entryRemoved(z, c0024zza, bitmap, bitmap2);
        }
    }

    private final class zzc implements Runnable {
        private final Uri mUri;
        private final ParcelFileDescriptor zzOx;

        public zzc(Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.mUri = uri;
            this.zzOx = parcelFileDescriptor;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.gms.common.internal.zzb.zzbe("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            boolean z = false;
            Bitmap bitmapDecodeFileDescriptor = null;
            if (this.zzOx != null) {
                try {
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(this.zzOx.getFileDescriptor());
                } catch (OutOfMemoryError e) {
                    Log.e("ImageManager", "OOM while loading bitmap for uri: " + this.mUri, e);
                    z = true;
                }
                try {
                    this.zzOx.close();
                } catch (IOException e2) {
                    Log.e("ImageManager", "closed failed", e2);
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.this.mHandler.post(ImageManager.this.new zzf(this.mUri, bitmapDecodeFileDescriptor, z, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException e3) {
                Log.w("ImageManager", "Latch interrupted while posting " + this.mUri);
            }
        }
    }

    private final class zzd implements Runnable {
        private final com.google.android.gms.common.images.zza zzOy;

        public zzd(com.google.android.gms.common.images.zza zzaVar) {
            this.zzOy = zzaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.gms.common.internal.zzb.zzbd("LoadImageRunnable must be executed on the main thread");
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.zzOs.get(this.zzOy);
            if (imageReceiver != null) {
                ImageManager.this.zzOs.remove(this.zzOy);
                imageReceiver.zzc(this.zzOy);
            }
            com.google.android.gms.common.images.zza.C0024zza c0024zza = this.zzOy.zzOA;
            if (c0024zza.uri == null) {
                this.zzOy.zza(ImageManager.this.mContext, ImageManager.this.zzOr, true);
                return;
            }
            Bitmap bitmapZza = ImageManager.this.zza(c0024zza);
            if (bitmapZza != null) {
                this.zzOy.zza(ImageManager.this.mContext, bitmapZza, true);
                return;
            }
            Long l = (Long) ImageManager.this.zzOu.get(c0024zza.uri);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                    this.zzOy.zza(ImageManager.this.mContext, ImageManager.this.zzOr, true);
                    return;
                }
                ImageManager.this.zzOu.remove(c0024zza.uri);
            }
            this.zzOy.zza(ImageManager.this.mContext, ImageManager.this.zzOr);
            ImageReceiver imageReceiver2 = (ImageReceiver) ImageManager.this.zzOt.get(c0024zza.uri);
            if (imageReceiver2 == null) {
                imageReceiver2 = ImageManager.this.new ImageReceiver(c0024zza.uri);
                ImageManager.this.zzOt.put(c0024zza.uri, imageReceiver2);
            }
            imageReceiver2.zzb(this.zzOy);
            if (!(this.zzOy instanceof com.google.android.gms.common.images.zza.zzc)) {
                ImageManager.this.zzOs.put(this.zzOy, imageReceiver2);
            }
            synchronized (ImageManager.zzOl) {
                if (!ImageManager.zzOm.contains(c0024zza.uri)) {
                    ImageManager.zzOm.add(c0024zza.uri);
                    imageReceiver2.zziH();
                }
            }
        }
    }

    private static final class zze implements ComponentCallbacks2 {
        private final zzb zzOq;

        public zze(zzb zzbVar) {
            this.zzOq = zzbVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.zzOq.evictAll();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            if (level >= 60) {
                this.zzOq.evictAll();
            } else if (level >= 20) {
                this.zzOq.trimToSize(this.zzOq.size() / 2);
            }
        }
    }

    private final class zzf implements Runnable {
        private final Bitmap mBitmap;
        private final Uri mUri;
        private boolean zzOz;
        private final CountDownLatch zzmx;

        public zzf(Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
            this.mUri = uri;
            this.mBitmap = bitmap;
            this.zzOz = z;
            this.zzmx = countDownLatch;
        }

        private void zza(ImageReceiver imageReceiver, boolean z) {
            ArrayList arrayList = imageReceiver.zzOv;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                com.google.android.gms.common.images.zza zzaVar = (com.google.android.gms.common.images.zza) arrayList.get(i);
                if (z) {
                    zzaVar.zza(ImageManager.this.mContext, this.mBitmap, false);
                } else {
                    ImageManager.this.zzOu.put(this.mUri, Long.valueOf(SystemClock.elapsedRealtime()));
                    zzaVar.zza(ImageManager.this.mContext, ImageManager.this.zzOr, false);
                }
                if (!(zzaVar instanceof com.google.android.gms.common.images.zza.zzc)) {
                    ImageManager.this.zzOs.remove(zzaVar);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.gms.common.internal.zzb.zzbd("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z = this.mBitmap != null;
            if (ImageManager.this.zzOq != null) {
                if (this.zzOz) {
                    ImageManager.this.zzOq.evictAll();
                    System.gc();
                    this.zzOz = false;
                    ImageManager.this.mHandler.post(this);
                    return;
                }
                if (z) {
                    ImageManager.this.zzOq.put(new com.google.android.gms.common.images.zza.C0024zza(this.mUri), this.mBitmap);
                }
            }
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.zzOt.remove(this.mUri);
            if (imageReceiver != null) {
                zza(imageReceiver, z);
            }
            this.zzmx.countDown();
            synchronized (ImageManager.zzOl) {
                ImageManager.zzOm.remove(this.mUri);
            }
        }
    }

    private ImageManager(Context context, boolean withMemoryCache) {
        this.mContext = context.getApplicationContext();
        if (withMemoryCache) {
            this.zzOq = new zzb(this.mContext);
            if (zzme.zzkg()) {
                zziE();
            }
        } else {
            this.zzOq = null;
        }
        this.zzOr = new zzkm();
        this.zzOs = new HashMap();
        this.zzOt = new HashMap();
        this.zzOu = new HashMap();
    }

    public static ImageManager create(Context context) {
        return zzb(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap zza(com.google.android.gms.common.images.zza.C0024zza c0024zza) {
        if (this.zzOq == null) {
            return null;
        }
        return this.zzOq.get(c0024zza);
    }

    public static ImageManager zzb(Context context, boolean z) {
        if (z) {
            if (zzOo == null) {
                zzOo = new ImageManager(context, true);
            }
            return zzOo;
        }
        if (zzOn == null) {
            zzOn = new ImageManager(context, false);
        }
        return zzOn;
    }

    private void zziE() {
        this.mContext.registerComponentCallbacks(new zze(this.zzOq));
    }

    public void loadImage(ImageView imageView, int resId) {
        zza(new com.google.android.gms.common.images.zza.zzb(imageView, resId));
    }

    public void loadImage(ImageView imageView, Uri uri) {
        zza(new com.google.android.gms.common.images.zza.zzb(imageView, uri));
    }

    public void loadImage(ImageView imageView, Uri uri, int defaultResId) {
        com.google.android.gms.common.images.zza.zzb zzbVar = new com.google.android.gms.common.images.zza.zzb(imageView, uri);
        zzbVar.zzaC(defaultResId);
        zza(zzbVar);
    }

    public void loadImage(OnImageLoadedListener listener, Uri uri) {
        zza(new com.google.android.gms.common.images.zza.zzc(listener, uri));
    }

    public void loadImage(OnImageLoadedListener listener, Uri uri, int defaultResId) {
        com.google.android.gms.common.images.zza.zzc zzcVar = new com.google.android.gms.common.images.zza.zzc(listener, uri);
        zzcVar.zzaC(defaultResId);
        zza(zzcVar);
    }

    public void zza(com.google.android.gms.common.images.zza zzaVar) {
        com.google.android.gms.common.internal.zzb.zzbd("ImageManager.loadImage() must be called in the main thread");
        new zzd(zzaVar).run();
    }
}
