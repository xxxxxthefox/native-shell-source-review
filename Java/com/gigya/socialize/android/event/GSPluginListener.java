package com.gigya.socialize.android.event;

import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSPluginFragment;

/* JADX INFO: loaded from: classes.dex */
public interface GSPluginListener {
    void onError(GSPluginFragment gSPluginFragment, GSObject gSObject);

    void onEvent(GSPluginFragment gSPluginFragment, GSObject gSObject);

    void onLoad(GSPluginFragment gSPluginFragment, GSObject gSObject);
}
