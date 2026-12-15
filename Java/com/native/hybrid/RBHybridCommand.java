package com.native.hybrid;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridCommand {
    private String mCallbackID;
    private String mFunctionName;
    private String mModuleID;
    private WeakReference<RBHybridWebView> mOriginWebView;
    private JSONObject mParams;

    public RBHybridCommand(WeakReference<RBHybridWebView> origin) {
        this.mOriginWebView = origin;
    }

    public String getModuleID() {
        return this.mModuleID;
    }

    public void setModuleID(String moduleID) {
        this.mModuleID = moduleID;
    }

    public String getFunctionName() {
        return this.mFunctionName;
    }

    public void setFunctionName(String functionName) {
        this.mFunctionName = functionName;
    }

    public JSONObject getParams() {
        return this.mParams;
    }

    public void setParams(JSONObject params) {
        this.mParams = params;
    }

    public String getCallbackID() {
        return this.mCallbackID;
    }

    public void setCallbackID(String callbackID) {
        this.mCallbackID = callbackID;
    }

    public Context getContext() {
        return this.mOriginWebView.get().getContext();
    }

    public void executeCallback(boolean success, JSONObject params) {
        this.mOriginWebView.get().executeNativeCallback(this.mCallbackID, success, params);
    }
}
