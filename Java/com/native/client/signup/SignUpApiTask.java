package com.native.client.signup;

import android.util.Log;
import com.immersion.hapticmediasdk.HapticContentSDK;
import com.native.client.NativeSettings;
import com.native.client.Utils;
import com.native.client.http.HttpAgent;
import com.native.client.http.HttpResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SignUpApiTask extends SignUpAsyncTask {
    private static final String ReasonBirthdayInvalid = "BirthdayInvalid";
    private static final String ReasonCaptcha = "Captcha";
    private static final String ReasonGenderInvalid = "GenderInvalid";
    private static final String ReasonPasswordInvalid = "PasswordInvalid";
    private static final String ReasonUsernameInvalid = "UsernameInvalid";
    private static final String ReasonUsernameTaken = "UsernameTaken";
    private static HashMap<String, Integer> errorWeightMap = new HashMap<>();

    static {
        errorWeightMap.put("UsernameTaken", 1);
        errorWeightMap.put("UsernameInvalid", 2);
        errorWeightMap.put("PasswordInvalid", 3);
        errorWeightMap.put("GenderInvalid", 4);
        errorWeightMap.put("BirthdayInvalid", 5);
        errorWeightMap.put("Captcha", Integer.valueOf(HapticContentSDK.f15b04440444044404440444));
    }

    public SignUpApiTask(int mGender, int mYear, int mMonth, int mDay, String mEmail, String mUsername, String mPassword, SignUpAsyncTask.SignUpAsyncTaskListener listener) {
        super(mGender, mYear, mMonth, mDay, mEmail, mUsername, mPassword, listener);
    }

    @Override // com.native.client.signup.SignUpAsyncTask
    protected SignUpResult doSignupRequest(String username, String password, HttpAgent.HttpHeader[] headerList) {
        String gender = getGenderParamValue();
        String dateOfBirth = getDateOfBirthParamValue();
        return doSignupRequest(username, password, gender, dateOfBirth, headerList);
    }

    protected SignUpResult doSignupRequest(String username, String password, String gender, String dateOfBirth, HttpAgent.HttpHeader[] headerList) {
        String params = Utils.format("username=%s&password=%s&gender=%s&birthday=%s", username, password, gender, dateOfBirth);
        Log.i(SignUpAsyncTask.TAG, "SignUpApiTask.doSignupRequest() params:" + params);
        String url = NativeSettings.signUpApiUrl();
        HttpResponse mResponse = HttpAgent.readUrl(url, params, headerList);
        int code = mResponse.responseCode();
        String body = mResponse.responseBodyAsString();
        SignUpResult result = new SignUpResult();
        result.code = code;
        result.url = url;
        result.message = body;
        Log.i(SignUpAsyncTask.TAG, "SignUpApiTask.doSignupRequest() code:" + code);
        if (code == 200 || code == 403) {
            try {
                JSONObject json = new JSONObject(body);
                int userId = json.optInt("userId", -1);
                if (userId != -1) {
                    result.status.add(SignUpResult.StatusOK);
                } else {
                    JSONArray jsonArray = json.optJSONArray("reasons");
                    addToSignUpStatus(result.status, jsonArray);
                }
            } catch (JSONException e) {
                result.status.add(SignUpResult.StatusJsonError);
            }
        } else {
            result.status.add(SignUpResult.StatusServerError);
        }
        return result;
    }

    private void addToSignUpStatus(ArrayList<String> errorList, JSONArray jsonArray) {
        if (jsonArray != null) {
            for (int i = 0; i < jsonArray.length(); i++) {
                String reason = jsonArray.optString(i, null);
                if (reason != null) {
                    errorList.add(getSignUpStatus(reason));
                }
            }
            if (errorList.size() > 1) {
                Collections.sort(errorList, new Comparator<String>() { // from class: com.native.client.signup.SignUpApiTask.1
                    @Override // java.util.Comparator
                    public int compare(String lhs, String rhs) {
                        Integer left = (Integer) SignUpApiTask.errorWeightMap.get(lhs);
                        if (left == null) {
                            left = 1000;
                        }
                        Integer right = (Integer) SignUpApiTask.errorWeightMap.get(rhs);
                        if (right == null) {
                            right = 1000;
                        }
                        return left.intValue() - right.intValue();
                    }
                });
            }
            Log.w(SignUpAsyncTask.TAG, "SignUpApiTask.getErrorReason() errorList:" + errorList);
        }
    }

    public String getSignUpStatus(String value) {
        if (value.equals("UsernameTaken")) {
            return "UsernameTaken";
        }
        if (value.equals("UsernameInvalid")) {
            return "UsernameInvalid";
        }
        if (value.equals("Captcha")) {
            return "Captcha";
        }
        if (value.equals("BirthdayInvalid")) {
            return "BirthdayInvalid";
        }
        if (value.equals("PasswordInvalid")) {
            return "PasswordInvalid";
        }
        if (value.equals("GenderInvalid")) {
            return "GenderInvalid";
        }
        return value;
    }
}
