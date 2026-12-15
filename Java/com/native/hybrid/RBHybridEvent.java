package com.native.hybrid;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridEvent {
    private String mModuleName;
    private String mName;
    private JSONObject mParams;

    public String getModuleName() {
        return this.mModuleName;
    }

    public void setModuleName(String module) {
        this.mModuleName = module;
    }

    public String getName() {
        return this.mName;
    }

    public void setName(String name) {
        this.mName = name;
    }

    public JSONObject getParams() {
        return this.mParams;
    }

    public void setParams(JSONObject params) {
        this.mParams = params;
    }
}
