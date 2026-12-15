package com.google.android.gms.analytics;

import android.content.Context;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.internal.zzra;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
class zzk implements zzq {
    private final zzra zzAM;
    private volatile String zzBC;
    private Future<String> zzBD;

    protected zzk(zzra zzraVar) {
        com.google.android.gms.common.internal.zzx.zzl(zzraVar);
        this.zzAM = zzraVar;
        this.zzBD = zzraVar.zza(new Callable<String>() { // from class: com.google.android.gms.analytics.zzk.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: zzfA, reason: merged with bridge method [inline-methods] */
            public String call() throws Exception {
                return zzk.this.zzfx();
            }
        });
    }

    /* JADX INFO: Removed unreachable split cross block B:70:0x002e */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    protected static String zzC(Context context) throws Throwable {
        ?? r2;
        Throwable th;
        FileInputStream fileInputStreamOpenFileInput;
        FileInputStream fileInputStream;
        String str = null;
        com.google.android.gms.common.internal.zzx.zzbe("ClientId should be loaded from worker thread");
        try {
            try {
                fileInputStreamOpenFileInput = context.openFileInput("gaClientId");
                try {
                    byte[] bArr = new byte[36];
                    int i = fileInputStreamOpenFileInput.read(bArr, 0, bArr.length);
                    if (fileInputStreamOpenFileInput.available() > 0) {
                        zzae.zzZ("clientId file seems corrupted, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                        r2 = fileInputStreamOpenFileInput;
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                                r2 = fileInputStreamOpenFileInput;
                            } catch (IOException e) {
                                StringBuilder sbAppend = new StringBuilder().append("Failed to close clientId reading stream: ");
                                zzae.zzZ(sbAppend.append(e).toString());
                                r2 = sbAppend;
                            }
                        }
                    } else if (i < 14) {
                        zzae.zzZ("clientId file seems empty, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                        r2 = fileInputStreamOpenFileInput;
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                                r2 = fileInputStreamOpenFileInput;
                            } catch (IOException e2) {
                                StringBuilder sbAppend2 = new StringBuilder().append("Failed to close clientId reading stream: ");
                                zzae.zzZ(sbAppend2.append(e2).toString());
                                r2 = sbAppend2;
                            }
                        }
                    } else {
                        fileInputStreamOpenFileInput.close();
                        String str2 = new String(bArr, 0, i);
                        zzae.zzab("Loaded client id from disk.");
                        Object obj = fileInputStreamOpenFileInput;
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                                obj = fileInputStreamOpenFileInput;
                            } catch (IOException e3) {
                                StringBuilder sbAppend3 = new StringBuilder().append("Failed to close clientId reading stream: ");
                                zzae.zzZ(sbAppend3.append(e3).toString());
                                obj = sbAppend3;
                            }
                        }
                        str = str2;
                        r2 = obj;
                    }
                } catch (FileNotFoundException e4) {
                    fileInputStream = fileInputStreamOpenFileInput;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            zzae.zzZ("Failed to close clientId reading stream: " + e5);
                        }
                    }
                    return str;
                } catch (IOException e6) {
                    zzae.zzZ("Error reading clientId file, deleting it.");
                    context.deleteFile("gaClientId");
                    r2 = fileInputStreamOpenFileInput;
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                            r2 = fileInputStreamOpenFileInput;
                        } catch (IOException e7) {
                            StringBuilder sbAppend4 = new StringBuilder().append("Failed to close clientId reading stream: ");
                            zzae.zzZ(sbAppend4.append(e7).toString());
                            r2 = sbAppend4;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (IOException e8) {
                        zzae.zzZ("Failed to close clientId reading stream: " + e8);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e9) {
            fileInputStream = null;
        } catch (IOException e10) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th3) {
            r2 = 0;
            th = th3;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzf(Context context, String str) {
        boolean z = false;
        com.google.android.gms.common.internal.zzx.zzbn(str);
        com.google.android.gms.common.internal.zzx.zzbe("ClientId should be saved from worker thread");
        FileOutputStream fileOutputStreamOpenFileOutput = 0;
        fileOutputStreamOpenFileOutput = 0;
        fileOutputStreamOpenFileOutput = 0;
        try {
            zzae.zzab("Storing clientId.");
            fileOutputStreamOpenFileOutput = context.openFileOutput("gaClientId", 0);
            fileOutputStreamOpenFileOutput.write(str.getBytes());
            z = true;
            fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
        } catch (IOException e) {
            zzae.zzZ("Error writing to clientId file.");
            fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
        } catch (FileNotFoundException e2) {
            zzae.zzZ("Error creating clientId file.");
            fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
        } finally {
            if (fileOutputStreamOpenFileOutput != 0) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e3) {
                    zzae.zzZ("Failed to close clientId writing stream: " + e3);
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String zzfy() {
        String strZzfz = zzfz();
        try {
            return !zzf(this.zzAM.getContext(), strZzfz) ? AppEventsConstants.EVENT_PARAM_VALUE_NO : strZzfz;
        } catch (Exception e) {
            zzae.zzZ("Error saving clientId file: " + e);
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
    }

    @Override // com.google.android.gms.analytics.zzq
    public String getValue(String field) {
        if ("&cid".equals(field)) {
            return zzfv();
        }
        return null;
    }

    public boolean zzaj(String str) {
        return "&cid".equals(str);
    }

    protected String zzfv() {
        String str;
        synchronized (this) {
            if (this.zzBD != null) {
                try {
                    this.zzBC = this.zzBD.get();
                } catch (InterruptedException e) {
                    zzae.zzZ("Exception while waiting for clientId: " + e);
                    this.zzBC = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                } catch (ExecutionException e2) {
                    zzae.zzZ("Exception while waiting for clientId: " + e2);
                    this.zzBC = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
                zzae.zzab("Loaded clientId");
                this.zzBD = null;
                str = this.zzBC;
            } else {
                str = this.zzBC;
            }
            throw th;
        }
        return str;
    }

    String zzfw() {
        synchronized (this) {
            this.zzBC = null;
            this.zzBD = this.zzAM.zza(new Callable<String>() { // from class: com.google.android.gms.analytics.zzk.2
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: zzfA, reason: merged with bridge method [inline-methods] */
                public String call() throws Exception {
                    return zzk.this.zzfy();
                }
            });
        }
        return zzfv();
    }

    String zzfx() throws Throwable {
        String strZzC = zzC(this.zzAM.getContext());
        return strZzC == null ? zzfy() : strZzC;
    }

    protected String zzfz() {
        return UUID.randomUUID().toString().toLowerCase();
    }
}
