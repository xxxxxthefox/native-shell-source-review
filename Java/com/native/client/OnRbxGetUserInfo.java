package com.native.client;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class OnRbxGetUserInfo {
    public boolean wasFbConnected;

    public abstract void onResponse();

    public OnRbxGetUserInfo(boolean oldFb) {
        this.wasFbConnected = oldFb;
    }
}
