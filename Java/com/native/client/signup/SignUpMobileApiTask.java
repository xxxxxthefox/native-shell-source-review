package com.native.client.signup;

import com.native.client.NativeSettings;
import com.native.client.http.HttpAgent;
import com.native.client.http.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SignUpMobileApiTask extends SignUpAsyncTask {
    public SignUpMobileApiTask(int mGender, int mYear, int mMonth, int mDay, String mEmail, String mUsername, String mPassword, SignUpAsyncTask.SignUpAsyncTaskListener listener) {
        super(mGender, mYear, mMonth, mDay, mEmail, mUsername, mPassword, listener);
    }

    @Override // com.native.client.signup.SignUpAsyncTask
    protected SignUpResult doSignupRequest(String username, String password, HttpAgent.HttpHeader[] headerList) {
        String gender = getGenderParamValue();
        String dateOfBirth = getDateOfBirthParamValue();
        return doSignupRequest(username, password, gender, dateOfBirth, this.email, headerList);
    }

    protected SignUpResult doSignupRequest(String username, String password, String gender, String dateOfBirth, String email, HttpAgent.HttpHeader[] headerList) {
        String url = NativeSettings.signUpUrl();
        HttpResponse mResponse = HttpAgent.readUrl(url, NativeSettings.signUpUrlArgs(username, password, gender, dateOfBirth, email), headerList);
        String body = mResponse.responseBodyAsString();
        SignUpResult result = new SignUpResult();
        result.code = mResponse.responseCode();
        result.url = url;
        result.message = body;
        try {
            JSONObject json = new JSONObject(body);
            String statusString = json.getString("Status");
            result.status.add(getSignUpStatus(statusString));
        } catch (JSONException e) {
            result.status.add(SignUpResult.StatusJsonError);
        }
        return result;
    }

    public String getSignUpStatus(String value) {
        if (value.equals(SignUpResult.StatusOK)) {
            return SignUpResult.StatusOK;
        }
        if (value.equals("Already Taken")) {
            return SignUpResult.StatusUsernameTaken;
        }
        if (value.equals("Invalid username")) {
            return SignUpResult.StatusUsernameInvalid;
        }
        if (value.equals("Invalid Characters Used")) {
            return SignUpResult.StatusUsernameContainsInvalidCharacters;
        }
        if (value.equals("Username Cannot Contain Spaces")) {
            return SignUpResult.StatusUsernameCannotContainSpaces;
        }
        if (value.equals("AccountCreationFloodcheck")) {
            return SignUpResult.StatusCaptcha;
        }
        return value;
    }
}
