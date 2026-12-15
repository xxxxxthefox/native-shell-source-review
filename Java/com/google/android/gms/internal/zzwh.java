package com.google.android.gms.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.FullWalletRequest;
import com.google.android.gms.wallet.MaskedWalletRequest;
import com.google.android.gms.wallet.NotifyTransactionStatusRequest;
import com.google.android.gms.wallet.Payments;
import com.google.android.gms.wallet.Wallet;

/* JADX INFO: loaded from: classes.dex */
public class zzwh implements Payments {
    @Override // com.google.android.gms.wallet.Payments
    public void changeMaskedWallet(GoogleApiClient googleApiClient, final String googleTransactionId, final String merchantTransactionId, final int requestCode) {
        googleApiClient.zza(new Wallet.zzb(googleApiClient) { // from class: com.google.android.gms.internal.zzwh.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzwi zzwiVar) {
                zzwiVar.zze(googleTransactionId, merchantTransactionId, requestCode);
                setResult(Status.zzNo);
            }
        });
    }

    @Override // com.google.android.gms.wallet.Payments
    public void checkForPreAuthorization(GoogleApiClient googleApiClient, final int requestCode) {
        googleApiClient.zza(new Wallet.zzb(googleApiClient) { // from class: com.google.android.gms.internal.zzwh.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzwi zzwiVar) {
                zzwiVar.zzhG(requestCode);
                setResult(Status.zzNo);
            }
        });
    }

    @Override // com.google.android.gms.wallet.Payments
    public void isNewUser(GoogleApiClient googleApiClient, final int requestCode) {
        googleApiClient.zza(new Wallet.zzb(googleApiClient) { // from class: com.google.android.gms.internal.zzwh.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzwi zzwiVar) {
                zzwiVar.zzhH(requestCode);
                setResult(Status.zzNo);
            }
        });
    }

    @Override // com.google.android.gms.wallet.Payments
    public void loadFullWallet(GoogleApiClient googleApiClient, final FullWalletRequest request, final int requestCode) {
        googleApiClient.zza(new Wallet.zzb(googleApiClient) { // from class: com.google.android.gms.internal.zzwh.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzwi zzwiVar) {
                zzwiVar.zza(request, requestCode);
                setResult(Status.zzNo);
            }
        });
    }

    @Override // com.google.android.gms.wallet.Payments
    public void loadMaskedWallet(GoogleApiClient googleApiClient, final MaskedWalletRequest request, final int requestCode) {
        googleApiClient.zza(new Wallet.zzb(googleApiClient) { // from class: com.google.android.gms.internal.zzwh.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzwi zzwiVar) {
                zzwiVar.zza(request, requestCode);
                setResult(Status.zzNo);
            }
        });
    }

    @Override // com.google.android.gms.wallet.Payments
    public void notifyTransactionStatus(GoogleApiClient googleApiClient, final NotifyTransactionStatusRequest request) {
        googleApiClient.zza(new Wallet.zzb(googleApiClient) { // from class: com.google.android.gms.internal.zzwh.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzwi zzwiVar) {
                zzwiVar.zza(request);
                setResult(Status.zzNo);
            }
        });
    }
}
