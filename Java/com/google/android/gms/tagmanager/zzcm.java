package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.internal.zzvd;
import com.google.android.gms.internal.zzvl;
import com.google.android.gms.internal.zzwx;
import com.google.android.gms.internal.zzwy;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
class zzcm implements zzo.zzf {
    private final Context mContext;
    private final String zzaxw;
    private zzbe<zzvd.zza> zzazN;
    private final ExecutorService zzazT = Executors.newSingleThreadExecutor();

    zzcm(Context context, String str) {
        this.mContext = context;
        this.zzaxw = str;
    }

    private zzvl.zzc zza(ByteArrayOutputStream byteArrayOutputStream) {
        try {
            return zzay.zzdd(byteArrayOutputStream.toString("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            zzbf.zzY("Failed to convert binary resource to string for JSON parsing; the file format is not UTF-8 format.");
            return null;
        } catch (JSONException e2) {
            zzbf.zzac("Failed to extract the container from the resource file. Resource is a UTF-8 encoded string but doesn't contain a JSON container");
            return null;
        }
    }

    private void zzd(zzvd.zza zzaVar) throws IllegalArgumentException {
        if (zzaVar.zzgs == null && zzaVar.zzaBL == null) {
            throw new IllegalArgumentException("Resource and SupplementedResource are NULL.");
        }
    }

    private zzvl.zzc zzl(byte[] bArr) {
        try {
            zzvl.zzc zzcVarZzb = zzvl.zzb(com.google.android.gms.internal.zzc.zzf.zza(bArr));
            if (zzcVarZzb == null) {
                return zzcVarZzb;
            }
            zzbf.zzab("The container was successfully loaded from the resource (using binary file)");
            return zzcVarZzb;
        } catch (zzvl.zzg e) {
            zzbf.zzac("The resource file is invalid. The container from the binary file is invalid");
            return null;
        } catch (zzwx e2) {
            zzbf.zzZ("The resource file is corrupted. The container cannot be extracted from the binary file");
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public synchronized void release() {
        this.zzazT.shutdown();
    }

    @Override // com.google.android.gms.tagmanager.zzo.zzf
    public void zza(zzbe<zzvd.zza> zzbeVar) {
        this.zzazN = zzbeVar;
    }

    @Override // com.google.android.gms.tagmanager.zzo.zzf
    public void zzb(final zzvd.zza zzaVar) {
        this.zzazT.execute(new Runnable() { // from class: com.google.android.gms.tagmanager.zzcm.2
            @Override // java.lang.Runnable
            public void run() {
                zzcm.this.zzc(zzaVar);
            }
        });
    }

    boolean zzc(zzvd.zza zzaVar) {
        boolean z = false;
        File fileZztG = zztG();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileZztG);
            try {
                fileOutputStream.write(zzwy.zzf(zzaVar));
                z = true;
            } catch (IOException e) {
                zzbf.zzac("Error writing resource to disk. Removing resource from disk.");
                fileZztG.delete();
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    zzbf.zzac("error closing stream for writing resource to disk");
                }
            }
        } catch (FileNotFoundException e3) {
            zzbf.zzZ("Error opening resource file for writing");
        }
        return z;
    }

    @Override // com.google.android.gms.tagmanager.zzo.zzf
    public zzvl.zzc zzhc(int i) {
        try {
            InputStream inputStreamOpenRawResource = this.mContext.getResources().openRawResource(i);
            zzbf.zzab("Attempting to load a container from the resource ID " + i + " (" + this.mContext.getResources().getResourceName(i) + ")");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzvl.zzc(inputStreamOpenRawResource, byteArrayOutputStream);
                zzvl.zzc zzcVarZza = zza(byteArrayOutputStream);
                if (zzcVarZza != null) {
                    zzbf.zzab("The container was successfully loaded from the resource (using JSON file format)");
                } else {
                    zzcVarZza = zzl(byteArrayOutputStream.toByteArray());
                }
                return zzcVarZza;
            } catch (IOException e) {
                zzbf.zzac("Error reading the default container with resource ID " + i + " (" + this.mContext.getResources().getResourceName(i) + ")");
                return null;
            }
        } catch (Resources.NotFoundException e2) {
            zzbf.zzac("Failed to load the container. No default container resource found with the resource ID " + i);
            return null;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzo.zzf
    public void zzsS() {
        this.zzazT.execute(new Runnable() { // from class: com.google.android.gms.tagmanager.zzcm.1
            @Override // java.lang.Runnable
            public void run() {
                zzcm.this.zztF();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    /* JADX WARN: Multi-variable type inference failed */
    void zztF() {
        boolean zEquals;
        FileInputStream fileInputStream;
        if (this.zzazN == null) {
            throw new IllegalStateException("Callback must be set before execute");
        }
        this.zzazN.zzsR();
        zzbf.zzab("Attempting to load resource from disk");
        if (zzca.zztx().zzty() != zzca.zza.CONTAINER) {
            zzca.zza zzaVarZzty = zzca.zztx().zzty();
            zzca.zza zzaVar = zzca.zza.CONTAINER_DEBUG;
            fileInputStream = zzaVar;
            if (zzaVarZzty == zzaVar) {
                String str = this.zzaxw;
                String containerId = zzca.zztx().getContainerId();
                zEquals = str.equals(containerId);
                fileInputStream = containerId;
                if (zEquals) {
                    this.zzazN.zza(zzbe.zza.NOT_AVAILABLE);
                    return;
                }
            }
        } else {
            String str2 = this.zzaxw;
            String containerId2 = zzca.zztx().getContainerId();
            zEquals = str2.equals(containerId2);
            fileInputStream = containerId2;
            if (zEquals) {
                this.zzazN.zza(zzbe.zza.NOT_AVAILABLE);
                return;
            }
        }
        try {
            try {
                fileInputStream = new FileInputStream(zztG());
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    zzvl.zzc(fileInputStream, byteArrayOutputStream);
                    zzvd.zza zzaVarZzm = zzvd.zza.zzm(byteArrayOutputStream.toByteArray());
                    zzd(zzaVarZzm);
                    this.zzazN.zzo(zzaVarZzm);
                    try {
                        fileInputStream.close();
                    } catch (IOException e) {
                        zzbf.zzac("Error closing stream for reading resource from disk");
                    }
                } catch (IOException e2) {
                    this.zzazN.zza(zzbe.zza.IO_ERROR);
                    zzbf.zzac("Failed to read the resource from disk");
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        zzbf.zzac("Error closing stream for reading resource from disk");
                    }
                } catch (IllegalArgumentException e4) {
                    this.zzazN.zza(zzbe.zza.IO_ERROR);
                    zzbf.zzac("Failed to read the resource from disk. The resource is inconsistent");
                    try {
                        fileInputStream.close();
                    } catch (IOException e5) {
                        zzbf.zzac("Error closing stream for reading resource from disk");
                    }
                }
                zzbf.zzab("The Disk resource was successfully read.");
            } catch (FileNotFoundException e6) {
                zzbf.zzY("Failed to find the resource in the disk");
                this.zzazN.zza(zzbe.zza.NOT_AVAILABLE);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (IOException e7) {
                zzbf.zzac("Error closing stream for reading resource from disk");
            }
            throw th;
        }
    }

    File zztG() {
        return new File(this.mContext.getDir("google_tagmanager", 0), "resource_" + this.zzaxw);
    }
}
