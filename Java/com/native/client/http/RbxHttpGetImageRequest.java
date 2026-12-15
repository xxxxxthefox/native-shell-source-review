package com.native.client.http;

import android.graphics.Bitmap;
import android.os.AsyncTask;

/* JADX INFO: loaded from: classes.dex */
public class RbxHttpGetImageRequest extends AsyncTask<Void, Void, Void> {
    OnRbxHttpBitmapRequestFinished mRequestFinished;
    private String mUrl;
    private String TAG = "RbxHttpGetImageRequest";
    private Bitmap mResponse = null;

    public RbxHttpGetImageRequest(String url, OnRbxHttpBitmapRequestFinished req) {
        this.mUrl = null;
        this.mRequestFinished = null;
        this.mRequestFinished = req;
        this.mUrl = url;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... arg0) {
        this.mResponse = HttpAgent.readUrlToBitmap(this.mUrl);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Void result) {
        super.onPostExecute(result);
        this.mRequestFinished.onFinished(this.mResponse);
    }
}
