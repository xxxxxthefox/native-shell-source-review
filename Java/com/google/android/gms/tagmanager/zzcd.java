package com.google.android.gms.tagmanager;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
class zzcd extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.REGEX_GROUP.toString();
    private static final String zzazH = com.google.android.gms.internal.zzb.ARG0.toString();
    private static final String zzazI = com.google.android.gms.internal.zzb.ARG1.toString();
    private static final String zzazJ = com.google.android.gms.internal.zzb.IGNORE_CASE.toString();
    private static final String zzazK = com.google.android.gms.internal.zzb.GROUP.toString();

    public zzcd() {
        super(ID, zzazH, zzazI);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        int iIntValue;
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzazH);
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzazI);
        if (zzaVar == null || zzaVar == zzde.zzuf() || zzaVar2 == null || zzaVar2 == zzde.zzuf()) {
            return zzde.zzuf();
        }
        int i = zzde.zzk(map.get(zzazJ)).booleanValue() ? 66 : 64;
        com.google.android.gms.internal.zzd.zza zzaVar3 = map.get(zzazK);
        if (zzaVar3 != null) {
            Long lZzi = zzde.zzi(zzaVar3);
            if (lZzi == zzde.zzua()) {
                return zzde.zzuf();
            }
            iIntValue = lZzi.intValue();
            if (iIntValue < 0) {
                return zzde.zzuf();
            }
        } else {
            iIntValue = 1;
        }
        try {
            String strZzg = zzde.zzg(zzaVar);
            String strGroup = null;
            Matcher matcher = Pattern.compile(zzde.zzg(zzaVar2), i).matcher(strZzg);
            if (matcher.find() && matcher.groupCount() >= iIntValue) {
                strGroup = matcher.group(iIntValue);
            }
            return strGroup == null ? zzde.zzuf() : zzde.zzx(strGroup);
        } catch (PatternSyntaxException e) {
            return zzde.zzuf();
        }
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
