package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.message.BasicHttpEntityEnclosingRequest;

/* JADX INFO: loaded from: classes.dex */
class zzcw implements zzab {
    private final String zzaAM = zza("GoogleTagManager", "4.00", Build.VERSION.RELEASE, zzc(Locale.getDefault()), Build.MODEL, Build.ID);
    private final HttpClient zzaAN;
    private zza zzaAO;
    private final Context zzaAv;

    public interface zza {
        void zza(zzap zzapVar);

        void zzb(zzap zzapVar);

        void zzc(zzap zzapVar);
    }

    zzcw(HttpClient httpClient, Context context, zza zzaVar) {
        this.zzaAv = context.getApplicationContext();
        this.zzaAN = httpClient;
        this.zzaAO = zzaVar;
    }

    private HttpEntityEnclosingRequest zza(URL url) {
        BasicHttpEntityEnclosingRequest basicHttpEntityEnclosingRequest;
        URISyntaxException e;
        try {
            basicHttpEntityEnclosingRequest = new BasicHttpEntityEnclosingRequest("GET", url.toURI().toString());
            try {
                basicHttpEntityEnclosingRequest.addHeader("User-Agent", this.zzaAM);
            } catch (URISyntaxException e2) {
                e = e2;
                zzbf.zzac("Exception sending hit: " + e.getClass().getSimpleName());
                zzbf.zzac(e.getMessage());
            }
        } catch (URISyntaxException e3) {
            basicHttpEntityEnclosingRequest = null;
            e = e3;
        }
        return basicHttpEntityEnclosingRequest;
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
                zzbf.zzab("Error Writing hit to log...");
            }
        }
        zzbf.zzab(stringBuffer.toString());
    }

    static String zzc(Locale locale) {
        if (locale == null || locale.getLanguage() == null || locale.getLanguage().length() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(locale.getLanguage().toLowerCase());
        if (locale.getCountry() != null && locale.getCountry().length() != 0) {
            sb.append("-").append(locale.getCountry().toLowerCase());
        }
        return sb.toString();
    }

    String zza(String str, String str2, String str3, String str4, String str5, String str6) {
        return String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", str, str2, str3, str4, str5, str6);
    }

    URL zzd(zzap zzapVar) {
        try {
            return new URL(zzapVar.zztk());
        } catch (MalformedURLException e) {
            zzbf.zzZ("Error trying to parse the GTM url.");
            return null;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzab
    public boolean zzfk() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zzaAv.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzbf.zzab("...no network connectivity");
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzab
    public void zzt(List<zzap> list) {
        boolean z;
        int iMin = Math.min(list.size(), 40);
        boolean z2 = true;
        int i = 0;
        while (i < iMin) {
            zzap zzapVar = list.get(i);
            URL urlZzd = zzd(zzapVar);
            if (urlZzd == null) {
                zzbf.zzac("No destination: discarding hit.");
                this.zzaAO.zzb(zzapVar);
                z = z2;
            } else {
                HttpEntityEnclosingRequest httpEntityEnclosingRequestZza = zza(urlZzd);
                if (httpEntityEnclosingRequestZza == null) {
                    this.zzaAO.zzb(zzapVar);
                    z = z2;
                } else {
                    HttpHost httpHost = new HttpHost(urlZzd.getHost(), urlZzd.getPort(), urlZzd.getProtocol());
                    httpEntityEnclosingRequestZza.addHeader("Host", httpHost.toHostString());
                    zza(httpEntityEnclosingRequestZza);
                    if (z2) {
                        try {
                            zzbk.zzan(this.zzaAv);
                            z2 = false;
                        } catch (ClientProtocolException e) {
                            zzbf.zzac("ClientProtocolException sending hit; discarding hit...");
                            this.zzaAO.zzb(zzapVar);
                            z = z2;
                        } catch (IOException e2) {
                            zzbf.zzac("Exception sending hit: " + e2.getClass().getSimpleName());
                            zzbf.zzac(e2.getMessage());
                            this.zzaAO.zzc(zzapVar);
                            z = z2;
                        }
                    }
                    HttpResponse httpResponseExecute = this.zzaAN.execute(httpHost, httpEntityEnclosingRequestZza);
                    int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
                    HttpEntity entity = httpResponseExecute.getEntity();
                    if (entity != null) {
                        entity.consumeContent();
                    }
                    if (statusCode != 200) {
                        zzbf.zzac("Bad response: " + httpResponseExecute.getStatusLine().getStatusCode());
                        this.zzaAO.zzc(zzapVar);
                    } else {
                        this.zzaAO.zza(zzapVar);
                    }
                    z = z2;
                }
            }
            i++;
            z2 = z;
        }
    }
}
