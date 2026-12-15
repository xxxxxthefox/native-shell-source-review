package com.google.android.gms.analytics;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.google.android.gms.analytics.zzm;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
abstract class zzn<T extends zzm> {
    Context mContext;
    zza<T> zzBI;

    public interface zza<U extends zzm> {
        void zzc(String str, int i);

        void zzd(String str, boolean z);

        U zzfB();

        void zzi(String str, String str2);

        void zzj(String str, String str2);
    }

    public zzn(Context context, zza<T> zzaVar) {
        this.mContext = context;
        this.zzBI = zzaVar;
    }

    private T zza(XmlResourceParser xmlResourceParser) {
        try {
            xmlResourceParser.next();
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (xmlResourceParser.getEventType() == 2) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase();
                    if (lowerCase.equals("screenname")) {
                        String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
                        String strTrim = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue) && !TextUtils.isEmpty(strTrim)) {
                            this.zzBI.zzi(attributeValue, strTrim);
                        }
                    } else if (lowerCase.equals("string")) {
                        String attributeValue2 = xmlResourceParser.getAttributeValue(null, "name");
                        String strTrim2 = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue2) && strTrim2 != null) {
                            this.zzBI.zzj(attributeValue2, strTrim2);
                        }
                    } else if (lowerCase.equals("bool")) {
                        String attributeValue3 = xmlResourceParser.getAttributeValue(null, "name");
                        String strTrim3 = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue3) && !TextUtils.isEmpty(strTrim3)) {
                            try {
                                this.zzBI.zzd(attributeValue3, Boolean.parseBoolean(strTrim3));
                            } catch (NumberFormatException e) {
                                zzae.zzZ("Error parsing bool configuration value: " + strTrim3);
                            }
                        }
                    } else if (lowerCase.equals("integer")) {
                        String attributeValue4 = xmlResourceParser.getAttributeValue(null, "name");
                        String strTrim4 = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue4) && !TextUtils.isEmpty(strTrim4)) {
                            try {
                                this.zzBI.zzc(attributeValue4, Integer.parseInt(strTrim4));
                            } catch (NumberFormatException e2) {
                                zzae.zzZ("Error parsing int configuration value: " + strTrim4);
                            }
                        }
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e3) {
            zzae.zzZ("Error parsing tracker configuration file: " + e3);
        } catch (XmlPullParserException e4) {
            zzae.zzZ("Error parsing tracker configuration file: " + e4);
        }
        return (T) this.zzBI.zzfB();
    }

    public T zzD(int i) {
        try {
            return (T) zza(this.mContext.getResources().getXml(i));
        } catch (Resources.NotFoundException e) {
            zzae.zzac("inflate() called with unknown resourceId: " + e);
            return null;
        }
    }
}
