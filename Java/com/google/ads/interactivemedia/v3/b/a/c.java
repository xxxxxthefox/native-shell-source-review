package com.google.ads.interactivemedia.v3.b.a;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public String clickThroughUrl;
    public String companionId;
    public String size;
    public String src;
    public a type;

    /* JADX INFO: compiled from: IMASDK */
    public enum a {
        Html,
        Static,
        IFrame
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.clickThroughUrl == null) {
                if (cVar.clickThroughUrl != null) {
                    return false;
                }
            } else if (!this.clickThroughUrl.equals(cVar.clickThroughUrl)) {
                return false;
            }
            if (this.companionId != null && cVar.companionId != null && !this.companionId.equals(cVar.companionId)) {
                return false;
            }
            if (this.size == null) {
                if (cVar.size != null) {
                    return false;
                }
            } else if (!this.size.equals(cVar.size)) {
                return false;
            }
            if (this.src == null) {
                return cVar.src == null;
            }
            return this.src.equals(cVar.src);
        }
        return false;
    }

    public String toString() {
        String strValueOf = String.valueOf(String.valueOf(this.companionId));
        String strValueOf2 = String.valueOf(String.valueOf(this.size));
        String strValueOf3 = String.valueOf(String.valueOf(this.src));
        String strValueOf4 = String.valueOf(String.valueOf(this.clickThroughUrl));
        return new StringBuilder(strValueOf.length() + 59 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length()).append("CompanionData [companionId=").append(strValueOf).append(", size=").append(strValueOf2).append(", src=").append(strValueOf3).append(", clickThroughUrl=").append(strValueOf4).append("]").toString();
    }
}
