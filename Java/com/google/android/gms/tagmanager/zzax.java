package com.google.android.gms.tagmanager;

import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class zzax extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.JOINER.toString();
    private static final String zzayC = com.google.android.gms.internal.zzb.ARG0.toString();
    private static final String zzayU = com.google.android.gms.internal.zzb.ITEM_SEPARATOR.toString();
    private static final String zzayV = com.google.android.gms.internal.zzb.KEY_VALUE_SEPARATOR.toString();
    private static final String zzayW = com.google.android.gms.internal.zzb.ESCAPE.toString();

    private enum zza {
        NONE,
        URL,
        BACKSLASH
    }

    public zzax() {
        super(ID, zzayC);
    }

    private String zza(String str, zza zzaVar, Set<Character> set) {
        switch (zzaVar) {
            case URL:
                try {
                    return zzdi.zzdv(str);
                } catch (UnsupportedEncodingException e) {
                    zzbf.zzb("Joiner: unsupported encoding", e);
                    return str;
                }
            case BACKSLASH:
                String strReplace = str.replace("\\", "\\\\");
                Iterator<Character> it = set.iterator();
                while (true) {
                    String str2 = strReplace;
                    if (!it.hasNext()) {
                        return str2;
                    }
                    String string = it.next().toString();
                    strReplace = str2.replace(string, "\\" + string);
                }
                break;
            default:
                return str;
        }
    }

    private void zza(StringBuilder sb, String str, zza zzaVar, Set<Character> set) {
        sb.append(zza(str, zzaVar, set));
    }

    private void zza(Set<Character> set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        HashSet hashSet;
        zza zzaVar;
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzayC);
        if (zzaVar2 == null) {
            return zzde.zzuf();
        }
        com.google.android.gms.internal.zzd.zza zzaVar3 = map.get(zzayU);
        String strZzg = zzaVar3 != null ? zzde.zzg(zzaVar3) : "";
        com.google.android.gms.internal.zzd.zza zzaVar4 = map.get(zzayV);
        String strZzg2 = zzaVar4 != null ? zzde.zzg(zzaVar4) : "=";
        zza zzaVar5 = zza.NONE;
        com.google.android.gms.internal.zzd.zza zzaVar6 = map.get(zzayW);
        if (zzaVar6 != null) {
            String strZzg3 = zzde.zzg(zzaVar6);
            if ("url".equals(strZzg3)) {
                zzaVar = zza.URL;
                hashSet = null;
            } else {
                if (!"backslash".equals(strZzg3)) {
                    zzbf.zzZ("Joiner: unsupported escape type: " + strZzg3);
                    return zzde.zzuf();
                }
                zzaVar = zza.BACKSLASH;
                hashSet = new HashSet();
                zza(hashSet, strZzg);
                zza(hashSet, strZzg2);
                hashSet.remove('\\');
            }
        } else {
            hashSet = null;
            zzaVar = zzaVar5;
        }
        StringBuilder sb = new StringBuilder();
        switch (zzaVar2.type) {
            case 2:
                boolean z = true;
                com.google.android.gms.internal.zzd.zza[] zzaVarArr = zzaVar2.zzgw;
                int length = zzaVarArr.length;
                int i = 0;
                while (i < length) {
                    com.google.android.gms.internal.zzd.zza zzaVar7 = zzaVarArr[i];
                    if (!z) {
                        sb.append(strZzg);
                    }
                    zza(sb, zzde.zzg(zzaVar7), zzaVar, hashSet);
                    i++;
                    z = false;
                }
                break;
            case 3:
                for (int i2 = 0; i2 < zzaVar2.zzgx.length; i2++) {
                    if (i2 > 0) {
                        sb.append(strZzg);
                    }
                    String strZzg4 = zzde.zzg(zzaVar2.zzgx[i2]);
                    String strZzg5 = zzde.zzg(zzaVar2.zzgy[i2]);
                    zza(sb, strZzg4, zzaVar, hashSet);
                    sb.append(strZzg2);
                    zza(sb, strZzg5, zzaVar, hashSet);
                }
                break;
            default:
                zza(sb, zzde.zzg(zzaVar2), zzaVar, hashSet);
                break;
        }
        return zzde.zzx(sb.toString());
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
