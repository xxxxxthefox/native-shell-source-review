package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzvl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Container {
    private final Context mContext;
    private volatile long zzaxB;
    private final String zzaxw;
    private final DataLayer zzaxx;
    private zzco zzaxy;
    private Map<String, FunctionCallMacroCallback> zzaxz = new HashMap();
    private Map<String, FunctionCallTagCallback> zzaxA = new HashMap();
    private volatile String zzaxC = "";

    public interface FunctionCallMacroCallback {
        Object getValue(String str, Map<String, Object> map);
    }

    public interface FunctionCallTagCallback {
        void execute(String str, Map<String, Object> map);
    }

    private class zza implements zzs.zza {
        private zza() {
        }

        @Override // com.google.android.gms.tagmanager.zzs.zza
        public Object zzc(String str, Map<String, Object> map) {
            FunctionCallMacroCallback functionCallMacroCallbackZzcM = Container.this.zzcM(str);
            if (functionCallMacroCallbackZzcM == null) {
                return null;
            }
            return functionCallMacroCallbackZzcM.getValue(str, map);
        }
    }

    private class zzb implements zzs.zza {
        private zzb() {
        }

        @Override // com.google.android.gms.tagmanager.zzs.zza
        public Object zzc(String str, Map<String, Object> map) {
            FunctionCallTagCallback functionCallTagCallbackZzcN = Container.this.zzcN(str);
            if (functionCallTagCallbackZzcN != null) {
                functionCallTagCallbackZzcN.execute(str, map);
            }
            return zzde.zzue();
        }
    }

    Container(Context context, DataLayer dataLayer, String containerId, long lastRefreshTime, com.google.android.gms.internal.zzc.zzj resource) {
        this.mContext = context;
        this.zzaxx = dataLayer;
        this.zzaxw = containerId;
        this.zzaxB = lastRefreshTime;
        zza(resource.zzgs);
        if (resource.zzgr != null) {
            zza(resource.zzgr);
        }
    }

    Container(Context context, DataLayer dataLayer, String containerId, long lastRefreshTime, zzvl.zzc resource) {
        this.mContext = context;
        this.zzaxx = dataLayer;
        this.zzaxw = containerId;
        this.zzaxB = lastRefreshTime;
        zza(resource);
    }

    private void zza(com.google.android.gms.internal.zzc.zzf zzfVar) {
        if (zzfVar == null) {
            throw new NullPointerException();
        }
        try {
            zza(zzvl.zzb(zzfVar));
        } catch (zzvl.zzg e) {
            zzbf.zzZ("Not loading resource: " + zzfVar + " because it is invalid: " + e.toString());
        }
    }

    private void zza(zzvl.zzc zzcVar) {
        this.zzaxC = zzcVar.getVersion();
        zza(new zzco(this.mContext, zzcVar, this.zzaxx, new zza(), new zzb(), zzcP(this.zzaxC)));
    }

    private synchronized void zza(zzco zzcoVar) {
        this.zzaxy = zzcoVar;
    }

    private void zza(com.google.android.gms.internal.zzc.zzi[] zziVarArr) {
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.internal.zzc.zzi zziVar : zziVarArr) {
            arrayList.add(zziVar);
        }
        zzsJ().zzu(arrayList);
    }

    private synchronized zzco zzsJ() {
        return this.zzaxy;
    }

    public boolean getBoolean(String key) {
        zzco zzcoVarZzsJ = zzsJ();
        if (zzcoVarZzsJ == null) {
            zzbf.zzZ("getBoolean called for closed container.");
            return zzde.zzuc().booleanValue();
        }
        try {
            return zzde.zzk(zzcoVarZzsJ.zzdi(key).getObject()).booleanValue();
        } catch (Exception e) {
            zzbf.zzZ("Calling getBoolean() threw an exception: " + e.getMessage() + " Returning default value.");
            return zzde.zzuc().booleanValue();
        }
    }

    public String getContainerId() {
        return this.zzaxw;
    }

    public double getDouble(String key) {
        zzco zzcoVarZzsJ = zzsJ();
        if (zzcoVarZzsJ == null) {
            zzbf.zzZ("getDouble called for closed container.");
            return zzde.zzub().doubleValue();
        }
        try {
            return zzde.zzj(zzcoVarZzsJ.zzdi(key).getObject()).doubleValue();
        } catch (Exception e) {
            zzbf.zzZ("Calling getDouble() threw an exception: " + e.getMessage() + " Returning default value.");
            return zzde.zzub().doubleValue();
        }
    }

    public long getLastRefreshTime() {
        return this.zzaxB;
    }

    public long getLong(String key) {
        zzco zzcoVarZzsJ = zzsJ();
        if (zzcoVarZzsJ == null) {
            zzbf.zzZ("getLong called for closed container.");
            return zzde.zzua().longValue();
        }
        try {
            return zzde.zzi(zzcoVarZzsJ.zzdi(key).getObject()).longValue();
        } catch (Exception e) {
            zzbf.zzZ("Calling getLong() threw an exception: " + e.getMessage() + " Returning default value.");
            return zzde.zzua().longValue();
        }
    }

    public String getString(String key) {
        zzco zzcoVarZzsJ = zzsJ();
        if (zzcoVarZzsJ == null) {
            zzbf.zzZ("getString called for closed container.");
            return zzde.zzue();
        }
        try {
            return zzde.zzg(zzcoVarZzsJ.zzdi(key).getObject());
        } catch (Exception e) {
            zzbf.zzZ("Calling getString() threw an exception: " + e.getMessage() + " Returning default value.");
            return zzde.zzue();
        }
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    public void registerFunctionCallMacroCallback(String customMacroName, FunctionCallMacroCallback customMacroCallback) {
        if (customMacroCallback == null) {
            throw new NullPointerException("Macro handler must be non-null");
        }
        synchronized (this.zzaxz) {
            this.zzaxz.put(customMacroName, customMacroCallback);
        }
    }

    public void registerFunctionCallTagCallback(String customTagName, FunctionCallTagCallback customTagCallback) {
        if (customTagCallback == null) {
            throw new NullPointerException("Tag callback must be non-null");
        }
        synchronized (this.zzaxA) {
            this.zzaxA.put(customTagName, customTagCallback);
        }
    }

    void release() {
        this.zzaxy = null;
    }

    public void unregisterFunctionCallMacroCallback(String customMacroName) {
        synchronized (this.zzaxz) {
            this.zzaxz.remove(customMacroName);
        }
    }

    public void unregisterFunctionCallTagCallback(String customTagName) {
        synchronized (this.zzaxA) {
            this.zzaxA.remove(customTagName);
        }
    }

    FunctionCallMacroCallback zzcM(String str) {
        FunctionCallMacroCallback functionCallMacroCallback;
        synchronized (this.zzaxz) {
            functionCallMacroCallback = this.zzaxz.get(str);
        }
        return functionCallMacroCallback;
    }

    FunctionCallTagCallback zzcN(String str) {
        FunctionCallTagCallback functionCallTagCallback;
        synchronized (this.zzaxA) {
            functionCallTagCallback = this.zzaxA.get(str);
        }
        return functionCallTagCallback;
    }

    void zzcO(String str) {
        zzsJ().zzcO(str);
    }

    zzag zzcP(String str) {
        if (zzca.zztx().zzty().equals(zzca.zza.CONTAINER_DEBUG)) {
        }
        return new zzbn();
    }

    String zzsI() {
        return this.zzaxC;
    }
}
