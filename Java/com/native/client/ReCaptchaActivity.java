package com.native.client;

import android.content.Intent;
import android.lib.recaptcha.ReCaptcha;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.design.widget.TextInputLayout;
import android.support.v7.app.AppCompatActivity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.native.client.http.HttpAgent;
import com.native.client.http.HttpResponse;

/* JADX INFO: loaded from: classes.dex */
public class ReCaptchaActivity extends AppCompatActivity implements ReCaptcha.OnShowChallengeListener, View.OnClickListener {
    public static final String ACTION = "ACTION_EXTRA";
    public static final int ACTION_LOGIN = 1;
    public static final int ACTION_NONE = 0;
    public static final int ACTION_SIGNUP = 2;
    public static final int ACTIVITY_REQUEST_CODE = 989;
    private static final String RECAPTCHA_PUBLIC_KEY = "6Le88gcTAAAAALG04IFgQDENWlQmc_hy_3tdF1yY";
    public static final String USERNAME = "USERNAME_EXTRA";
    private int action = 0;
    private EditText captchaText;
    private TextInputLayout captchaTextLayout;
    private View container;
    private ProgressBar progress;
    private ReCaptcha reCaptcha;
    private Button reloadButton;
    private String token;
    private String username;
    private Button verifyButton;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recaptcha);
        Intent intent = getIntent();
        if (intent != null) {
            this.username = intent.getStringExtra(USERNAME);
            this.action = intent.getIntExtra(ACTION, 0);
        }
        if (this.action == 0) {
            finish();
        }
        this.reCaptcha = (ReCaptcha) findViewById(R.id.recaptcha);
        this.progress = (ProgressBar) findViewById(R.id.progress);
        this.container = findViewById(R.id.container);
        this.captchaText = (EditText) findViewById(R.id.captcha_input);
        this.verifyButton = (Button) findViewById(R.id.verify);
        this.reloadButton = (Button) findViewById(R.id.reload);
        this.captchaTextLayout = (TextInputLayout) findViewById(R.id.captcha_input_layout);
        this.captchaTextLayout.setErrorEnabled(true);
        this.captchaTextLayout.setError(null);
        this.captchaText.setImeOptions(4);
        this.captchaText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.ReCaptchaActivity.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 4) {
                    return false;
                }
                ReCaptchaActivity.this.validateCaptcha();
                return true;
            }
        });
        this.container.setOnClickListener(this);
        this.verifyButton.setOnClickListener(this);
        this.reloadButton.setOnClickListener(this);
        this.verifyButton.setEnabled(false);
        showChallenge();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == this.container) {
            clearInputFocus();
        } else if (v == this.verifyButton) {
            validateCaptcha();
        } else if (v == this.reloadButton) {
            showChallenge();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showChallenge() {
        this.progress.setVisibility(0);
        this.reCaptcha.setVisibility(8);
        this.captchaText.setText("");
        this.captchaTextLayout.setError(null);
        this.reCaptcha.showChallengeAsync(RECAPTCHA_PUBLIC_KEY, this);
    }

    @Override // android.lib.recaptcha.ReCaptcha.OnShowChallengeListener
    public void onChallengeShown(boolean shown, String token) {
        this.progress.setVisibility(8);
        this.token = token;
        if (shown) {
            this.reCaptcha.setVisibility(0);
            this.verifyButton.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validateCaptcha() {
        clearInputFocus();
        this.verifyButton.setEnabled(false);
        this.progress.setVisibility(0);
        this.reCaptcha.setVisibility(8);
        CaptchaTask task = new CaptchaTask(this.username, this.token, this.captchaText.getText().toString(), this.action);
        task.execute(new Void[0]);
    }

    private void clearInputFocus() {
        if (this.captchaText.hasFocus()) {
            this.captchaText.clearFocus();
            Utils.hideKeyboard(this.captchaText);
        }
    }

    private class CaptchaTask extends AsyncTask<Void, Void, HttpResponse> {
        private int action;
        private String answer;
        private String token;
        private String username;

        public CaptchaTask(String username, String token, String answer, int action) {
            this.username = username;
            this.token = token;
            this.answer = answer;
            this.action = action;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public HttpResponse doInBackground(Void... args) {
            String params = Utils.format("username=%s&recaptcha_challenge_field=%s&recaptcha_response_field=%s", this.username, this.token, this.answer);
            String url = null;
            if (this.action == 1) {
                url = NativeSettings.loginCaptchaValidateUrl();
            } else if (this.action == 2) {
                url = NativeSettings.signupCaptchaValidateUrl();
            }
            if (url == null) {
                return null;
            }
            HttpResponse mResponse = HttpAgent.readUrl(url, params, null);
            return mResponse;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(HttpResponse httpResponse) {
            if (httpResponse != null && httpResponse.responseCode() == 200) {
                ReCaptchaActivity.this.setResult(-1);
                ReCaptchaActivity.this.finish();
            } else {
                Toast.makeText(ReCaptchaActivity.this.getApplicationContext(), R.string.captchaFailed, 0).show();
                ReCaptchaActivity.this.showChallenge();
            }
        }
    }
}
