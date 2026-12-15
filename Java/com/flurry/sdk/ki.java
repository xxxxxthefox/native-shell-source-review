package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, String> f363a = new HashMap<>();

    public void a(String str, String str2) {
        if (str != null) {
            this.f363a.put(str, str2);
        }
    }

    public String a(String str) {
        if (str == null) {
            return null;
        }
        return this.f363a.get(str);
    }

    public int a() {
        return this.f363a.size();
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        Set<Map.Entry<String, String>> setEntrySet = this.f363a.entrySet();
        if (setEntrySet.size() > 0) {
            for (Map.Entry<String, String> entry : setEntrySet) {
                sb.append(lp.c(entry.getKey()));
                sb.append("=");
                sb.append(lp.c(entry.getValue()));
                sb.append("&");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ki)) {
            return false;
        }
        ki kiVar = (ki) obj;
        if (kiVar.a() != a()) {
            return false;
        }
        for (Map.Entry<String, String> entry : this.f363a.entrySet()) {
            String value = entry.getValue();
            String strA = kiVar.a(entry.getKey());
            if (value != strA && (value == null || !value.equals(strA))) {
                return false;
            }
        }
        return true;
    }
}
