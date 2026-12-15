package com.native.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class FacebookSignupData implements Parcelable {
    public static final Parcelable.Creator<FacebookSignupData> CREATOR = new Parcelable.Creator<FacebookSignupData>() { // from class: com.native.models.FacebookSignupData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FacebookSignupData createFromParcel(Parcel in) {
            return new FacebookSignupData(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FacebookSignupData[] newArray(int size) {
            return new FacebookSignupData[size];
        }
    };
    public String birthday;
    public String email;
    public String gender;
    public String gigyaUid;
    public String profileUrl;
    public String rbxUsername;
    public String realName;

    public FacebookSignupData(String g, String b, String e, String gU, String r, String p, String rbU) {
        this.gender = g;
        this.birthday = g;
        this.email = e;
        this.gigyaUid = gU;
        this.realName = r;
        this.profileUrl = p;
        this.rbxUsername = rbU;
    }

    public FacebookSignupData() {
        this.gender = "";
        this.birthday = "";
        this.email = "";
        this.gigyaUid = "";
        this.realName = "";
        this.profileUrl = "";
        this.rbxUsername = "";
    }

    protected FacebookSignupData(Parcel in) {
        String[] data = new String[7];
        in.readStringArray(data);
        this.gender = data[0];
        this.birthday = data[1];
        this.email = data[2];
        this.gigyaUid = data[3];
        this.realName = data[4];
        this.profileUrl = data[5];
        this.rbxUsername = data[6];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeStringArray(new String[]{this.gender, this.birthday, this.email, this.gigyaUid, this.realName, this.profileUrl});
    }
}
