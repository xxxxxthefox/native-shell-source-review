package com.google.android.gms.internal;

import android.os.Parcel;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.plus.PlusShare;
import com.google.android.gms.plus.model.moments.ItemScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zztr extends zzle implements ItemScope {
    public static final zzts CREATOR = new zzts();
    private static final HashMap<String, zzld.zza<?, ?>> zzauW = new HashMap<>();
    String mName;
    String zzFA;
    final int zzFG;
    String zzZO;
    double zzalQ;
    double zzalR;
    final Set<Integer> zzauX;
    zztr zzauY;
    List<String> zzauZ;
    String zzavA;
    zztr zzavB;
    zztr zzavC;
    zztr zzavD;
    List<zztr> zzavE;
    String zzavF;
    String zzavG;
    String zzavH;
    String zzavI;
    zztr zzavJ;
    String zzavK;
    String zzavL;
    String zzavM;
    zztr zzavN;
    String zzavO;
    String zzavP;
    String zzavQ;
    String zzavR;
    zztr zzava;
    String zzavb;
    String zzavc;
    String zzavd;
    List<zztr> zzave;
    int zzavf;
    List<zztr> zzavg;
    zztr zzavh;
    List<zztr> zzavi;
    String zzavj;
    String zzavk;
    zztr zzavl;
    String zzavm;
    String zzavn;
    List<zztr> zzavo;
    String zzavp;
    String zzavq;
    String zzavr;
    String zzavs;
    String zzavt;
    String zzavu;
    String zzavv;
    String zzavw;
    zztr zzavx;
    String zzavy;
    String zzavz;
    String zzpn;
    String zzxV;
    String zzxX;

    static {
        zzauW.put("about", zzld.zza.zza("about", 2, zztr.class));
        zzauW.put("additionalName", zzld.zza.zzm("additionalName", 3));
        zzauW.put("address", zzld.zza.zza("address", 4, zztr.class));
        zzauW.put("addressCountry", zzld.zza.zzl("addressCountry", 5));
        zzauW.put("addressLocality", zzld.zza.zzl("addressLocality", 6));
        zzauW.put("addressRegion", zzld.zza.zzl("addressRegion", 7));
        zzauW.put("associated_media", zzld.zza.zzb("associated_media", 8, zztr.class));
        zzauW.put("attendeeCount", zzld.zza.zzi("attendeeCount", 9));
        zzauW.put("attendees", zzld.zza.zzb("attendees", 10, zztr.class));
        zzauW.put("audio", zzld.zza.zza("audio", 11, zztr.class));
        zzauW.put("author", zzld.zza.zzb("author", 12, zztr.class));
        zzauW.put("bestRating", zzld.zza.zzl("bestRating", 13));
        zzauW.put("birthDate", zzld.zza.zzl("birthDate", 14));
        zzauW.put("byArtist", zzld.zza.zza("byArtist", 15, zztr.class));
        zzauW.put("caption", zzld.zza.zzl("caption", 16));
        zzauW.put("contentSize", zzld.zza.zzl("contentSize", 17));
        zzauW.put("contentUrl", zzld.zza.zzl("contentUrl", 18));
        zzauW.put("contributor", zzld.zza.zzb("contributor", 19, zztr.class));
        zzauW.put("dateCreated", zzld.zza.zzl("dateCreated", 20));
        zzauW.put("dateModified", zzld.zza.zzl("dateModified", 21));
        zzauW.put("datePublished", zzld.zza.zzl("datePublished", 22));
        zzauW.put("description", zzld.zza.zzl("description", 23));
        zzauW.put("duration", zzld.zza.zzl("duration", 24));
        zzauW.put("embedUrl", zzld.zza.zzl("embedUrl", 25));
        zzauW.put("endDate", zzld.zza.zzl("endDate", 26));
        zzauW.put("familyName", zzld.zza.zzl("familyName", 27));
        zzauW.put("gender", zzld.zza.zzl("gender", 28));
        zzauW.put("geo", zzld.zza.zza("geo", 29, zztr.class));
        zzauW.put("givenName", zzld.zza.zzl("givenName", 30));
        zzauW.put("height", zzld.zza.zzl("height", 31));
        zzauW.put(ShareConstants.WEB_DIALOG_PARAM_ID, zzld.zza.zzl(ShareConstants.WEB_DIALOG_PARAM_ID, 32));
        zzauW.put("image", zzld.zza.zzl("image", 33));
        zzauW.put("inAlbum", zzld.zza.zza("inAlbum", 34, zztr.class));
        zzauW.put("latitude", zzld.zza.zzj("latitude", 36));
        zzauW.put("location", zzld.zza.zza("location", 37, zztr.class));
        zzauW.put("longitude", zzld.zza.zzj("longitude", 38));
        zzauW.put("name", zzld.zza.zzl("name", 39));
        zzauW.put("partOfTVSeries", zzld.zza.zza("partOfTVSeries", 40, zztr.class));
        zzauW.put("performers", zzld.zza.zzb("performers", 41, zztr.class));
        zzauW.put("playerType", zzld.zza.zzl("playerType", 42));
        zzauW.put("postOfficeBoxNumber", zzld.zza.zzl("postOfficeBoxNumber", 43));
        zzauW.put("postalCode", zzld.zza.zzl("postalCode", 44));
        zzauW.put("ratingValue", zzld.zza.zzl("ratingValue", 45));
        zzauW.put("reviewRating", zzld.zza.zza("reviewRating", 46, zztr.class));
        zzauW.put("startDate", zzld.zza.zzl("startDate", 47));
        zzauW.put("streetAddress", zzld.zza.zzl("streetAddress", 48));
        zzauW.put("text", zzld.zza.zzl("text", 49));
        zzauW.put("thumbnail", zzld.zza.zza("thumbnail", 50, zztr.class));
        zzauW.put(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_THUMBNAIL_URL, zzld.zza.zzl(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_THUMBNAIL_URL, 51));
        zzauW.put("tickerSymbol", zzld.zza.zzl("tickerSymbol", 52));
        zzauW.put("type", zzld.zza.zzl("type", 53));
        zzauW.put("url", zzld.zza.zzl("url", 54));
        zzauW.put("width", zzld.zza.zzl("width", 55));
        zzauW.put("worstRating", zzld.zza.zzl("worstRating", 56));
    }

    public zztr() {
        this.zzFG = 1;
        this.zzauX = new HashSet();
    }

    zztr(Set<Integer> set, int i, zztr zztrVar, List<String> list, zztr zztrVar2, String str, String str2, String str3, List<zztr> list2, int i2, List<zztr> list3, zztr zztrVar3, List<zztr> list4, String str4, String str5, zztr zztrVar4, String str6, String str7, String str8, List<zztr> list5, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, zztr zztrVar5, String str18, String str19, String str20, String str21, zztr zztrVar6, double d, zztr zztrVar7, double d2, String str22, zztr zztrVar8, List<zztr> list6, String str23, String str24, String str25, String str26, zztr zztrVar9, String str27, String str28, String str29, zztr zztrVar10, String str30, String str31, String str32, String str33, String str34, String str35) {
        this.zzauX = set;
        this.zzFG = i;
        this.zzauY = zztrVar;
        this.zzauZ = list;
        this.zzava = zztrVar2;
        this.zzavb = str;
        this.zzavc = str2;
        this.zzavd = str3;
        this.zzave = list2;
        this.zzavf = i2;
        this.zzavg = list3;
        this.zzavh = zztrVar3;
        this.zzavi = list4;
        this.zzavj = str4;
        this.zzavk = str5;
        this.zzavl = zztrVar4;
        this.zzavm = str6;
        this.zzavn = str7;
        this.zzpn = str8;
        this.zzavo = list5;
        this.zzavp = str9;
        this.zzavq = str10;
        this.zzavr = str11;
        this.zzZO = str12;
        this.zzavs = str13;
        this.zzavt = str14;
        this.zzavu = str15;
        this.zzavv = str16;
        this.zzavw = str17;
        this.zzavx = zztrVar5;
        this.zzavy = str18;
        this.zzavz = str19;
        this.zzFA = str20;
        this.zzavA = str21;
        this.zzavB = zztrVar6;
        this.zzalQ = d;
        this.zzavC = zztrVar7;
        this.zzalR = d2;
        this.mName = str22;
        this.zzavD = zztrVar8;
        this.zzavE = list6;
        this.zzavF = str23;
        this.zzavG = str24;
        this.zzavH = str25;
        this.zzavI = str26;
        this.zzavJ = zztrVar9;
        this.zzavK = str27;
        this.zzavL = str28;
        this.zzavM = str29;
        this.zzavN = zztrVar10;
        this.zzavO = str30;
        this.zzavP = str31;
        this.zzxV = str32;
        this.zzxX = str33;
        this.zzavQ = str34;
        this.zzavR = str35;
    }

    public zztr(Set<Integer> set, zztr zztrVar, List<String> list, zztr zztrVar2, String str, String str2, String str3, List<zztr> list2, int i, List<zztr> list3, zztr zztrVar3, List<zztr> list4, String str4, String str5, zztr zztrVar4, String str6, String str7, String str8, List<zztr> list5, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, zztr zztrVar5, String str18, String str19, String str20, String str21, zztr zztrVar6, double d, zztr zztrVar7, double d2, String str22, zztr zztrVar8, List<zztr> list6, String str23, String str24, String str25, String str26, zztr zztrVar9, String str27, String str28, String str29, zztr zztrVar10, String str30, String str31, String str32, String str33, String str34, String str35) {
        this.zzauX = set;
        this.zzFG = 1;
        this.zzauY = zztrVar;
        this.zzauZ = list;
        this.zzava = zztrVar2;
        this.zzavb = str;
        this.zzavc = str2;
        this.zzavd = str3;
        this.zzave = list2;
        this.zzavf = i;
        this.zzavg = list3;
        this.zzavh = zztrVar3;
        this.zzavi = list4;
        this.zzavj = str4;
        this.zzavk = str5;
        this.zzavl = zztrVar4;
        this.zzavm = str6;
        this.zzavn = str7;
        this.zzpn = str8;
        this.zzavo = list5;
        this.zzavp = str9;
        this.zzavq = str10;
        this.zzavr = str11;
        this.zzZO = str12;
        this.zzavs = str13;
        this.zzavt = str14;
        this.zzavu = str15;
        this.zzavv = str16;
        this.zzavw = str17;
        this.zzavx = zztrVar5;
        this.zzavy = str18;
        this.zzavz = str19;
        this.zzFA = str20;
        this.zzavA = str21;
        this.zzavB = zztrVar6;
        this.zzalQ = d;
        this.zzavC = zztrVar7;
        this.zzalR = d2;
        this.mName = str22;
        this.zzavD = zztrVar8;
        this.zzavE = list6;
        this.zzavF = str23;
        this.zzavG = str24;
        this.zzavH = str25;
        this.zzavI = str26;
        this.zzavJ = zztrVar9;
        this.zzavK = str27;
        this.zzavL = str28;
        this.zzavM = str29;
        this.zzavN = zztrVar10;
        this.zzavO = str30;
        this.zzavP = str31;
        this.zzxV = str32;
        this.zzxX = str33;
        this.zzavQ = str34;
        this.zzavR = str35;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzts zztsVar = CREATOR;
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zztr)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        zztr zztrVar = (zztr) obj;
        for (zzld.zza<?, ?> zzaVar : zzauW.values()) {
            if (zza(zzaVar)) {
                if (zztrVar.zza(zzaVar) && zzb(zzaVar).equals(zztrVar.zzb(zzaVar))) {
                }
                return false;
            }
            if (zztrVar.zza(zzaVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getAbout() {
        return this.zzauY;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public List<String> getAdditionalName() {
        return this.zzauZ;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getAddress() {
        return this.zzava;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getAddressCountry() {
        return this.zzavb;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getAddressLocality() {
        return this.zzavc;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getAddressRegion() {
        return this.zzavd;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public List<ItemScope> getAssociated_media() {
        return (ArrayList) this.zzave;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public int getAttendeeCount() {
        return this.zzavf;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public List<ItemScope> getAttendees() {
        return (ArrayList) this.zzavg;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getAudio() {
        return this.zzavh;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public List<ItemScope> getAuthor() {
        return (ArrayList) this.zzavi;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getBestRating() {
        return this.zzavj;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getBirthDate() {
        return this.zzavk;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getByArtist() {
        return this.zzavl;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getCaption() {
        return this.zzavm;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getContentSize() {
        return this.zzavn;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getContentUrl() {
        return this.zzpn;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public List<ItemScope> getContributor() {
        return (ArrayList) this.zzavo;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getDateCreated() {
        return this.zzavp;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getDateModified() {
        return this.zzavq;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getDatePublished() {
        return this.zzavr;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getDescription() {
        return this.zzZO;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getDuration() {
        return this.zzavs;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getEmbedUrl() {
        return this.zzavt;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getEndDate() {
        return this.zzavu;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getFamilyName() {
        return this.zzavv;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getGender() {
        return this.zzavw;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getGeo() {
        return this.zzavx;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getGivenName() {
        return this.zzavy;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getHeight() {
        return this.zzavz;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getId() {
        return this.zzFA;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getImage() {
        return this.zzavA;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getInAlbum() {
        return this.zzavB;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public double getLatitude() {
        return this.zzalQ;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getLocation() {
        return this.zzavC;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public double getLongitude() {
        return this.zzalR;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getName() {
        return this.mName;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getPartOfTVSeries() {
        return this.zzavD;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public List<ItemScope> getPerformers() {
        return (ArrayList) this.zzavE;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getPlayerType() {
        return this.zzavF;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getPostOfficeBoxNumber() {
        return this.zzavG;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getPostalCode() {
        return this.zzavH;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getRatingValue() {
        return this.zzavI;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getReviewRating() {
        return this.zzavJ;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getStartDate() {
        return this.zzavK;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getStreetAddress() {
        return this.zzavL;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getText() {
        return this.zzavM;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public ItemScope getThumbnail() {
        return this.zzavN;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getThumbnailUrl() {
        return this.zzavO;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getTickerSymbol() {
        return this.zzavP;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getType() {
        return this.zzxV;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getUrl() {
        return this.zzxX;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getWidth() {
        return this.zzavQ;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public String getWorstRating() {
        return this.zzavR;
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAbout() {
        return this.zzauX.contains(2);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAdditionalName() {
        return this.zzauX.contains(3);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAddress() {
        return this.zzauX.contains(4);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAddressCountry() {
        return this.zzauX.contains(5);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAddressLocality() {
        return this.zzauX.contains(6);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAddressRegion() {
        return this.zzauX.contains(7);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAssociated_media() {
        return this.zzauX.contains(8);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAttendeeCount() {
        return this.zzauX.contains(9);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAttendees() {
        return this.zzauX.contains(10);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAudio() {
        return this.zzauX.contains(11);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasAuthor() {
        return this.zzauX.contains(12);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasBestRating() {
        return this.zzauX.contains(13);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasBirthDate() {
        return this.zzauX.contains(14);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasByArtist() {
        return this.zzauX.contains(15);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasCaption() {
        return this.zzauX.contains(16);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasContentSize() {
        return this.zzauX.contains(17);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasContentUrl() {
        return this.zzauX.contains(18);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasContributor() {
        return this.zzauX.contains(19);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasDateCreated() {
        return this.zzauX.contains(20);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasDateModified() {
        return this.zzauX.contains(21);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasDatePublished() {
        return this.zzauX.contains(22);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasDescription() {
        return this.zzauX.contains(23);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasDuration() {
        return this.zzauX.contains(24);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasEmbedUrl() {
        return this.zzauX.contains(25);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasEndDate() {
        return this.zzauX.contains(26);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasFamilyName() {
        return this.zzauX.contains(27);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasGender() {
        return this.zzauX.contains(28);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasGeo() {
        return this.zzauX.contains(29);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasGivenName() {
        return this.zzauX.contains(30);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasHeight() {
        return this.zzauX.contains(31);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasId() {
        return this.zzauX.contains(32);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasImage() {
        return this.zzauX.contains(33);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasInAlbum() {
        return this.zzauX.contains(34);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasLatitude() {
        return this.zzauX.contains(36);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasLocation() {
        return this.zzauX.contains(37);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasLongitude() {
        return this.zzauX.contains(38);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasName() {
        return this.zzauX.contains(39);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasPartOfTVSeries() {
        return this.zzauX.contains(40);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasPerformers() {
        return this.zzauX.contains(41);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasPlayerType() {
        return this.zzauX.contains(42);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasPostOfficeBoxNumber() {
        return this.zzauX.contains(43);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasPostalCode() {
        return this.zzauX.contains(44);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasRatingValue() {
        return this.zzauX.contains(45);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasReviewRating() {
        return this.zzauX.contains(46);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasStartDate() {
        return this.zzauX.contains(47);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasStreetAddress() {
        return this.zzauX.contains(48);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasText() {
        return this.zzauX.contains(49);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasThumbnail() {
        return this.zzauX.contains(50);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasThumbnailUrl() {
        return this.zzauX.contains(51);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasTickerSymbol() {
        return this.zzauX.contains(52);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasType() {
        return this.zzauX.contains(53);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasUrl() {
        return this.zzauX.contains(54);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasWidth() {
        return this.zzauX.contains(55);
    }

    @Override // com.google.android.gms.plus.model.moments.ItemScope
    public boolean hasWorstRating() {
        return this.zzauX.contains(56);
    }

    public int hashCode() {
        int iHashCode = 0;
        Iterator<zzld.zza<?, ?>> it = zzauW.values().iterator();
        while (true) {
            int i = iHashCode;
            if (!it.hasNext()) {
                return i;
            }
            zzld.zza<?, ?> next = it.next();
            if (zza(next)) {
                iHashCode = zzb(next).hashCode() + i + next.zzjG();
            } else {
                iHashCode = i;
            }
        }
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzts zztsVar = CREATOR;
        zzts.zza(this, out, flags);
    }

    @Override // com.google.android.gms.internal.zzld
    protected boolean zza(zzld.zza zzaVar) {
        return this.zzauX.contains(Integer.valueOf(zzaVar.zzjG()));
    }

    @Override // com.google.android.gms.internal.zzld
    protected Object zzb(zzld.zza zzaVar) {
        switch (zzaVar.zzjG()) {
            case 2:
                return this.zzauY;
            case 3:
                return this.zzauZ;
            case 4:
                return this.zzava;
            case 5:
                return this.zzavb;
            case 6:
                return this.zzavc;
            case 7:
                return this.zzavd;
            case 8:
                return this.zzave;
            case 9:
                return Integer.valueOf(this.zzavf);
            case 10:
                return this.zzavg;
            case 11:
                return this.zzavh;
            case 12:
                return this.zzavi;
            case 13:
                return this.zzavj;
            case 14:
                return this.zzavk;
            case 15:
                return this.zzavl;
            case 16:
                return this.zzavm;
            case 17:
                return this.zzavn;
            case 18:
                return this.zzpn;
            case 19:
                return this.zzavo;
            case 20:
                return this.zzavp;
            case 21:
                return this.zzavq;
            case 22:
                return this.zzavr;
            case 23:
                return this.zzZO;
            case 24:
                return this.zzavs;
            case 25:
                return this.zzavt;
            case 26:
                return this.zzavu;
            case 27:
                return this.zzavv;
            case 28:
                return this.zzavw;
            case 29:
                return this.zzavx;
            case 30:
                return this.zzavy;
            case 31:
                return this.zzavz;
            case 32:
                return this.zzFA;
            case 33:
                return this.zzavA;
            case 34:
                return this.zzavB;
            case 35:
            default:
                throw new IllegalStateException("Unknown safe parcelable id=" + zzaVar.zzjG());
            case 36:
                return Double.valueOf(this.zzalQ);
            case 37:
                return this.zzavC;
            case 38:
                return Double.valueOf(this.zzalR);
            case 39:
                return this.mName;
            case 40:
                return this.zzavD;
            case 41:
                return this.zzavE;
            case 42:
                return this.zzavF;
            case 43:
                return this.zzavG;
            case 44:
                return this.zzavH;
            case 45:
                return this.zzavI;
            case 46:
                return this.zzavJ;
            case 47:
                return this.zzavK;
            case 48:
                return this.zzavL;
            case 49:
                return this.zzavM;
            case 50:
                return this.zzavN;
            case 51:
                return this.zzavO;
            case 52:
                return this.zzavP;
            case 53:
                return this.zzxV;
            case 54:
                return this.zzxX;
            case 55:
                return this.zzavQ;
            case 56:
                return this.zzavR;
        }
    }

    @Override // com.google.android.gms.internal.zzld
    /* JADX INFO: renamed from: zzsb, reason: merged with bridge method [inline-methods] */
    public HashMap<String, zzld.zza<?, ?>> zzjz() {
        return zzauW;
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzsc, reason: merged with bridge method [inline-methods] */
    public zztr freeze() {
        return this;
    }
}
