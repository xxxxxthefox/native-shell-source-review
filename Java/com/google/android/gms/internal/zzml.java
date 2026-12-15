package com.google.android.gms.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.DriveId;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class zzml extends com.google.android.gms.drive.metadata.internal.zzj<DriveId> {
    public static final zzml zzWj = new zzml();

    private zzml() {
        super("driveId", Arrays.asList("sqlId", "resourceId"), Arrays.asList("dbInstanceId"), 4100000);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public DriveId zzc(DataHolder dataHolder, int i, int i2) {
        long j = dataHolder.zziu().getLong("dbInstanceId");
        int i3 = DriveFolder.MIME_TYPE.equals(dataHolder.zzc(zzmi.zzVM.getName(), i, i2)) ? 1 : 0;
        String strZzc = dataHolder.zzc("resourceId", i, i2);
        if (strZzc != null && strZzc.startsWith("generated-android-")) {
            strZzc = null;
        }
        return new DriveId(strZzc, Long.valueOf(dataHolder.zza("sqlId", i, i2)).longValue(), j, i3);
    }
}
