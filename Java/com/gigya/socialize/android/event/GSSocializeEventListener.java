package com.gigya.socialize.android.event;

import com.gigya.socialize.GSObject;

/* JADX INFO: loaded from: classes.dex */
public interface GSSocializeEventListener {
    void onConnectionAdded(String str, GSObject gSObject, Object obj);

    void onConnectionRemoved(String str, Object obj);

    void onLogin(String str, GSObject gSObject, Object obj);

    void onLogout(Object obj);
}
