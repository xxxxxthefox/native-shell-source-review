package com.google.android.gms.games.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.internal.zzme;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class PopupManager {
    protected GamesClientImpl zzaft;
    protected PopupLocationInfo zzafu;

    public static final class PopupLocationInfo {
        public int bottom;
        public int gravity;
        public int left;
        public int right;
        public int top;
        public IBinder zzafv;
        public int zzafw;

        private PopupLocationInfo(int gravity, IBinder windowToken) {
            this.zzafw = -1;
            this.left = 0;
            this.top = 0;
            this.right = 0;
            this.bottom = 0;
            this.gravity = gravity;
            this.zzafv = windowToken;
        }

        public Bundle zzob() {
            Bundle bundle = new Bundle();
            bundle.putInt("popupLocationInfo.gravity", this.gravity);
            bundle.putInt("popupLocationInfo.displayId", this.zzafw);
            bundle.putInt("popupLocationInfo.left", this.left);
            bundle.putInt("popupLocationInfo.top", this.top);
            bundle.putInt("popupLocationInfo.right", this.right);
            bundle.putInt("popupLocationInfo.bottom", this.bottom);
            return bundle;
        }
    }

    private static final class PopupManagerHCMR1 extends PopupManager implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
        private boolean zzadU;
        private WeakReference<View> zzafx;

        protected PopupManagerHCMR1(GamesClientImpl gamesClientImpl, int gravity) {
            super(gamesClientImpl, gravity);
            this.zzadU = false;
        }

        private void zzn(View view) {
            Display display;
            int displayId = -1;
            if (zzme.zzki() && (display = view.getDisplay()) != null) {
                displayId = display.getDisplayId();
            }
            IBinder windowToken = view.getWindowToken();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int width = view.getWidth();
            int height = view.getHeight();
            this.zzafu.zzafw = displayId;
            this.zzafu.zzafv = windowToken;
            this.zzafu.left = iArr[0];
            this.zzafu.top = iArr[1];
            this.zzafu.right = iArr[0] + width;
            this.zzafu.bottom = iArr[1] + height;
            if (this.zzadU) {
                zzoc();
                this.zzadU = false;
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view;
            if (this.zzafx == null || (view = this.zzafx.get()) == null) {
                return;
            }
            zzn(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            zzn(v);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            this.zzaft.zznL();
            v.removeOnAttachStateChangeListener(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.games.internal.PopupManager
        protected void zzeI(int i) {
            this.zzafu = new PopupLocationInfo(i, null);
        }

        @Override // com.google.android.gms.games.internal.PopupManager
        public void zzm(View view) {
            this.zzaft.zznL();
            if (this.zzafx != null) {
                View decorView = this.zzafx.get();
                Context context = this.zzaft.getContext();
                if (decorView == null && (context instanceof Activity)) {
                    decorView = ((Activity) context).getWindow().getDecorView();
                }
                if (decorView != null) {
                    decorView.removeOnAttachStateChangeListener(this);
                    ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
                    if (zzme.zzkh()) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                    } else {
                        viewTreeObserver.removeGlobalOnLayoutListener(this);
                    }
                }
            }
            this.zzafx = null;
            Context context2 = this.zzaft.getContext();
            if (view == null && (context2 instanceof Activity)) {
                View viewFindViewById = ((Activity) context2).findViewById(R.id.content);
                if (viewFindViewById == null) {
                    viewFindViewById = ((Activity) context2).getWindow().getDecorView();
                }
                GamesLog.zzr("PopupManager", "You have not specified a View to use as content view for popups. Falling back to the Activity content view which may not work properly in future versions of the API. Use setViewForPopups() to set your content view.");
                view = viewFindViewById;
            }
            if (view == null) {
                GamesLog.zzs("PopupManager", "No content view usable to display popups. Popups will not be displayed in response to this client's calls. Use setViewForPopups() to set your content view.");
                return;
            }
            zzn(view);
            this.zzafx = new WeakReference<>(view);
            view.addOnAttachStateChangeListener(this);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // com.google.android.gms.games.internal.PopupManager
        public void zzoc() {
            if (this.zzafu.zzafv != null) {
                super.zzoc();
            } else {
                this.zzadU = this.zzafx != null;
            }
        }
    }

    private PopupManager(GamesClientImpl gamesClientImpl, int gravity) {
        this.zzaft = gamesClientImpl;
        zzeI(gravity);
    }

    public static PopupManager zza(GamesClientImpl gamesClientImpl, int i) {
        return zzme.zzke() ? new PopupManagerHCMR1(gamesClientImpl, i) : new PopupManager(gamesClientImpl, i);
    }

    public void setGravity(int gravity) {
        this.zzafu.gravity = gravity;
    }

    protected void zzeI(int i) {
        this.zzafu = new PopupLocationInfo(i, new Binder());
    }

    public void zzm(View view) {
    }

    public void zzoc() {
        this.zzaft.zza(this.zzafu.zzafv, this.zzafu.zzob());
    }

    public Bundle zzod() {
        return this.zzafu.zzob();
    }

    public IBinder zzoe() {
        return this.zzafu.zzafv;
    }

    public PopupLocationInfo zzof() {
        return this.zzafu;
    }
}
