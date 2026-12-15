package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.zzeu;
import com.google.android.gms.internal.zzev;
import com.google.android.gms.internal.zzhx;

/* JADX INFO: loaded from: classes.dex */
public class AdActivity extends Activity {
    public static final String CLASS_NAME = "com.google.android.gms.ads.AdActivity";
    public static final String SIMPLE_CLASS_NAME = "AdActivity";
    private zzev zzlf;

    private void zzX() {
        if (this.zzlf != null) {
            try {
                this.zzlf.zzX();
            } catch (RemoteException e) {
                zzhx.zzd("Could not forward setContentViewSet to ad overlay:", e);
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.zzlf = zzeu.zzb(this);
        if (this.zzlf == null) {
            zzhx.zzac("Could not create ad overlay.");
            finish();
            return;
        }
        try {
            this.zzlf.onCreate(savedInstanceState);
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onCreate to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            if (this.zzlf != null) {
                this.zzlf.onDestroy();
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onDestroy to ad overlay:", e);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        try {
            if (this.zzlf != null) {
                this.zzlf.onPause();
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onPause to ad overlay:", e);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        try {
            if (this.zzlf != null) {
                this.zzlf.onRestart();
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onRestart to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            if (this.zzlf != null) {
                this.zzlf.onResume();
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onResume to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        try {
            if (this.zzlf != null) {
                this.zzlf.onSaveInstanceState(outState);
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onSaveInstanceState to ad overlay:", e);
            finish();
        }
        super.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        try {
            if (this.zzlf != null) {
                this.zzlf.onStart();
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onStart to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        try {
            if (this.zzlf != null) {
                this.zzlf.onStop();
            }
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward onStop to ad overlay:", e);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        zzX();
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        zzX();
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        super.setContentView(view, params);
        zzX();
    }
}
