package com.google.android.gms.drive.metadata.internal;

import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.UserMetadata;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class zzo extends zzj<UserMetadata> {
    public zzo(String str, int i) {
        super(str, zzbB(str), Collections.emptyList(), i);
    }

    private String zzbA(String str) {
        return zzt(getName(), str);
    }

    private static Collection<String> zzbB(String str) {
        return Arrays.asList(zzt(str, "permissionId"), zzt(str, "displayName"), zzt(str, ShareConstants.WEB_DIALOG_PARAM_PICTURE), zzt(str, "isAuthenticatedUser"), zzt(str, "emailAddress"));
    }

    private static String zzt(String str, String str2) {
        return str + "." + str2;
    }

    @Override // com.google.android.gms.drive.metadata.zza
    protected boolean zzb(DataHolder dataHolder, int i, int i2) {
        return dataHolder.zzba(zzbA("permissionId")) && !dataHolder.zzh(zzbA("permissionId"), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public UserMetadata zzc(DataHolder dataHolder, int i, int i2) {
        String strZzc = dataHolder.zzc(zzbA("permissionId"), i, i2);
        if (strZzc == null) {
            return null;
        }
        String strZzc2 = dataHolder.zzc(zzbA("displayName"), i, i2);
        String strZzc3 = dataHolder.zzc(zzbA(ShareConstants.WEB_DIALOG_PARAM_PICTURE), i, i2);
        Boolean boolValueOf = Boolean.valueOf(dataHolder.zzd(zzbA("isAuthenticatedUser"), i, i2));
        return new UserMetadata(strZzc, strZzc2, strZzc3, boolValueOf.booleanValue(), dataHolder.zzc(zzbA("emailAddress"), i, i2));
    }
}
