package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zzls;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class LoyaltyWalletObject implements SafeParcelable {
    public static final Parcelable.Creator<LoyaltyWalletObject> CREATOR = new zzk();
    int state;
    private final int zzFG;
    String zzaDA;
    String zzaDB;
    String zzaDC;
    String zzaDD;
    String zzaDE;
    ArrayList<com.google.android.gms.wallet.wobs.zzp> zzaDF;
    com.google.android.gms.wallet.wobs.zzl zzaDG;
    ArrayList<LatLng> zzaDH;
    String zzaDI;
    String zzaDJ;
    ArrayList<com.google.android.gms.wallet.wobs.zzd> zzaDK;
    boolean zzaDL;
    ArrayList<com.google.android.gms.wallet.wobs.zzn> zzaDM;
    ArrayList<com.google.android.gms.wallet.wobs.zzj> zzaDN;
    ArrayList<com.google.android.gms.wallet.wobs.zzn> zzaDO;
    com.google.android.gms.wallet.wobs.zzf zzaDP;
    String zzaDx;
    String zzaDy;
    String zzaDz;
    String zzapd;
    String zzfl;

    LoyaltyWalletObject() {
        this.zzFG = 4;
        this.zzaDF = zzls.zzkb();
        this.zzaDH = zzls.zzkb();
        this.zzaDK = zzls.zzkb();
        this.zzaDM = zzls.zzkb();
        this.zzaDN = zzls.zzkb();
        this.zzaDO = zzls.zzkb();
    }

    LoyaltyWalletObject(int versionCode, String id, String accountId, String issuerName, String programName, String accountName, String barcodeAlternateText, String barcodeType, String barcodeValue, String barcodeLabel, String classId, int state, ArrayList<com.google.android.gms.wallet.wobs.zzp> messages, com.google.android.gms.wallet.wobs.zzl validTimeInterval, ArrayList<LatLng> locations, String infoModuleDataHexFontColor, String infoModuleDataHexBackgroundColor, ArrayList<com.google.android.gms.wallet.wobs.zzd> infoModuleDataLabelValueRows, boolean infoModuleDataShowLastUpdateTime, ArrayList<com.google.android.gms.wallet.wobs.zzn> imageModuleDataMainImageUris, ArrayList<com.google.android.gms.wallet.wobs.zzj> textModulesData, ArrayList<com.google.android.gms.wallet.wobs.zzn> linksModuleDataUris, com.google.android.gms.wallet.wobs.zzf loyaltyPoints) {
        this.zzFG = versionCode;
        this.zzfl = id;
        this.zzaDx = accountId;
        this.zzaDy = issuerName;
        this.zzaDz = programName;
        this.zzapd = accountName;
        this.zzaDA = barcodeAlternateText;
        this.zzaDB = barcodeType;
        this.zzaDC = barcodeValue;
        this.zzaDD = barcodeLabel;
        this.zzaDE = classId;
        this.state = state;
        this.zzaDF = messages;
        this.zzaDG = validTimeInterval;
        this.zzaDH = locations;
        this.zzaDI = infoModuleDataHexFontColor;
        this.zzaDJ = infoModuleDataHexBackgroundColor;
        this.zzaDK = infoModuleDataLabelValueRows;
        this.zzaDL = infoModuleDataShowLastUpdateTime;
        this.zzaDM = imageModuleDataMainImageUris;
        this.zzaDN = textModulesData;
        this.zzaDO = linksModuleDataUris;
        this.zzaDP = loyaltyPoints;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccountId() {
        return this.zzaDx;
    }

    public String getAccountName() {
        return this.zzapd;
    }

    public String getBarcodeAlternateText() {
        return this.zzaDA;
    }

    public String getBarcodeType() {
        return this.zzaDB;
    }

    public String getBarcodeValue() {
        return this.zzaDC;
    }

    public String getId() {
        return this.zzfl;
    }

    public String getIssuerName() {
        return this.zzaDy;
    }

    public String getProgramName() {
        return this.zzaDz;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzk.zza(this, dest, flags);
    }
}
