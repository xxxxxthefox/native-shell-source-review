package com.native.client;

import android.app.DialogFragment;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.GraphResponse;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.ShareConstants;
import com.flurry.android.Constants;
import com.native.client.components.OnRbxClicked;
import com.native.client.components.OnRbxDateChanged;
import com.native.client.components.OnRbxFocusChanged;
import com.native.client.components.RbxBirthdayPicker;
import com.native.client.components.RbxButton;
import com.native.client.components.RbxEditText;
import com.native.client.components.RbxGenderPicker;
import com.native.client.components.RbxProgressButton;
import com.native.client.components.RbxTextView;
import com.native.client.http.HttpAgent;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.RbxReportingManager;
import com.native.client.managers.SessionManager;
import com.native.client.signup.SignUpApiTask;
import com.native.client.signup.SignUpResult;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSignUp extends DialogFragment implements NotificationManager.Observer {
    public static final String FRAGMENT_TAG = "signup_window";
    private static String ctx = "signup";
    private long taskStartTime;
    private RbxButton mCancelButton = null;
    private EditText mUsernameEditText = null;
    private RbxEditText mUsernameField = null;
    private RbxEditText mPasswordField = null;
    private EditText mPasswordEditText = null;
    private EditText mPasswordVerifyEditText = null;
    private RbxEditText mPasswordVerifyField = null;
    private RbxGenderPicker mGenderPicker = null;
    private RbxBirthdayPicker mBirthdayPicker = null;
    private RbxEditText mEmailField = null;
    private EditText mEmailEditText = null;
    private RbxProgressButton mSignUpButton = null;
    private TextView mAgreementTextView = null;
    private RbxButton mLoginButton = null;
    private LinearLayout mCardBackground = null;
    private String mUsername = null;
    private String mPassword = null;
    private String mPasswordVerify = null;
    private String mEmail = null;
    int mYear = -1;
    int mMonth = -1;
    int mDay = -1;
    boolean mDateSelected = false;
    private int mGender = 0;
    private boolean mIsCanceling = false;
    private Validation mUsernameValidation = Validation.BLANK;
    private Validation mPasswordValidation = Validation.BLANK;
    private Validation mPasswordVerifyValidation = Validation.BLANK;
    private Validation mEmailVerifyValidation = Validation.BLANK;
    private Validation mBirthdayValidation = Validation.INVALID;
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
    private int mDialogWidth = 0;
    private View mViewRef = null;
    private com.native.client.signup.SignUpAsyncTask.SignUpAsyncTaskListener signUpApiListener = new SignUpResponseListener();

    private enum Validation {
        BLANK,
        VALID,
        INVALID
    }

    private enum ValidationOp {
        USERNAME,
        PASSWORD
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, getTheme());
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int containerId = NativeSettings.isPhone() ? R.layout.fragment_sign_up_card_phone : R.layout.fragment_sign_up_card_tablet;
        View view = inflater.inflate(R.layout.fragment_signup_new, container, false);
        LinearLayout swapContainer = (LinearLayout) view.findViewById(R.id.fragment_sign_up_swap_container);
        View cardContainer = inflater.inflate(containerId, swapContainer);
        LinearLayout innerContainer = (LinearLayout) cardContainer.findViewById(R.id.fragment_sign_up_card_inner_container);
        inflater.inflate(R.layout.fragment_sign_up_card_common, innerContainer);
        LinearLayout bg = (LinearLayout) view.findViewById(R.id.fragment_sign_up_background);
        bg.setOnClickListener(null);
        this.mCancelButton = (RbxButton) view.findViewById(R.id.fragment_sign_up_cancel_btn);
        this.mUsernameField = (RbxEditText) view.findViewById(R.id.fragment_sign_up_username);
        this.mUsernameEditText = this.mUsernameField.getTextBox();
        this.mPasswordField = (RbxEditText) view.findViewById(R.id.fragment_sign_up_password);
        this.mPasswordEditText = this.mPasswordField.getTextBox();
        this.mPasswordVerifyField = (RbxEditText) view.findViewById(R.id.fragment_sign_up_password_verify);
        this.mPasswordVerifyEditText = this.mPasswordVerifyField.getTextBox();
        this.mGenderPicker = (RbxGenderPicker) view.findViewById(R.id.fragment_sign_up_gender_picker);
        this.mBirthdayPicker = (RbxBirthdayPicker) view.findViewById(R.id.fragment_sign_up_birthday_picker);
        this.mEmailField = (RbxEditText) view.findViewById(R.id.fragment_sign_up_email);
        this.mEmailEditText = this.mEmailField.getTextBox();
        this.mSignUpButton = (RbxProgressButton) view.findViewById(R.id.fragment_sign_up_submit_btn);
        this.mSignUpButton.setVisibility(0);
        this.mAgreementTextView = (TextView) view.findViewById(R.id.fragment_sign_up_agreement);
        this.mLoginButton = (RbxButton) view.findViewById(R.id.fragment_sign_up_login_btn);
        this.mCardBackground = (LinearLayout) view.findViewById(R.id.fragment_sign_up_inner_background);
        if (AndroidAppSettings.EnableLoginLogoutSignupWithApi()) {
            this.mEmailField.setVisibility(8);
        }
        this.mViewRef = view;
        this.mUsernameEditText.requestFocus();
        Utils.showKeyboard(this.mViewRef, this.mUsernameEditText);
        this.mUsernameEditText.setImeOptions(5);
        this.mUsernameEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentSignUp.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 5) {
                    return false;
                }
                FragmentSignUp.this.mPasswordField.requestFocus();
                return true;
            }
        });
        this.mUsernameField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentSignUp.2
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!FragmentSignUp.this.mIsCanceling && !hasFocus) {
                    FragmentSignUp.this.doValidationTask(ValidationOp.USERNAME);
                }
            }
        });
        this.mPasswordEditText.setImeOptions(5);
        this.mPasswordEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentSignUp.3
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 5) {
                    return false;
                }
                FragmentSignUp.this.mPasswordVerifyField.requestFocus();
                return true;
            }
        });
        this.mPasswordField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentSignUp.4
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!FragmentSignUp.this.mIsCanceling && !hasFocus) {
                    FragmentSignUp.this.doValidationTask(ValidationOp.PASSWORD);
                }
            }
        });
        this.mPasswordVerifyEditText.setImeOptions(AndroidAppSettings.EnableLoginLogoutSignupWithApi() ? 6 : 5);
        this.mPasswordVerifyEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentSignUp.5
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == 5) {
                    FragmentSignUp.this.mEmailField.requestFocus();
                    return true;
                }
                if (actionId == 6) {
                    FragmentSignUp.this.mPasswordVerifyEditText.clearFocus();
                    Utils.hideKeyboard(FragmentSignUp.this.mViewRef);
                    return true;
                }
                return false;
            }
        });
        this.mPasswordVerifyField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentSignUp.6
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!FragmentSignUp.this.mIsCanceling && !hasFocus) {
                    FragmentSignUp.this.doPasswordVerifyValidation(true);
                }
            }
        });
        this.mEmailEditText.setImeOptions(6);
        this.mEmailEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentSignUp.7
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 6) {
                    return false;
                }
                FragmentSignUp.this.mEmailEditText.clearFocus();
                Utils.hideKeyboard(FragmentSignUp.this.mViewRef);
                return true;
            }
        });
        this.mEmailField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentSignUp.8
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!FragmentSignUp.this.mIsCanceling && !hasFocus) {
                    FragmentSignUp.this.doEmailValidation();
                }
            }
        });
        this.mBirthdayPicker.setRbxDateChangedListener(new OnRbxDateChanged() { // from class: com.native.client.FragmentSignUp.9
            @Override // com.native.client.components.OnRbxDateChanged
            public void dateChanged(int field, int newValue) {
                switch (field) {
                    case 0:
                        FragmentSignUp.this.mDay = newValue;
                        break;
                    case 1:
                        FragmentSignUp.this.mMonth = newValue;
                        break;
                    case 2:
                        FragmentSignUp.this.mYear = newValue;
                        break;
                }
                FragmentSignUp.this.onDateSet();
            }
        });
        this.mLoginButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSignUp.10
            @Override // android.view.View.OnClickListener
            public void onClick(View x) {
                FragmentSignUp.this.switchToLogin();
            }
        });
        this.mCancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentSignUp.11
            @Override // android.view.View.OnClickListener
            public void onClick(View x) {
                FragmentSignUp.this.mIsCanceling = true;
                RbxAnalytics.fireButtonClick(FragmentSignUp.ctx, "close");
                FragmentSignUp.this.closeDialog();
            }
        });
        this.mSignUpButton.setOnRbxClickedListener(new OnRbxClicked() { // from class: com.native.client.FragmentSignUp.12
            @Override // com.native.client.components.OnRbxClicked
            public void onClick(View v) {
                FragmentSignUp.this.onSignUpClicked(true);
            }
        });
        Utils.makeTextViewHtml(getActivity(), this.mAgreementTextView, getString(R.string.SignupFinePrintAndroid));
        this.mAgreementTextView.setTextIsSelectable(false);
        Bundle args = getArguments();
        if (args != null) {
            this.mDialogWidth = args.getInt("dialogWidth", 0);
            if (args.getBoolean("isActivityMain")) {
                View tCont = view.findViewById(R.id.fragment_sign_up_inner_background);
                RbxTextView signupText = (RbxTextView) view.findViewById(R.id.fragment_signup_header_txt);
                tCont.setPadding(tCont.getPaddingLeft(), tCont.getPaddingTop() / 2, tCont.getPaddingRight(), tCont.getPaddingBottom());
                float size = signupText.getTextSize() * 0.9f;
                signupText.setTextSize(2, Utils.pixelToDp(size));
            }
        }
        RbxAnalytics.fireScreenLoaded(ctx);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchToLogin() {
        RbxAnalytics.fireButtonClick(ctx, "login");
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_left, R.animator.slide_out_to_right);
        FragmentLogin fragment = new FragmentLogin();
        ft.hide(this);
        ft.replace(Utils.getCurrentActivityId(getActivity()), fragment, FragmentLogin.FRAGMENT_TAG);
        ft.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String computeHash(String input) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        digest.reset();
        byte[] byteData = digest.digest(input.getBytes("UTF-8"));
        StringBuffer sb = new StringBuffer();
        for (byte b : byteData) {
            sb.append(Integer.toString((b & Constants.UNKNOWN) + 256, 16).substring(1));
        }
        return sb.toString();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        if (getActivity() != null) {
            Utils.sendAnalyticsScreen("AboutScreen");
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    public void onDateSet() {
        if (this.mYear != -1 && this.mMonth != -1 && this.mDay != -1) {
            this.mBirthdayPicker.clearError();
            Calendar cal = new GregorianCalendar(this.mYear, this.mMonth, this.mDay);
            DateUtils.formatDateTime(null, cal.getTimeInMillis(), 524304);
            this.mDateSelected = true;
            Date d = new Date();
            long diff = (d.getTime() - cal.getTimeInMillis()) / 1000;
            if (diff / 31556952 < 13) {
                this.mEmailField.setHintText(R.string.EmailRequirementsUnder13);
                this.mEmailField.setLongHintText(R.string.SignupUnder13Warning);
                this.mEmailEditText.setText("");
                return;
            }
            this.mEmailField.setHintText(R.string.EmailWord);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldError(RbxEditText field, int resId) {
        field.showErrorText(resId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldError(RbxEditText field, String error) {
        field.showErrorText(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldSuccess(RbxEditText field, int resId) {
        field.showSuccessText(resId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldSuccess(RbxEditText field, String msg) {
        field.showSuccessText(msg);
    }

    public void onSignUpClicked(boolean isUserAction) {
        if (isUserAction) {
            RbxAnalytics.fireButtonClick(ctx, "submit");
        }
        getStringsFromUi();
        this.mGender = this.mGenderPicker.getValue();
        this.mSignUpButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.SignupValidating);
        lockFields();
        final Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
        mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentSignUp.13
            @Override // java.lang.Runnable
            public void run() {
                String error = "";
                String field = "";
                if (FragmentSignUp.this.mUsername.equals("")) {
                    error = "Empty";
                    field = SessionManager.USERNAME_KEY;
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.SignupNoUsername);
                }
                if (FragmentSignUp.this.mPassword.equals("")) {
                    error = "Empty";
                    field = "password";
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mPasswordField, R.string.SignupNoPassword);
                }
                if (!error.isEmpty() && !field.isEmpty()) {
                    RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, error, true);
                    FragmentSignUp.this.unlockFields();
                    return;
                }
                FragmentSignUp.this.doPasswordVerifyValidation(true);
                FragmentSignUp.this.doEmailValidation();
                FragmentSignUp.this.doBirthdayValidation();
                if (FragmentSignUp.this.mUsernameValidation != Validation.VALID || FragmentSignUp.this.mBirthdayValidation != Validation.VALID || FragmentSignUp.this.mPasswordValidation != Validation.VALID || FragmentSignUp.this.mPasswordVerifyValidation != Validation.VALID || FragmentSignUp.this.mEmailVerifyValidation == Validation.INVALID) {
                    FragmentSignUp.this.unlockFields();
                } else {
                    mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentSignUp.13.1
                        @Override // java.lang.Runnable
                        public void run() {
                            FragmentSignUp.this.mSignUpButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.RegisteringWord);
                            FragmentSignUp.this.taskStartTime = System.currentTimeMillis();
                            if (AndroidAppSettings.EnableLoginLogoutSignupWithApi()) {
                                new SignUpApiTask(FragmentSignUp.this.mGender, FragmentSignUp.this.mYear, FragmentSignUp.this.mMonth, FragmentSignUp.this.mDay, FragmentSignUp.this.mEmail, FragmentSignUp.this.mUsername, FragmentSignUp.this.mPassword, FragmentSignUp.this.signUpApiListener).execute(new Void[0]);
                            } else {
                                FragmentSignUp.this.new SignUpAsyncTask().execute(new Void[0]);
                            }
                        }
                    }, 1000L);
                }
            }
        }, 1000L);
    }

    public void getStringsFromUi() {
        this.mUsername = this.mUsernameEditText.getText().toString();
        this.mPassword = this.mPasswordEditText.getText().toString();
        this.mPasswordVerify = this.mPasswordVerifyEditText.getText().toString();
        this.mEmail = this.mEmailEditText.getText().toString();
    }

    public void doValidationTask(ValidationOp op) {
        getStringsFromUi();
        String field = "";
        String error = "";
        switch (op) {
            case USERNAME:
                field = SessionManager.USERNAME_KEY;
                if (AndroidAppSettings.EnableXBOXSignupRules()) {
                    if (this.mUsername.isEmpty()) {
                        setFieldError(this.mUsernameField, R.string.SignupNoUsername);
                        error = "Empty";
                    } else if (this.mUsername.length() < 3) {
                        setFieldError(this.mUsernameField, R.string.SignupXBOXUsernameTooShort);
                        error = "TooShort";
                    } else if (this.mUsername.length() > 20) {
                        setFieldError(this.mUsernameField, R.string.SignupXBOXUsernameTooLong);
                        error = "TooLong";
                    } else if (!Pattern.compile("([A-Z]|[a-z]|[0-9]|_)*").matcher(this.mUsername).matches()) {
                        setFieldError(this.mUsernameField, R.string.SignupXBOXUsernameInvalidCharacters);
                        error = "InvalidCharacters";
                    } else if (this.mUsername.charAt(0) == '_' || this.mUsername.charAt(this.mUsername.length() - 1) == '_') {
                        setFieldError(this.mUsernameField, R.string.SignupXBOXUsernameInvalidFirstOrLastCharacter);
                        error = "InvalidFirstOrLastCharacter";
                    } else if (this.mUsername.contains("__")) {
                        setFieldError(this.mUsernameField, R.string.SignupXBOXUsernameInvalidDoubleUnderscore);
                        error = "InvalidUsernameDoubleUnderscore";
                    } else {
                        new ValidationAsyncTask(op).execute(new Void[0]);
                    }
                } else if (this.mUsername.isEmpty()) {
                    setFieldError(this.mUsernameField, R.string.SignupNoUsername);
                    error = "Empty";
                } else if (this.mUsername.length() < 3) {
                    setFieldError(this.mUsernameField, R.string.SignupUsernameTooShort);
                    error = "TooShort";
                } else if (this.mUsername.length() > 20) {
                    setFieldError(this.mUsernameField, R.string.SignupUsernameTooLong);
                    error = "TooLong";
                } else {
                    new ValidationAsyncTask(op).execute(new Void[0]);
                }
                break;
            case PASSWORD:
                field = "password";
                if (AndroidAppSettings.EnableXBOXSignupRules()) {
                    if (this.mPassword.isEmpty()) {
                        setFieldError(this.mPasswordField, R.string.SignupNoPassword);
                        error = "Empty";
                    } else if (this.mUsername.equals(this.mPassword)) {
                        setFieldError(this.mPasswordField, R.string.SignupXBOXPasswordIsUsername);
                        error = "IsUsername";
                    } else if (this.mPassword.length() < 8) {
                        setFieldError(this.mPasswordField, R.string.SignupXBOXPasswordTooShort);
                        error = "TooShort";
                    } else {
                        new ValidationAsyncTask(op).execute(new Void[0]);
                    }
                } else if (!this.mPassword.isEmpty()) {
                    new ValidationAsyncTask(op).execute(new Void[0]);
                } else {
                    setFieldError(this.mPasswordField, R.string.SignupNoPassword);
                    error = "Empty";
                }
                break;
        }
        if (!error.isEmpty()) {
            RbxAnalytics.fireFormFieldValidation(ctx, field, error, true);
        }
    }

    public void doPasswordVerifyValidation(boolean warn) {
        getStringsFromUi();
        String error = "";
        if (AndroidAppSettings.EnableXBOXSignupRules()) {
            if (this.mPassword.isEmpty()) {
                setFieldError(this.mPasswordField, R.string.SignupNoPassword);
                error = "Empty";
                this.mPasswordVerifyValidation = Validation.BLANK;
            } else if (!this.mPasswordVerify.equals(this.mPassword)) {
                setFieldError(this.mPasswordVerifyField, R.string.SignupPasswordsMatch);
                error = "PasswordMismatch";
                this.mPasswordVerifyValidation = Validation.INVALID;
            } else {
                setFieldSuccess(this.mPasswordVerifyField, "");
                this.mPasswordVerifyValidation = Validation.VALID;
            }
        } else if (this.mPassword.isEmpty()) {
            setFieldError(this.mPasswordVerifyField, R.string.SignupNoPassword);
            error = "Empty";
        } else if (this.mPasswordVerify.isEmpty()) {
            setFieldError(this.mPasswordVerifyField, R.string.SignupNoVerifyPassword);
            this.mPasswordVerifyValidation = Validation.BLANK;
            error = "Empty";
        } else if (this.mPassword.equals(this.mPasswordVerify)) {
            setFieldSuccess(this.mPasswordField, (String) null);
            setFieldSuccess(this.mPasswordVerifyField, (String) null);
            this.mPasswordVerifyValidation = Validation.VALID;
        } else if (this.mPassword.length() < 4) {
            setFieldError(this.mPasswordField, R.string.SignupPasswordTooShort);
            this.mPasswordVerifyValidation = Validation.INVALID;
            error = "TooShort";
        } else if (this.mPassword.length() > 20) {
            setFieldError(this.mPasswordField, R.string.SignupPasswordTooLong);
            this.mPasswordVerifyValidation = Validation.INVALID;
            error = "TooLong";
        } else {
            setFieldError(this.mPasswordVerifyField, R.string.SignupPasswordsMatch);
            this.mPasswordVerifyValidation = Validation.INVALID;
            error = "PasswordMismatch";
        }
        if (!error.isEmpty()) {
            RbxAnalytics.fireFormFieldValidation(ctx, "password", error, true);
        }
    }

    public void doBirthdayValidation() {
        this.mBirthdayValidation = (this.mYear == -1 || this.mMonth == -1 || this.mDay == -1) ? Validation.INVALID : Validation.VALID;
        if (this.mBirthdayValidation != Validation.VALID) {
            this.mBirthdayPicker.setError();
            RbxAnalytics.fireFormFieldValidation(ctx, "birthday", "incomplete", true);
        }
    }

    public void doEmailValidation() {
        getStringsFromUi();
        if (this.mEmail.isEmpty()) {
            this.mEmailVerifyValidation = Validation.BLANK;
            setFieldError(this.mEmailField, R.string.SignupEmailSuggestion);
            RbxAnalytics.fireFormFieldValidation(ctx, "email", "Empty", true);
            return;
        }
        Pattern p = Pattern.compile("[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}");
        Matcher m = p.matcher(this.mEmail);
        boolean matches = m.matches();
        this.mEmailVerifyValidation = matches ? Validation.VALID : Validation.INVALID;
        if (!matches) {
            RbxAnalytics.fireFormFieldValidation(ctx, "email", "EmailInvalid", true);
            setFieldError(this.mEmailField, R.string.EmailInvalid);
        } else {
            this.mEmailVerifyValidation = Validation.VALID;
            setFieldSuccess(this.mEmailField, (String) null);
            RbxAnalytics.fireFormFieldValidation(ctx, "email", true);
        }
    }

    class ValidationAsyncTask extends AsyncTask<Void, Void, Void> {
        ValidationOp mOp;
        String mPasswordLocal;
        String mUsernameLocal;
        String mResponse = null;
        JSONObject mJson = null;

        ValidationAsyncTask(ValidationOp op) {
            this.mUsernameLocal = null;
            this.mPasswordLocal = null;
            this.mOp = op;
            String field = "";
            try {
                field = SessionManager.USERNAME_KEY;
                this.mUsernameLocal = URLEncoder.encode(FragmentSignUp.this.mUsername, "UTF-8");
                try {
                    field = "password";
                    this.mPasswordLocal = URLEncoder.encode(FragmentSignUp.this.mPassword, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    Utils.alertUnexpectedError("Password contains invalid characters");
                    RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, "NotUTF8", true);
                }
            } catch (UnsupportedEncodingException e2) {
                Utils.alertUnexpectedError("Username contains invalid characters.");
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, "NotUTF8", true);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            String field = this.mOp == ValidationOp.USERNAME ? SessionManager.USERNAME_KEY : "password";
            String error = "";
            switch (this.mOp) {
                case USERNAME:
                    if (AndroidAppSettings.EnableXBOXSignupRules()) {
                        this.mResponse = HttpAgent.readUrlToString(NativeSettings.usernameCheckUrlXBOX(this.mUsernameLocal), null, null);
                    } else {
                        this.mResponse = HttpAgent.readUrlToString(NativeSettings.usernameCheckUrl(this.mUsernameLocal), null, null);
                    }
                    break;
                case PASSWORD:
                    if (AndroidAppSettings.EnableXBOXSignupRules()) {
                        this.mResponse = HttpAgent.readUrlToString(NativeSettings.passwordCheckUrlXBOX(this.mUsernameLocal, this.mPasswordLocal), null, null);
                    } else {
                        this.mResponse = HttpAgent.readUrlToString(NativeSettings.passwordCheckUrl(), NativeSettings.passwordCheckUrlArgs(this.mUsernameLocal, this.mPasswordLocal), null);
                    }
                    break;
            }
            if (this.mResponse != null) {
                try {
                    this.mJson = new JSONObject(this.mResponse);
                } catch (JSONException e) {
                    error = "ValidationJSONException";
                }
            } else {
                error = "NoResponse";
            }
            if (!error.isEmpty()) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, error, true);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            super.onPostExecute(result);
            String field = this.mOp == ValidationOp.USERNAME ? SessionManager.USERNAME_KEY : "password";
            String error = "";
            if (FragmentSignUp.this.getActivity() == null) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, "WindowClosed", true);
                return;
            }
            if (this.mResponse == null) {
                if (!Utils.alertIfNetworkNotConnected()) {
                    Utils.sendUnexpectedError("ValidationAsyncTask cannot get response");
                    Utils.alertExclusively(R.string.ConnectionError);
                }
                error = "NoResponse";
            } else if (this.mJson == null) {
                Utils.alertUnexpectedError("ValidationAsyncTask cannot parse JSON #1");
                error = "JSONParseFailure";
            }
            if (!error.isEmpty()) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, error, true);
                return;
            }
            try {
                switch (this.mOp) {
                    case USERNAME:
                        if (AndroidAppSettings.EnableXBOXSignupRules()) {
                            boolean isUsernameValid = this.mJson.optBoolean("IsValid", false);
                            String errorMessage = this.mJson.optString("ErrorMessage", "");
                            if (isUsernameValid) {
                                FragmentSignUp.this.mUsernameValidation = Validation.VALID;
                                FragmentSignUp.this.setFieldSuccess(FragmentSignUp.this.mUsernameField, (String) null);
                            } else {
                                if (!errorMessage.contains("already in use")) {
                                    FragmentSignUp.this.mUsernameField.setTextBoxText("");
                                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameExplicit);
                                } else {
                                    FragmentSignUp.this.new UsernameSuggestionAsyncTask().execute(new Void[0]);
                                }
                                error = "UsernameInvalidWeb";
                            }
                        } else if (this.mJson.getInt(ShareConstants.WEB_DIALOG_PARAM_DATA) == 0) {
                            FragmentSignUp.this.mUsernameValidation = Validation.VALID;
                            FragmentSignUp.this.setFieldSuccess(FragmentSignUp.this.mUsernameField, (String) null);
                        } else {
                            FragmentSignUp.this.new UsernameSuggestionAsyncTask().execute(new Void[0]);
                            error = "UsernameInvalidWeb";
                        }
                        break;
                    case PASSWORD:
                        if (AndroidAppSettings.EnableXBOXSignupRules()) {
                            boolean isPasswordValid = this.mJson.optBoolean("IsValid", false);
                            String errorMessage2 = this.mJson.optString("ErrorMessage", "");
                            if (isPasswordValid) {
                                FragmentSignUp.this.mPasswordValidation = Validation.VALID;
                                FragmentSignUp.this.setFieldSuccess(FragmentSignUp.this.mPasswordField, (String) null);
                            } else {
                                FragmentSignUp.this.mPasswordValidation = Validation.INVALID;
                                FragmentSignUp.this.setFieldError(FragmentSignUp.this.mPasswordField, errorMessage2);
                                error = errorMessage2;
                            }
                        } else if (!this.mJson.getBoolean(GraphResponse.SUCCESS_KEY)) {
                            FragmentSignUp.this.setFieldError(FragmentSignUp.this.mPasswordField, this.mJson.getString("error"));
                            FragmentSignUp.this.mPasswordValidation = Validation.INVALID;
                            error = this.mJson.getString("error");
                        } else {
                            FragmentSignUp.this.setFieldSuccess(FragmentSignUp.this.mPasswordField, (String) null);
                            FragmentSignUp.this.mPasswordValidation = Validation.VALID;
                        }
                        break;
                }
            } catch (JSONException e) {
                Utils.alertUnexpectedError("ValidationAsyncTask cannot parse JSON #2");
                error = "JSONReadFailure";
            }
            if (error.isEmpty()) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, true);
            } else {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, error, true);
            }
        }
    }

    class UsernameSuggestionAsyncTask extends AsyncTask<Void, Void, Void> {
        String mResponse = null;
        String mUsernameLocal;

        UsernameSuggestionAsyncTask() {
            this.mUsernameLocal = null;
            try {
                this.mUsernameLocal = URLEncoder.encode(FragmentSignUp.this.mUsername, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                Utils.alertUnexpectedError("Username contains illegal characters");
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, "usernameSuggest", "NotUTF8", true);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            this.mResponse = HttpAgent.readUrlToString(NativeSettings.recommendUsernameUrl(this.mUsernameLocal), null, null);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            String error;
            super.onPostExecute(result);
            if (FragmentSignUp.this.getActivity() == null) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, SessionManager.USERNAME_KEY, "WindowClosed", true);
                return;
            }
            if (this.mResponse == null) {
                if (!Utils.alertIfNetworkNotConnected()) {
                    Utils.sendUnexpectedError("UsernameSuggestionAsyncTask cannot get response");
                    Utils.alertExclusively(R.string.ConnectionError);
                }
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, SessionManager.USERNAME_KEY, "NoResponseSuggestion", true);
                return;
            }
            if (this.mUsernameLocal.equals(this.mResponse)) {
                FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameExplicit);
                error = "UsernameNotAllowed";
            } else {
                String format = FragmentSignUp.this.getResources().getString(R.string.UsernameTaken);
                Utils.format(format, this.mResponse);
                FragmentSignUp.this.mUsernameField.setTextBoxText(this.mResponse);
                FragmentSignUp.this.setFieldSuccess(FragmentSignUp.this.mUsernameField, R.string.SignupUsernameTakenSuggestion);
                error = SignUpResult.StatusUsernameTaken;
                FragmentSignUp.this.doValidationTask(ValidationOp.USERNAME);
            }
            if (error.isEmpty()) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, SessionManager.USERNAME_KEY, true);
            } else {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, SessionManager.USERNAME_KEY, error, true);
            }
        }
    }

    class SignUpResponseListener implements com.native.client.signup.SignUpAsyncTask.SignUpAsyncTaskListener {
        SignUpResponseListener() {
        }

        @Override // com.native.client.signup.SignUpAsyncTask.SignUpAsyncTaskListener
        public void onSignUpPostExecuteSuccess(SignUpResult result) {
            JSONObject json = null;
            try {
                JSONObject json2 = new JSONObject(result.message);
                json = json2;
            } catch (JSONException e) {
            }
            SessionManager.getInstance().setUsername(FragmentSignUp.this.mUsername);
            SessionManager.getInstance().onLoginAfterApiLogin(json);
            RbxReportingManager.fireSignupSuccess(result.code);
        }

        @Override // com.native.client.signup.SignUpAsyncTask.SignUpAsyncTaskListener
        public void onSignUpPostExecuteFailed(SignUpResult result) {
            if (result == null) {
                Utils.alertUnexpectedError("Oops! Something went wrong.");
                result = new SignUpResult();
                result.reportingAction = RbxReportingManager.ACTION_F_UNKNOWNERROR;
            } else if (result.status.size() == 0 || result.status.get(0) == null) {
                Utils.alertUnexpectedError("Oops! Something went wrong.");
                result.reportingAction = RbxReportingManager.ACTION_F_UNKNOWNERROR;
            } else {
                String status = result.status.get(0);
                if (status.equals(SignUpResult.StatusUsernameTaken)) {
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameTaken);
                    result.reportingAction = RbxReportingManager.ACTION_F_ALREADYTAKEN;
                } else if (status.equals(SignUpResult.StatusUsernameContainsInvalidCharacters)) {
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.InvalidCharactersUsed);
                    result.reportingAction = RbxReportingManager.ACTION_F_INVALIDCHAR;
                } else if (status.equals(SignUpResult.StatusUsernameCannotContainSpaces)) {
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameCannotContainSpaces);
                    result.reportingAction = RbxReportingManager.ACTION_F_CONTAINSSPACE;
                } else if (status.equals(SignUpResult.StatusUsernameInvalid)) {
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameInvalid);
                    result.reportingAction = RbxReportingManager.ACTION_F_INVALIDUSER;
                } else if (status.equals(SignUpResult.StatusBirthdayInvalid)) {
                    FragmentSignUp.this.mBirthdayPicker.setError();
                    result.reportingAction = RbxReportingManager.ACTION_F_INVALIDBIRTHDAY;
                } else if (status.equals(SignUpResult.StatusGenderInvalid)) {
                    FragmentSignUp.this.mGenderPicker.setError();
                    result.reportingAction = RbxReportingManager.ACTION_F_INVALIDGENDER;
                } else if (status.equals(SignUpResult.StatusPasswordInvalid)) {
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mPasswordField, R.string.PasswordRequirements);
                    result.reportingAction = RbxReportingManager.ACTION_F_INVALIDPASS;
                } else if (status.equals(SignUpResult.StatusCaptcha)) {
                    Context context = FragmentSignUp.this.getActivity();
                    if (context != null) {
                        Intent intent = new Intent(context, (Class<?>) ReCaptchaActivity.class);
                        intent.putExtra(ReCaptchaActivity.USERNAME, FragmentSignUp.this.mUsername);
                        intent.putExtra(ReCaptchaActivity.ACTION, 2);
                        FragmentSignUp.this.startActivityForResult(intent, ReCaptchaActivity.ACTIVITY_REQUEST_CODE);
                    }
                    result.reportingAction = RbxReportingManager.ACTION_F_ACCOUNTCREATEFLOOD;
                } else if (status.equals(SignUpResult.StatusJsonError)) {
                    Utils.alertUnexpectedError("Bad response from server.");
                    result.reportingAction = RbxReportingManager.ACTION_F_JSONPARSE;
                } else if (status.equals(SignUpResult.StatusServerError)) {
                    Utils.alertUnexpectedError("Server error.");
                    result.reportingAction = RbxReportingManager.ACTION_F_ACCOUNTCREATEFLOOD;
                } else {
                    Utils.alertUnexpectedError("There was an error.");
                }
            }
            fireSignupFailure(result);
            FragmentSignUp.this.unlockFields();
        }

        protected void fireSignupFailure(SignUpResult result) {
            Log.e(com.native.client.signup.SignUpAsyncTask.TAG, "FSU.fireSignupFailure()");
            Log.e(com.native.client.signup.SignUpAsyncTask.TAG, "     status:" + result.status);
            Log.e(com.native.client.signup.SignUpAsyncTask.TAG, "     action:" + result.reportingAction);
            Log.e(com.native.client.signup.SignUpAsyncTask.TAG, "     url:" + result.url);
            Log.e(com.native.client.signup.SignUpAsyncTask.TAG, "     code:" + result.code);
            Log.e(com.native.client.signup.SignUpAsyncTask.TAG, "     message:" + result.message);
            RbxReportingManager.fireSignupFailure(result.reportingAction, result.code, result.url, result.message, FragmentSignUp.this.mUsername, System.currentTimeMillis() - FragmentSignUp.this.taskStartTime);
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 989 && resultCode == -1) {
            onSignUpClicked(false);
        }
    }

    class SignUpAsyncTask extends AsyncTask<Void, Void, Void> {
        boolean mCancel;
        int mDayLocal;
        String mEmailLocal;
        int mGenderLocal;
        int mMonthLocal;
        String mPasswordLocal;
        String mStatus;
        String mUsernameLocal;
        int mYearLocal;
        long startTime;
        String mResponse = null;
        JSONObject mJson = null;

        SignUpAsyncTask() {
            this.mUsernameLocal = null;
            this.mPasswordLocal = null;
            this.mGenderLocal = 0;
            this.mYearLocal = 2000;
            this.mMonthLocal = 0;
            this.mDayLocal = 1;
            this.mEmailLocal = null;
            this.mCancel = false;
            this.startTime = 0L;
            this.startTime = System.currentTimeMillis();
            this.mUsernameLocal = null;
            this.mPasswordLocal = null;
            this.mGenderLocal = FragmentSignUp.this.mGender;
            this.mYearLocal = FragmentSignUp.this.mYear;
            this.mMonthLocal = FragmentSignUp.this.mMonth;
            this.mDayLocal = FragmentSignUp.this.mDay;
            this.mEmailLocal = FragmentSignUp.this.mEmail;
            if (this.mYearLocal % 4 == 0 && this.mMonthLocal == 1 && this.mDayLocal == 29) {
                this.mDayLocal = 28;
            }
            String field = "";
            try {
                this.mUsernameLocal = URLEncoder.encode(FragmentSignUp.this.mUsername, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                Utils.alertUnexpectedError("Username contains invalid characters.");
                this.mCancel = true;
                field = SessionManager.USERNAME_KEY;
            }
            try {
                this.mPasswordLocal = URLEncoder.encode(FragmentSignUp.this.mPassword, "UTF-8");
            } catch (UnsupportedEncodingException e2) {
                Utils.alertUnexpectedError("Password contains invalid characters.");
                field = "password";
                this.mCancel = true;
            }
            if (!field.isEmpty()) {
                RbxAnalytics.fireFormFieldValidation(FragmentSignUp.ctx, field, "NotUTF8", true);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            if (this.mCancel) {
                return null;
            }
            String gender = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
            if (this.mGenderLocal == 1) {
                gender = "Male";
            } else if (this.mGenderLocal == 2) {
                gender = "Female";
            }
            int month = this.mMonthLocal + 1;
            String dateOfBirth = Utils.format("%d/%d/%d", Integer.valueOf(month), Integer.valueOf(this.mDayLocal), Integer.valueOf(this.mYearLocal));
            HttpAgent.HttpHeader[] headerList = new HttpAgent.HttpHeader[1];
            try {
                String s = NativeSettings.isTestSite() ? FragmentSignUp.this.s6 + FragmentSignUp.this.s7 + FragmentSignUp.this.s8 + FragmentSignUp.this.s9 + FragmentSignUp.this.s10 + this.mUsernameLocal : FragmentSignUp.this.s1 + FragmentSignUp.this.s2 + FragmentSignUp.this.s3 + FragmentSignUp.this.s4 + FragmentSignUp.this.s5 + this.mUsernameLocal;
                String h = FragmentSignUp.this.computeHash(s);
                HttpAgent.HttpHeader header = new HttpAgent.HttpHeader();
                header.header = "X-RBXUSER-TOKEN";
                header.value = h;
                headerList[0] = header;
            } catch (Exception e) {
            }
            this.mResponse = HttpAgent.readUrlToString(NativeSettings.signUpUrl(), NativeSettings.signUpUrlArgs(this.mUsernameLocal, this.mPasswordLocal, gender, dateOfBirth, this.mEmailLocal), headerList);
            if (this.mResponse != null) {
                try {
                    this.mJson = new JSONObject(this.mResponse);
                    this.mStatus = this.mJson.getString("Status");
                } catch (JSONException e2) {
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_JSONPARSE, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            super.onPostExecute(result);
            if (FragmentSignUp.this.getActivity() == null) {
                RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_TASKRUNNING, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                return;
            }
            if (this.mResponse == null) {
                if (!Utils.alertIfNetworkNotConnected()) {
                    Utils.sendUnexpectedError("SignUpAsyncTask cannot get response");
                    Utils.alertExclusively(R.string.ConnectionError);
                    FragmentSignUp.this.unlockFields();
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_NORESPONSE, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                    return;
                }
                return;
            }
            boolean errorAlreadyReported = false;
            if (this.mJson == null || this.mStatus == null) {
                Utils.alertUnexpectedError("Unable to contact server. Please check your internet connection!");
            } else {
                if (this.mStatus.equals(SignUpResult.StatusOK)) {
                    RbxReportingManager.fireSignupSuccess(0);
                    SessionManager.getInstance().doLoginFromStart(FragmentSignUp.this.mUsername, FragmentSignUp.this.mPassword, (NativeActivity) FragmentSignUp.this.getActivity());
                    return;
                }
                if (this.mStatus.equals("Already Taken")) {
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_ALREADYTAKEN, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameTaken);
                    errorAlreadyReported = true;
                } else if (this.mStatus.equals("Invalid Characters Used")) {
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_INVALIDCHAR, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.InvalidCharactersUsed);
                    errorAlreadyReported = true;
                } else if (this.mStatus.equals("Username Cannot Contain Spaces")) {
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_CONTAINSSPACE, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameCannotContainSpaces);
                    errorAlreadyReported = true;
                } else if (this.mStatus.equals("AccountCreationFloodcheck")) {
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_ACCOUNTCREATEFLOOD, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                    Utils.alertExclusively(R.string.AccountCreationFloodcheck);
                    errorAlreadyReported = true;
                } else if (this.mStatus.equals("Invalid username")) {
                    RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_INVALIDUSER, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
                    FragmentSignUp.this.setFieldError(FragmentSignUp.this.mUsernameField, R.string.UsernameInvalid);
                    errorAlreadyReported = true;
                }
            }
            FragmentSignUp.this.unlockFields();
            if (!errorAlreadyReported) {
                RbxReportingManager.fireSignupFailure(RbxReportingManager.ACTION_F_UNKNOWNERROR, 0, NativeSettings.signUpUrl(), this.mResponse, this.mUsernameLocal, System.currentTimeMillis() - this.startTime);
            }
        }
    }

    void closeDialog() {
        Utils.hideKeyboard(this.mViewRef);
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        ft.remove(this);
        ft.commit();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (!SessionManager.getInstance().getIsLoggedIn()) {
            RbxAnalytics.fireButtonClick(ctx, "close");
        }
    }

    public void showLoginActivity() {
        this.mSignUpButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.LoggingIn);
    }

    public void stopLoginActivity() {
        unlockFields();
        this.mSignUpButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
    }

    @Override // com.native.client.managers.NotificationManager.Observer
    public void handleNotification(int notificationId, Bundle userParams) {
        switch (notificationId) {
            case 1:
                if (SessionManager.getInstance().getIsLoggedIn()) {
                    closeDialog();
                }
                break;
        }
    }

    private void lockFields() {
        this.mPasswordField.lock();
        this.mUsernameField.lock();
        this.mPasswordVerifyField.lock();
        this.mEmailField.lock();
        this.mGenderPicker.lock();
        this.mBirthdayPicker.lock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockFields() {
        this.mSignUpButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
        this.mUsernameField.unlock();
        this.mPasswordField.unlock();
        this.mPasswordVerifyField.unlock();
        this.mEmailField.unlock();
        this.mGenderPicker.unlock();
        this.mBirthdayPicker.unlock();
    }
}
