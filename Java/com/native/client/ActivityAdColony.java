package com.native.client;

import android.content.Intent;
import android.os.Bundle;
import com.jirbo.adcolony.AdColony;
import com.jirbo.adcolony.AdColonyAd;
import com.jirbo.adcolony.AdColonyAdListener;
import com.jirbo.adcolony.AdColonyVideoAd;

/* JADX INFO: loaded from: classes.dex */
public class ActivityAdColony extends NativeActivity implements AdColonyAdListener {
    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        if (savedInstance != null) {
            finish();
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        AdColony.resume(this);
        showVideoAd();
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        AdColony.pause();
    }

    private void showVideoAd() {
        AdColonyVideoAd ad = new AdColonyVideoAd().withListener((AdColonyAdListener) this);
        ad.show();
    }

    @Override // com.jirbo.adcolony.AdColonyAdListener
    public void onAdColonyAdStarted(AdColonyAd ad) {
    }

    @Override // com.jirbo.adcolony.AdColonyAdListener
    public void onAdColonyAdAttemptFinished(AdColonyAd ad) {
        Intent intent = new Intent(this, (Class<?>) ActivityGlView.class);
        intent.putExtra("shown", ad.shown());
        setResult(1, intent);
        finish();
    }
}
