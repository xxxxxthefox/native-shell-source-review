package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class zza<T extends LifecycleDelegate> {
    private T zzXN;
    private Bundle zzXO;
    private LinkedList<InterfaceC0050zza> zzXP;
    private final zzf<T> zzXQ = (zzf<T>) new zzf<T>() { // from class: com.google.android.gms.dynamic.zza.1
        @Override // com.google.android.gms.dynamic.zzf
        public void zza(T t) {
            zza.this.zzXN = t;
            Iterator it = zza.this.zzXP.iterator();
            while (it.hasNext()) {
                ((InterfaceC0050zza) it.next()).zzb(zza.this.zzXN);
            }
            zza.this.zzXP.clear();
            zza.this.zzXO = null;
        }
    };

    /* JADX INFO: renamed from: com.google.android.gms.dynamic.zza$zza, reason: collision with other inner class name */
    private interface InterfaceC0050zza {
        int getState();

        void zzb(LifecycleDelegate lifecycleDelegate);
    }

    private void zza(Bundle bundle, InterfaceC0050zza interfaceC0050zza) {
        if (this.zzXN != null) {
            interfaceC0050zza.zzb(this.zzXN);
            return;
        }
        if (this.zzXP == null) {
            this.zzXP = new LinkedList<>();
        }
        this.zzXP.add(interfaceC0050zza);
        if (bundle != null) {
            if (this.zzXO == null) {
                this.zzXO = (Bundle) bundle.clone();
            } else {
                this.zzXO.putAll(bundle);
            }
        }
        zza(this.zzXQ);
    }

    public static void zzb(FrameLayout frameLayout) {
        final Context context = frameLayout.getContext();
        final int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context);
        String strZze = GooglePlayServicesUtil.zze(context, iIsGooglePlayServicesAvailable);
        String strZzf = GooglePlayServicesUtil.zzf(context, iIsGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strZze);
        linearLayout.addView(textView);
        if (strZzf != null) {
            Button button = new Button(context);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strZzf);
            linearLayout.addView(button);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.dynamic.zza.5
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    context.startActivity(GooglePlayServicesUtil.zzan(iIsGooglePlayServicesAvailable));
                }
            });
        }
    }

    private void zzdd(int i) {
        while (!this.zzXP.isEmpty() && this.zzXP.getLast().getState() >= i) {
            this.zzXP.removeLast();
        }
    }

    public void onCreate(final Bundle savedInstanceState) {
        zza(savedInstanceState, new InterfaceC0050zza() { // from class: com.google.android.gms.dynamic.zza.3
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public int getState() {
                return 1;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.zzXN.onCreate(savedInstanceState);
            }
        });
    }

    public View onCreateView(final LayoutInflater inflater, final ViewGroup container, final Bundle savedInstanceState) {
        final FrameLayout frameLayout = new FrameLayout(inflater.getContext());
        zza(savedInstanceState, new InterfaceC0050zza() { // from class: com.google.android.gms.dynamic.zza.4
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public int getState() {
                return 2;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                frameLayout.removeAllViews();
                frameLayout.addView(zza.this.zzXN.onCreateView(inflater, container, savedInstanceState));
            }
        });
        if (this.zzXN == null) {
            zza(frameLayout);
        }
        return frameLayout;
    }

    public void onDestroy() {
        if (this.zzXN != null) {
            this.zzXN.onDestroy();
        } else {
            zzdd(1);
        }
    }

    public void onDestroyView() {
        if (this.zzXN != null) {
            this.zzXN.onDestroyView();
        } else {
            zzdd(2);
        }
    }

    public void onInflate(final Activity activity, final Bundle attrs, final Bundle savedInstanceState) {
        zza(savedInstanceState, new InterfaceC0050zza() { // from class: com.google.android.gms.dynamic.zza.2
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public int getState() {
                return 0;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.zzXN.onInflate(activity, attrs, savedInstanceState);
            }
        });
    }

    public void onLowMemory() {
        if (this.zzXN != null) {
            this.zzXN.onLowMemory();
        }
    }

    public void onPause() {
        if (this.zzXN != null) {
            this.zzXN.onPause();
        } else {
            zzdd(5);
        }
    }

    public void onResume() {
        zza((Bundle) null, new InterfaceC0050zza() { // from class: com.google.android.gms.dynamic.zza.7
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public int getState() {
                return 5;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.zzXN.onResume();
            }
        });
    }

    public void onSaveInstanceState(Bundle outState) {
        if (this.zzXN != null) {
            this.zzXN.onSaveInstanceState(outState);
        } else if (this.zzXO != null) {
            outState.putAll(this.zzXO);
        }
    }

    public void onStart() {
        zza((Bundle) null, new InterfaceC0050zza() { // from class: com.google.android.gms.dynamic.zza.6
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public int getState() {
                return 4;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0050zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.zzXN.onStart();
            }
        });
    }

    public void onStop() {
        if (this.zzXN != null) {
            this.zzXN.onStop();
        } else {
            zzdd(4);
        }
    }

    protected void zza(FrameLayout frameLayout) {
        zzb(frameLayout);
    }

    protected abstract void zza(zzf<T> zzfVar);

    public T zzlg() {
        return this.zzXN;
    }
}
