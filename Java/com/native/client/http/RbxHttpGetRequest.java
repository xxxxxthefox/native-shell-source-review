package com.native.client.http;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes.dex */
public class RbxHttpGetRequest extends AsyncTask<Void, Void, HttpResponse> {
    OnRbxHttpRequestFinished mRequestFinished;
    private String mUrl;
    private String TAG = "NativeHTTPGetRequest";
    private HttpResponse mResponse = null;

    public RbxHttpGetRequest(String url, OnRbxHttpRequestFinished req) {
        this.mUrl = null;
        this.mRequestFinished = null;
        this.mRequestFinished = req;
        this.mUrl = url;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public HttpResponse doInBackground(Void... arg0) {
        this.mResponse = HttpAgent.readUrl(this.mUrl, null, null);
        return this.mResponse;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(HttpResponse result) {
        super.onPostExecute(result);
        this.mRequestFinished.onFinished(this.mResponse);
    }

    public void execute() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
