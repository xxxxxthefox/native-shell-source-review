package com.native.client.signup;

import android.os.AsyncTask;
import com.facebook.internal.AnalyticsEvents;
import com.flurry.android.Constants;
import com.native.client.NativeSettings;
import com.native.client.Utils;
import com.native.client.http.HttpAgent;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public abstract class SignUpAsyncTask extends AsyncTask<Void, Void, SignUpResult> {
    public static final String TAG = "native.signup";
    protected int day;
    protected String email;
    protected int gender;
    protected SignUpAsyncTaskListener listener;
    protected int month;
    protected String password;
    protected String username;
    protected int year;
    private String s3 = "Z^#q";
    private String s1 = "Fu.*mJ";
    private String s4 = "l%=f~RIW";
    private String s2 = "L65HQ,v?K";
    private String s5 = "hC39$";
    private String s7 = "qb@Wl";
    private String s8 = "Av=M";
    private String s10 = "B7YpO";
    private String s6 = "jEda0J~i";
    private String s9 = "HZmfcyG9,F";
    private final boolean useRbxUserToken = true;

    public interface SignUpAsyncTaskListener {
        void onSignUpPostExecuteFailed(SignUpResult signUpResult);

        void onSignUpPostExecuteSuccess(SignUpResult signUpResult);
    }

    protected abstract SignUpResult doSignupRequest(String str, String str2, HttpAgent.HttpHeader[] httpHeaderArr);

    public SignUpAsyncTask(int gender, int year, int month, int day, String email, String username, String password, SignUpAsyncTaskListener listener) {
        this.username = null;
        this.password = null;
        this.gender = 0;
        this.email = null;
        this.listener = listener;
        this.username = username;
        this.password = password;
        this.gender = gender;
        this.year = year;
        this.month = month;
        this.day = day;
        this.email = email;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public SignUpResult doInBackground(Void... arg0) {
        try {
            String lUsername = URLEncoder.encode(this.username, "UTF-8");
            try {
                String lPassword = URLEncoder.encode(this.password, "UTF-8");
                HttpAgent.HttpHeader[] headerList = getHeaderList(lUsername);
                return doSignupRequest(lUsername, lPassword, headerList);
            } catch (UnsupportedEncodingException e) {
                SignUpResult result = new SignUpResult();
                result.status.add(SignUpResult.StatusPasswordInvalid);
                return result;
            }
        } catch (UnsupportedEncodingException e2) {
            SignUpResult result2 = new SignUpResult();
            result2.status.add(SignUpResult.StatusUsernameContainsInvalidCharacters);
            return result2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(SignUpResult result) {
        super.onPostExecute(result);
        if (this.listener != null) {
            if (result.isOk()) {
                this.listener.onSignUpPostExecuteSuccess(result);
            } else {
                this.listener.onSignUpPostExecuteFailed(result);
            }
        }
    }

    protected String getDateOfBirthParamValue() {
        int adjustedMonth = this.month + 1;
        return Utils.format("%d/%d/%d", Integer.valueOf(adjustedMonth), Integer.valueOf(this.day), Integer.valueOf(this.year));
    }

    protected String getGenderParamValue() {
        if (this.gender == 1) {
            return "Male";
        }
        if (this.gender != 2) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
        return "Female";
    }

    protected HttpAgent.HttpHeader[] getHeaderList(String username) {
        String s;
        String hash = null;
        try {
            if (NativeSettings.isTestSite()) {
                s = this.s6 + this.s7 + this.s8 + this.s9 + this.s10 + username;
            } else {
                s = this.s1 + this.s2 + this.s3 + this.s4 + this.s5 + username;
            }
            hash = computeHash(s);
        } catch (Exception e) {
        }
        if (hash == null) {
            return null;
        }
        HttpAgent.HttpHeader header = new HttpAgent.HttpHeader();
        header.header = "X-RBXUSER-TOKEN";
        header.value = hash;
        HttpAgent.HttpHeader[] headerList = {header};
        return headerList;
    }

    private String computeHash(String input) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        digest.reset();
        byte[] byteData = digest.digest(input.getBytes("UTF-8"));
        StringBuffer sb = new StringBuffer();
        for (byte b : byteData) {
            sb.append(Integer.toString((b & Constants.UNKNOWN) + 256, 16).substring(1));
        }
        return sb.toString();
    }
}
