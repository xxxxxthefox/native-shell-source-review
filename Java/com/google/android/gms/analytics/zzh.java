package com.google.android.gms.analytics;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.entity.StringEntity;
import org.apache.http.message.BasicHttpEntityEnclosingRequest;

/* JADX INFO: loaded from: classes.dex */
public class zzh implements zzr {
    private final Context mContext;
    private final HttpClient zzBe;
    private URL zzBf;
    private int zzBg;
    private int zzBh;
    private int zzBi;
    private String zzBj;
    private String zzBk;
    private zzi zzBl;
    private zzl zzBm;
    private long zzBp;
    private long zzBq;
    private zzo zzBr;
    private Set<Integer> zzBn = new HashSet();
    private boolean zzBo = false;
    private volatile boolean zzBs = false;
    private final String zzyW = zza("GoogleAnalytics", "4.0.6", Build.VERSION.RELEASE, zzan.zza(Locale.getDefault()), Build.MODEL, Build.ID);

    zzh(HttpClient httpClient, Context context, zzo zzoVar) {
        this.mContext = context.getApplicationContext();
        this.zzBr = zzoVar;
        this.zzBe = httpClient;
    }

    private String zza(zzab zzabVar, List<String> list, zzi zziVar) {
        if (zziVar == zzi.NONE) {
            return TextUtils.isEmpty((zzabVar.zzgr() == null || zzabVar.zzgr().length() == 0) ? "" : zzabVar.zzgr()) ? "" : zzac.zza(zzabVar, System.currentTimeMillis());
        }
        String str = "";
        for (String str2 : list) {
            if (str2.length() != 0) {
                if (str.length() != 0) {
                    str = str + "\n";
                }
                str = str + str2;
            }
        }
        return str;
    }

    private URL zza(zzab zzabVar) {
        if (this.zzBf != null) {
            return this.zzBf;
        }
        try {
            return new URL("http:".equals(zzabVar.zzgu()) ? "http://www.google-analytics.com/collect" : "https://ssl.google-analytics.com/collect");
        } catch (MalformedURLException e) {
            zzae.zzZ("Error trying to parse the hardcoded host url. This really shouldn't happen.");
            return null;
        }
    }

    private void zza(zzaf zzafVar, HttpHost httpHost, zzi zziVar, zzl zzlVar) {
        HttpHost httpHost2;
        zzafVar.zzk("_bs", zziVar.toString());
        zzafVar.zzk("_cs", zzlVar.toString());
        String strZzgx = zzafVar.zzgx();
        if (TextUtils.isEmpty(strZzgx)) {
            return;
        }
        if (httpHost == null) {
            try {
                URL url = new URL("https://ssl.google-analytics.com");
                httpHost2 = new HttpHost(url.getHost(), url.getPort(), url.getProtocol());
            } catch (MalformedURLException e) {
                return;
            }
        } else {
            httpHost2 = httpHost;
        }
        zza(strZzgx, httpHost2, 1, zzafVar, zzl.NONE);
    }

    private void zza(HttpEntityEnclosingRequest httpEntityEnclosingRequest) {
        int iAvailable;
        StringBuffer stringBuffer = new StringBuffer();
        for (Header header : httpEntityEnclosingRequest.getAllHeaders()) {
            stringBuffer.append(header.toString()).append("\n");
        }
        stringBuffer.append(httpEntityEnclosingRequest.getRequestLine().toString()).append("\n");
        if (httpEntityEnclosingRequest.getEntity() != null) {
            try {
                InputStream content = httpEntityEnclosingRequest.getEntity().getContent();
                if (content != null && (iAvailable = content.available()) > 0) {
                    byte[] bArr = new byte[iAvailable];
                    content.read(bArr);
                    stringBuffer.append("POST:\n");
                    stringBuffer.append(new String(bArr)).append("\n");
                }
            } catch (IOException e) {
                zzae.zzac("Error Writing hit to log...");
            }
        }
        zzae.zzaa(stringBuffer.toString());
    }

    private boolean zza(String str, HttpHost httpHost, int i, zzaf zzafVar, zzl zzlVar) {
        int length;
        int length2;
        boolean z = i > 1;
        if (str.getBytes().length > this.zzBi || str.getBytes().length > this.zzBh) {
            zzae.zzac("Request too long (> " + Math.min(this.zzBh, this.zzBi) + " bytes)--not sent");
            return true;
        }
        if (this.zzBs) {
            zzae.zzaa("Dry run enabled. Hit not actually sent.");
            return true;
        }
        HttpEntityEnclosingRequest httpEntityEnclosingRequestZzc = zzc(str, z);
        if (httpEntityEnclosingRequestZzc == null) {
            return true;
        }
        if (httpEntityEnclosingRequestZzc.getRequestLine().getMethod().equals("GET")) {
            length2 = str.getBytes().length;
            length = str.getBytes().length;
        } else {
            try {
                switch (zzlVar) {
                    case GZIP:
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        gZIPOutputStream.write(str.getBytes());
                        gZIPOutputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        length = byteArray.length + 0;
                        httpEntityEnclosingRequestZzc.setEntity(new ByteArrayEntity(byteArray));
                        httpEntityEnclosingRequestZzc.addHeader("Content-Encoding", "gzip");
                        break;
                    default:
                        length = str.getBytes().length;
                        httpEntityEnclosingRequestZzc.setEntity(new StringEntity(str));
                        break;
                }
                length2 = str.getBytes().length;
            } catch (UnsupportedEncodingException e) {
                zzae.zzZ("Encoding error, hit will be discarded");
                return true;
            } catch (IOException e2) {
                zzae.zzZ("Unexpected IOException: " + e2.getMessage());
                zzae.zzZ("Request will be discarded");
                return true;
            }
        }
        httpEntityEnclosingRequestZzc.addHeader("Host", httpHost.toHostString());
        if (zzae.zzgw()) {
            zza(httpEntityEnclosingRequestZzc);
        }
        try {
            HttpResponse httpResponseExecute = this.zzBe.execute(httpHost, httpEntityEnclosingRequestZzc);
            zzafVar.zze("_td", length2);
            zzafVar.zze("_cd", length);
            int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
            HttpEntity entity = httpResponseExecute.getEntity();
            if (entity != null) {
                entity.consumeContent();
            }
            if (statusCode == 200) {
                return true;
            }
            if (!z || !this.zzBn.contains(Integer.valueOf(statusCode))) {
                zzae.zzac("Bad response: " + httpResponseExecute.getStatusLine().getStatusCode());
                return true;
            }
            zzae.zzaa("Falling back to single hit per request mode.");
            this.zzBo = true;
            this.zzBp = System.currentTimeMillis();
            return false;
        } catch (ClientProtocolException e3) {
            zzae.zzac("ClientProtocolException sending hit; discarding hit...");
            return true;
        } catch (IOException e4) {
            zzae.zzac("Exception sending hit: " + e4.getClass().getSimpleName());
            zzae.zzac(e4.getMessage());
            return false;
        }
    }

    private HttpEntityEnclosingRequest zzc(String str, boolean z) {
        BasicHttpEntityEnclosingRequest basicHttpEntityEnclosingRequest;
        if (TextUtils.isEmpty(str)) {
            System.out.println("Empty hit, discarding.");
            return null;
        }
        String str2 = this.zzBj + "?" + str;
        if (str2.length() >= this.zzBg || z) {
            basicHttpEntityEnclosingRequest = z ? new BasicHttpEntityEnclosingRequest("POST", this.zzBk) : new BasicHttpEntityEnclosingRequest("POST", this.zzBj);
        } else {
            basicHttpEntityEnclosingRequest = new BasicHttpEntityEnclosingRequest("GET", str2);
        }
        basicHttpEntityEnclosingRequest.addHeader("User-Agent", this.zzyW);
        return basicHttpEntityEnclosingRequest;
    }

    @Override // com.google.android.gms.analytics.zzr
    public void setDryRun(boolean dryRun) {
        this.zzBs = dryRun;
    }

    int zza(List<zzab> list, int i) {
        long j;
        int i2;
        if (list.isEmpty()) {
            return 0;
        }
        if (i > list.size()) {
            i = list.size();
        }
        int i3 = i - 1;
        long j2 = 0;
        int i4 = i;
        while (i3 > 0) {
            zzab zzabVar = list.get(i3 - 1);
            zzab zzabVar2 = list.get(i3);
            long jZzgt = zzabVar.zzgt();
            long jZzgt2 = zzabVar2.zzgt();
            if (jZzgt == 0 || jZzgt2 == 0 || jZzgt2 - jZzgt <= j2) {
                j = j2;
                i2 = i4;
            } else {
                j = jZzgt2 - jZzgt;
                i2 = i3;
            }
            i3--;
            i4 = i2;
            j2 = j;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x02bc  */
    @Override // com.google.android.gms.analytics.zzr
    public int zza(List<zzab> list, zzaf zzafVar, boolean z) {
        zzl zzlVar;
        zzi zziVar;
        int i;
        int i2;
        List<String> listSubList;
        int i3;
        int iZzb;
        this.zzBg = this.zzBr.zzfl();
        this.zzBh = this.zzBr.zzfm();
        this.zzBi = this.zzBr.zzfn();
        int iZzfo = this.zzBr.zzfo();
        this.zzBj = this.zzBr.zzfq();
        this.zzBk = this.zzBr.zzfr();
        this.zzBl = this.zzBr.zzfs();
        this.zzBm = this.zzBr.zzft();
        this.zzBn.clear();
        this.zzBn.addAll(this.zzBr.zzfu());
        this.zzBq = this.zzBr.zzfp();
        if (!this.zzBo && this.zzBn.isEmpty()) {
            this.zzBo = true;
            this.zzBp = System.currentTimeMillis();
        }
        if (this.zzBo && System.currentTimeMillis() - this.zzBp > 1000 * this.zzBq) {
            this.zzBo = false;
        }
        if (this.zzBo) {
            zzi zziVar2 = zzi.NONE;
            zzlVar = zzl.NONE;
            zziVar = zziVar2;
        } else {
            zzi zziVar3 = this.zzBl;
            zzlVar = this.zzBm;
            zziVar = zziVar3;
        }
        int i4 = 0;
        int iMin = Math.min(list.size(), iZzfo);
        zzafVar.zze("_hr", list.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long length = 0;
        int i5 = 0;
        if (zziVar != zzi.NONE) {
            Iterator<zzab> it = list.iterator();
            while (true) {
                i = i5;
                if (!it.hasNext()) {
                    i2 = 1;
                    break;
                }
                zzab next = it.next();
                String strZza = TextUtils.isEmpty(next.zzgr()) ? "" : zzac.zza(next, jCurrentTimeMillis);
                if (strZza.getBytes().length > this.zzBh) {
                    strZza = "";
                }
                arrayList.add(strZza);
                if (!TextUtils.isEmpty(strZza)) {
                    length += (long) ((i == 0 ? 0 : 1) + strZza.getBytes().length);
                }
                arrayList2.add(Long.valueOf(length));
                i5 = length <= ((long) this.zzBi) ? i + 1 : i;
                if (i5 == iMin) {
                    i = i5;
                    i2 = 1;
                    break;
                }
            }
        } else {
            i = 0;
            i2 = iMin;
        }
        while (i > 1 && ((Long) arrayList2.get(i - 1)).longValue() > this.zzBi) {
            i--;
        }
        if (length > this.zzBi) {
            switch (zziVar) {
                case BATCH_BY_COUNT:
                    iZzb = arrayList.size() / 2;
                    if (i <= iZzb) {
                        iZzb = i;
                    }
                    break;
                case BATCH_BY_TIME:
                    iZzb = zza(list, i);
                    break;
                case BATCH_BY_SESSION:
                    iZzb = zzb(list, i);
                    break;
                case BATCH_BY_SIZE:
                    if (length >= this.zzBi * 2) {
                        iZzb = i;
                    } else {
                        int size = arrayList2.size() - 1;
                        while (size > 0 && ((Long) arrayList2.get(size)).longValue() > length / 2) {
                            size--;
                        }
                        iZzb = size;
                    }
                    break;
                case BATCH_BY_BRUTE_FORCE:
                    iZzb = i;
                    break;
                default:
                    zzae.zzac("Unexpected batching strategy encountered; sending a single hit.");
                    String str = arrayList.get(0);
                    arrayList.clear();
                    arrayList.add(str);
                    iZzb = 1;
                    break;
            }
            if (iZzb < arrayList.size()) {
                listSubList = arrayList.subList(0, iZzb);
            } else {
                listSubList = arrayList;
            }
        } else {
            listSubList = arrayList;
        }
        int i6 = 0;
        HttpHost httpHost = null;
        int i7 = 0;
        while (i7 < i2) {
            zzab zzabVar = list.get(i7);
            URL urlZza = zza(zzabVar);
            int iMax = Math.max(1, listSubList.size());
            if (urlZza == null) {
                zzae.zzac("No destination: discarding hit.");
                i3 = i6 + iMax;
            } else {
                httpHost = new HttpHost(urlZza.getHost(), urlZza.getPort(), urlZza.getProtocol());
                if (!zza(zza(zzabVar, listSubList, zziVar), httpHost, iMax, zzafVar, zzlVar)) {
                    zzafVar.zze("_de", 1);
                    zzafVar.zze("_hd", i6);
                    zzafVar.zze("_hs", i4);
                    zza(zzafVar, httpHost, zziVar, zzlVar);
                    return i4;
                }
                Iterator<String> it2 = listSubList.iterator();
                i3 = i6;
                while (it2.hasNext()) {
                    i3 = TextUtils.isEmpty(it2.next()) ? i3 + 1 : i3;
                }
                zzafVar.zze("_rs", 1);
            }
            i7++;
            i6 = i3;
            i4 += iMax;
        }
        zzafVar.zze("_hd", i6);
        zzafVar.zze("_hs", i4);
        if (z) {
            zza(zzafVar, httpHost, zziVar, zzlVar);
        }
        return i4;
    }

    String zza(String str, String str2, String str3, String str4, String str5, String str6) {
        return String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", str, str2, str3, str4, str5, str6);
    }

    @Override // com.google.android.gms.analytics.zzr
    public void zzak(String str) {
        try {
            this.zzBf = new URL(str);
        } catch (MalformedURLException e) {
            this.zzBf = null;
        }
    }

    int zzb(List<zzab> list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        for (int i2 = i - 1; i2 > 0; i2--) {
            String strZzgr = list.get(i2).zzgr();
            if (!TextUtils.isEmpty(strZzgr)) {
                if (strZzgr.contains("sc=start")) {
                    return i2;
                }
                if (strZzgr.contains("sc=end")) {
                    return i2 + 1;
                }
            }
        }
        return i;
    }

    @Override // com.google.android.gms.analytics.zzr
    public boolean zzfk() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzae.zzab("...no network connectivity");
        return false;
    }
}
