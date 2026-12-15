package com.native.client.http;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes.dex */
public class RbxHttpPostRequest extends AsyncTask<Void, Void, HttpResponse> {
    private HttpAgent.HttpHeader[] mHeaderList;
    private String mPostParams;
    OnRbxHttpRequestFinished mRequestFinished;
    private String mUrl;
    private String TAG = "NativeHTTPPostRequest";
    HttpResponse mResponse = null;

    public RbxHttpPostRequest(String url, String postParams, HttpAgent.HttpHeader[] headerList, OnRbxHttpRequestFinished req) {
        this.mUrl = null;
        this.mPostParams = null;
        this.mHeaderList = null;
        this.mRequestFinished = null;
        this.mRequestFinished = req;
        this.mUrl = url;
        this.mPostParams = postParams;
        this.mHeaderList = headerList;
        if (postParams == null) {
            this.mPostParams = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public HttpResponse doInBackground(Void... arg0) {
        this.mResponse = HttpAgent.readUrl(this.mUrl, this.mPostParams, this.mHeaderList);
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
