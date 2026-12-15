package com.google.android.gms.internal;

import com.facebook.share.internal.ShareConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzvo {
    private String zzaya = "https://www.google-analytics.com";

    private String zzdv(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
        } catch (UnsupportedEncodingException e) {
            com.google.android.gms.tagmanager.zzbf.zzZ("Cannot encode the string: " + str);
            return "";
        }
    }

    public void zzdx(String str) {
        this.zzaya = str;
        com.google.android.gms.tagmanager.zzbf.zzaa("The Ctfe server endpoint was changed to: " + str);
    }

    public String zzv(List<zzve> list) {
        return this.zzaya + "/gtm/android?" + zzw(list);
    }

    String zzw(List<zzve> list) {
        com.google.android.gms.common.internal.zzx.zzO(list.size() <= 1);
        if (list.isEmpty()) {
            return "";
        }
        zzve zzveVar = list.get(0);
        String strTrim = !zzveVar.zzul().trim().equals("") ? zzveVar.zzul().trim() : "-1";
        StringBuilder sb = new StringBuilder();
        if (zzveVar.zzui() != null) {
            sb.append(zzveVar.zzui());
        } else {
            sb.append(ShareConstants.WEB_DIALOG_PARAM_ID);
        }
        sb.append("=").append(zzdv(zzveVar.getContainerId())).append("&").append("pv").append("=").append(zzdv(strTrim));
        if (zzveVar.zzuk()) {
            sb.append("&gtm_debug=x");
        }
        return sb.toString();
    }
}
