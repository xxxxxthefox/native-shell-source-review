package com.google.android.gms.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzi extends zzh {
    private static Method zzkA;
    private static Method zzkB;
    private static Method zzkC;
    private static Method zzkD;
    private static Method zzkE;
    private static Method zzkF;
    private static Method zzkG;
    private static Method zzkH;
    private static String zzkI;
    private static String zzkJ;
    private static String zzkK;
    private static zzo zzkL;
    private static Method zzkz;
    private static long startTime = 0;
    static boolean zzkM = false;

    static class zza extends Exception {
        public zza() {
        }

        public zza(Throwable th) {
            super(th);
        }
    }

    protected zzi(Context context, zzm zzmVar, zzn zznVar) {
        super(context, zzmVar, zznVar);
    }

    static String zza(Context context, zzm zzmVar) throws zza {
        if (zzkJ != null) {
            return zzkJ;
        }
        if (zzkC == null) {
            throw new zza();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) zzkC.invoke(null, context);
            if (byteBuffer == null) {
                throw new zza();
            }
            zzkJ = zzmVar.zza(byteBuffer.array(), true);
            return zzkJ;
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    static ArrayList<Long> zza(MotionEvent motionEvent, DisplayMetrics displayMetrics) throws zza {
        if (zzkD == null || motionEvent == null) {
            throw new zza();
        }
        try {
            return (ArrayList) zzkD.invoke(null, motionEvent, displayMetrics);
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    protected static synchronized void zza(String str, Context context, zzm zzmVar) {
        if (!zzkM) {
            try {
                zzkL = new zzo(zzmVar, null);
                zzkI = str;
                zzg(context);
                startTime = zzw().longValue();
                zzkM = true;
            } catch (zza e) {
            } catch (UnsupportedOperationException e2) {
            }
        }
    }

    static String zzb(Context context, zzm zzmVar) throws zza {
        if (zzkK != null) {
            return zzkK;
        }
        if (zzkF == null) {
            throw new zza();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) zzkF.invoke(null, context);
            if (byteBuffer == null) {
                throw new zza();
            }
            zzkK = zzmVar.zza(byteBuffer.array(), true);
            return zzkK;
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    private static String zzb(byte[] bArr, String str) throws zza {
        try {
            return new String(zzkL.zzc(bArr, str), "UTF-8");
        } catch (zzo.zza e) {
            throw new zza(e);
        } catch (UnsupportedEncodingException e2) {
            throw new zza(e2);
        }
    }

    static String zzd(Context context) throws zza {
        if (zzkE == null) {
            throw new zza();
        }
        try {
            String str = (String) zzkE.invoke(null, context);
            if (str == null) {
                throw new zza();
            }
            return str;
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    static ArrayList<Long> zze(Context context) throws zza {
        if (zzkG == null) {
            throw new zza();
        }
        try {
            ArrayList<Long> arrayList = (ArrayList) zzkG.invoke(null, context);
            if (arrayList == null || arrayList.size() != 2) {
                throw new zza();
            }
            return arrayList;
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    static int[] zzf(Context context) throws zza {
        if (zzkH == null) {
            throw new zza();
        }
        try {
            return (int[]) zzkH.invoke(null, context);
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    private static void zzg(Context context) throws zza {
        try {
            byte[] bArrZzb = zzkL.zzb(zzq.getKey());
            byte[] bArrZzc = zzkL.zzc(bArrZzb, zzq.zzE());
            File cacheDir = context.getCacheDir();
            if (cacheDir == null && (cacheDir = context.getDir("dex", 0)) == null) {
                throw new zza();
            }
            File file = cacheDir;
            File fileCreateTempFile = File.createTempFile("ads", ".jar", file);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(bArrZzc, 0, bArrZzc.length);
            fileOutputStream.close();
            try {
                DexClassLoader dexClassLoader = new DexClassLoader(fileCreateTempFile.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
                Class clsLoadClass = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzH()));
                Class clsLoadClass2 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzT()));
                Class clsLoadClass3 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzN()));
                Class clsLoadClass4 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzL()));
                Class clsLoadClass5 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzV()));
                Class clsLoadClass6 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzJ()));
                Class clsLoadClass7 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzR()));
                Class clsLoadClass8 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzP()));
                Class clsLoadClass9 = dexClassLoader.loadClass(zzb(bArrZzb, zzq.zzF()));
                zzkz = clsLoadClass.getMethod(zzb(bArrZzb, zzq.zzI()), new Class[0]);
                zzkA = clsLoadClass2.getMethod(zzb(bArrZzb, zzq.zzU()), new Class[0]);
                zzkB = clsLoadClass3.getMethod(zzb(bArrZzb, zzq.zzO()), new Class[0]);
                zzkC = clsLoadClass4.getMethod(zzb(bArrZzb, zzq.zzM()), Context.class);
                zzkD = clsLoadClass5.getMethod(zzb(bArrZzb, zzq.zzW()), MotionEvent.class, DisplayMetrics.class);
                zzkE = clsLoadClass6.getMethod(zzb(bArrZzb, zzq.zzK()), Context.class);
                zzkF = clsLoadClass7.getMethod(zzb(bArrZzb, zzq.zzS()), Context.class);
                zzkG = clsLoadClass8.getMethod(zzb(bArrZzb, zzq.zzQ()), Context.class);
                zzkH = clsLoadClass9.getMethod(zzb(bArrZzb, zzq.zzG()), Context.class);
            } finally {
                String name = fileCreateTempFile.getName();
                fileCreateTempFile.delete();
                new File(file, name.replace(".jar", ".dex")).delete();
            }
        } catch (zzo.zza e) {
            throw new zza(e);
        } catch (FileNotFoundException e2) {
            throw new zza(e2);
        } catch (IOException e3) {
            throw new zza(e3);
        } catch (ClassNotFoundException e4) {
            throw new zza(e4);
        } catch (NoSuchMethodException e5) {
            throw new zza(e5);
        } catch (NullPointerException e6) {
            throw new zza(e6);
        }
    }

    static String zzv() throws zza {
        if (zzkI == null) {
            throw new zza();
        }
        return zzkI;
    }

    static Long zzw() throws zza {
        if (zzkz == null) {
            throw new zza();
        }
        try {
            return (Long) zzkz.invoke(null, new Object[0]);
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    static String zzx() throws zza {
        if (zzkB == null) {
            throw new zza();
        }
        try {
            return (String) zzkB.invoke(null, new Object[0]);
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    static Long zzy() throws zza {
        if (zzkA == null) {
            throw new zza();
        }
        try {
            return (Long) zzkA.invoke(null, new Object[0]);
        } catch (IllegalAccessException e) {
            throw new zza(e);
        } catch (InvocationTargetException e2) {
            throw new zza(e2);
        }
    }

    @Override // com.google.android.gms.internal.zzh
    protected void zzb(Context context) {
        try {
            try {
                zza(1, zzx());
            } catch (zza e) {
            }
            try {
                zza(2, zzv());
            } catch (zza e2) {
            }
            try {
                long jLongValue = zzw().longValue();
                zza(25, jLongValue);
                if (startTime != 0) {
                    zza(17, jLongValue - startTime);
                    zza(23, startTime);
                }
            } catch (zza e3) {
            }
            try {
                ArrayList<Long> arrayListZze = zze(context);
                zza(31, arrayListZze.get(0).longValue());
                zza(32, arrayListZze.get(1).longValue());
            } catch (zza e4) {
            }
            try {
                zza(33, zzy().longValue());
            } catch (zza e5) {
            }
            try {
                zza(27, zza(context, this.zzkx));
            } catch (zza e6) {
            }
            try {
                zza(29, zzb(context, this.zzkx));
            } catch (zza e7) {
            }
            try {
                int[] iArrZzf = zzf(context);
                zza(5, iArrZzf[0]);
                zza(6, iArrZzf[1]);
            } catch (zza e8) {
            }
        } catch (IOException e9) {
        }
    }

    @Override // com.google.android.gms.internal.zzh
    protected void zzc(Context context) {
        try {
            try {
                zza(2, zzv());
            } catch (zza e) {
            }
            try {
                zza(1, zzx());
            } catch (zza e2) {
            }
            try {
                zza(25, zzw().longValue());
            } catch (zza e3) {
            }
            try {
                ArrayList<Long> arrayListZza = zza(this.zzkv, this.zzkw);
                zza(14, arrayListZza.get(0).longValue());
                zza(15, arrayListZza.get(1).longValue());
                if (arrayListZza.size() >= 3) {
                    zza(16, arrayListZza.get(2).longValue());
                }
            } catch (zza e4) {
            }
        } catch (IOException e5) {
        }
    }
}
