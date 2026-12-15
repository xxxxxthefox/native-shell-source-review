package com.google.android.gms.games.appcontent;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AppContentSectionRef extends MultiDataBufferRef implements AppContentSection {
    private final int zzadF;

    AppContentSectionRef(ArrayList<DataHolder> dataHolderCollection, int dataRow, int numChildren) {
        super(dataHolderCollection, 0, dataRow);
        this.zzadF = numChildren;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.common.data.zzd
    public boolean equals(Object obj) {
        return AppContentSectionEntity.zza(this, obj);
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public Bundle getExtras() {
        return AppContentUtils.zzd(this.zzMd, this.zzadC, "section_data", this.zzNQ);
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public String getId() {
        return getString("section_id");
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public String getTitle() {
        return getString("section_title");
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public String getType() {
        return getString("section_type");
    }

    @Override // com.google.android.gms.common.data.zzd
    public int hashCode() {
        return AppContentSectionEntity.zza(this);
    }

    public String toString() {
        return AppContentSectionEntity.zzb(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ((AppContentSectionEntity) freeze()).writeToParcel(dest, flags);
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public String zzmJ() {
        return getString("section_content_description");
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public String zzmV() {
        return getString("section_subtitle");
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    public String zzne() {
        return getString("section_card_type");
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zznf, reason: merged with bridge method [inline-methods] */
    public AppContentSection freeze() {
        return new AppContentSectionEntity(this);
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    /* JADX INFO: renamed from: zzng, reason: merged with bridge method [inline-methods] */
    public ArrayList<AppContentAction> getActions() {
        return AppContentUtils.zza(this.zzMd, this.zzadC, "section_actions", this.zzNQ);
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    /* JADX INFO: renamed from: zznh, reason: merged with bridge method [inline-methods] */
    public ArrayList<AppContentAnnotation> zzmT() {
        return AppContentUtils.zzb(this.zzMd, this.zzadC, "section_annotations", this.zzNQ);
    }

    @Override // com.google.android.gms.games.appcontent.AppContentSection
    /* JADX INFO: renamed from: zzni, reason: merged with bridge method [inline-methods] */
    public ArrayList<AppContentCard> zznd() {
        ArrayList<AppContentCard> arrayList = new ArrayList<>(this.zzadF);
        for (int i = 0; i < this.zzadF; i++) {
            arrayList.add(new AppContentCardRef(this.zzadC, this.zzNQ + i));
        }
        return arrayList;
    }
}
