package com.native.client;

import android.app.DialogFragment;
import android.app.FragmentTransaction;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.native.client.components.OnRbxClicked;
import com.native.client.components.OnRbxFocusChanged;
import com.native.client.components.RbxButton;
import com.native.client.components.RbxEditText;
import com.native.client.components.RbxProgressButton;
import com.native.client.components.RbxTextView;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpPostRequest;
import com.native.client.managers.RbxReportingManager;
import com.native.client.managers.SessionManager;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FragmentChangePassword extends DialogFragment {
    public static final String FRAGMENT_TAG = "change_password_window";
    protected static final String PASSWORD_KEY = "password";
    private RbxEditText mNewPasswordField;
    private RbxEditText mOldPasswordField;
    private String TAG = "FragmentChangePassword";
    private Bundle mArgs = null;
    private RbxButton mCancelBtn = null;
    private RbxProgressButton mSaveBtn = null;
    private RbxEditText mConfirmPasswordField = null;
    private RbxTextView mTitleText = null;
    private View mViewRef = null;
    private String ctx = "changePassword";
    private boolean leavingOldPasswordField = false;

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RbxAnalytics.fireScreenLoaded(this.ctx);
        if (!NativeSettings.isPhone()) {
            setStyle(1, getTheme());
        } else {
            setStyle(0, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int containerId = NativeSettings.isPhone() ? R.layout.fragment_change_password_card_phone : R.layout.fragment_change_password_card_tablet;
        View view = inflater.inflate(R.layout.fragment_change_password_new, container, false);
        LinearLayout swapContainer = (LinearLayout) view.findViewById(R.id.fragment_change_password_swap_container);
        View cardContainer = inflater.inflate(containerId, swapContainer);
        LinearLayout innerContainer = (LinearLayout) cardContainer.findViewById(R.id.fragment_change_password_card_inner_container);
        inflater.inflate(R.layout.fragment_change_password_card_common, innerContainer);
        this.mViewRef = view;
        this.mCancelBtn = (RbxButton) view.findViewById(R.id.fragment_change_password_cancel_btn);
        this.mSaveBtn = (RbxProgressButton) view.findViewById(R.id.fragment_change_password_save_btn);
        this.mOldPasswordField = (RbxEditText) view.findViewById(R.id.fragment_change_password_old_password);
        this.mNewPasswordField = (RbxEditText) view.findViewById(R.id.fragment_change_password_new_password);
        this.mConfirmPasswordField = (RbxEditText) view.findViewById(R.id.fragment_change_password_confirm_password);
        this.mTitleText = (RbxTextView) view.findViewById(R.id.fragment_change_password_header);
        this.mCancelBtn.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentChangePassword.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FragmentChangePassword.this.closeDialog();
            }
        });
        this.mSaveBtn.setOnRbxClickedListener(new OnRbxClicked() { // from class: com.native.client.FragmentChangePassword.2
            @Override // com.native.client.components.OnRbxClicked
            public void onClick(View v) {
                FragmentChangePassword.this.onButtonClicked();
            }
        });
        view.findViewById(R.id.fragment_change_password_background).setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentChangePassword.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.mOldPasswordField.getTextBox().setImeOptions(5);
        this.mOldPasswordField.getTextBox().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentChangePassword.4
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 5) {
                    return false;
                }
                FragmentChangePassword.this.onOldPasswordNext(true);
                return true;
            }
        });
        this.mOldPasswordField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentChangePassword.5
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!hasFocus) {
                    FragmentChangePassword.this.onOldPasswordNext(false);
                }
            }
        });
        this.mNewPasswordField.getTextBox().setImeOptions(5);
        this.mNewPasswordField.getTextBox().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentChangePassword.6
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 5) {
                    return false;
                }
                FragmentChangePassword.this.onNewPasswordNext(true);
                return true;
            }
        });
        this.mNewPasswordField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentChangePassword.7
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!hasFocus) {
                    if (!FragmentChangePassword.this.leavingOldPasswordField) {
                        FragmentChangePassword.this.onNewPasswordNext(false);
                        return;
                    }
                    return;
                }
                FragmentChangePassword.this.leavingOldPasswordField = false;
            }
        });
        this.mConfirmPasswordField.getTextBox().setImeOptions(6);
        this.mConfirmPasswordField.getTextBox().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentChangePassword.8
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == 6) {
                    if (FragmentChangePassword.this.mConfirmPasswordField.getText().isEmpty()) {
                        FragmentChangePassword.this.mConfirmPasswordField.showErrorText(R.string.ChangePasswordNoNewPassword);
                    } else {
                        Utils.hideKeyboard(FragmentChangePassword.this.mViewRef, FragmentChangePassword.this.mConfirmPasswordField.getTextBox());
                        FragmentChangePassword.this.mConfirmPasswordField.getTextBox().clearFocus();
                        FragmentChangePassword.this.mNewPasswordField.showSuccessText((String) null);
                        FragmentChangePassword.this.mConfirmPasswordField.showSuccessText((String) null);
                        FragmentChangePassword.this.onButtonClicked();
                    }
                    return true;
                }
                return false;
            }
        });
        if (!NativeSettings.userHasPassword) {
            this.mTitleText.setText(R.string.ChangePasswordAddTitle);
            view.findViewById(R.id.fragment_change_password_value).setVisibility(0);
            this.mOldPasswordField.setVisibility(8);
            view.findViewById(R.id.fragment_change_password_value_icon).setVisibility(0);
            ((RbxTextView) view.findViewById(R.id.fragment_change_password_value_text)).setTextColor(getResources().getColor(R.color.RbxRed1));
            this.mNewPasswordField.getTextBox().requestFocus();
            Utils.showKeyboard(this.mViewRef, this.mNewPasswordField.getTextBox());
        } else {
            this.mOldPasswordField.getTextBox().requestFocus();
            Utils.showKeyboard(this.mViewRef, this.mOldPasswordField.getTextBox());
        }
        return view;
    }

    public void closeDialog() {
        RbxAnalytics.fireButtonClick(this.ctx, "close");
        Utils.hideKeyboard(this.mViewRef);
        FragmentTransaction ft = getActivity().getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_left, R.animator.slide_out_to_right);
        FragmentSettings frag = new FragmentSettings();
        ft.replace(Utils.getCurrentActivityId(getActivity()), frag, FragmentSettings.FRAGMENT_TAG);
        ft.commit();
    }

    public void onButtonClicked() {
        RbxAnalytics.fireButtonClick(this.ctx, "submit");
        lockFields();
        Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
        mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentChangePassword.9
            @Override // java.lang.Runnable
            public void run() {
                String userOldPassword = FragmentChangePassword.this.mOldPasswordField.getText();
                final String userNewPassword = FragmentChangePassword.this.mNewPasswordField.getText();
                String userConfirmPassword = FragmentChangePassword.this.mConfirmPasswordField.getText();
                if (userOldPassword == null || userOldPassword.equals("")) {
                    FragmentChangePassword.this.mOldPasswordField.showErrorText(R.string.ChangePasswordNoOldPassword);
                }
                if (userNewPassword == null || userNewPassword.equals("")) {
                    FragmentChangePassword.this.mNewPasswordField.showErrorText(R.string.ChangePasswordNoNewPassword);
                }
                if (userConfirmPassword == null || userConfirmPassword.equals("")) {
                    FragmentChangePassword.this.mConfirmPasswordField.showErrorText(R.string.ChangePasswordNoConfirmPassword);
                }
                if (0 != 0) {
                    FragmentChangePassword.this.unlockFields();
                    return;
                }
                SharedPreferences keyValues = NativeSettings.getKeyValues();
                final String savedUsername = keyValues.getString(SessionManager.USERNAME_KEY, "");
                if (!userNewPassword.equals(userConfirmPassword)) {
                    FragmentChangePassword.this.mNewPasswordField.showErrorText(R.string.ChangePasswordNoMatch);
                    FragmentChangePassword.this.mOldPasswordField.clearFocus();
                    FragmentChangePassword.this.mNewPasswordField.requestFocus();
                    FragmentChangePassword.this.mConfirmPasswordField.clearFocus();
                    FragmentChangePassword.this.mConfirmPasswordField.showErrorText((String) null);
                    FragmentChangePassword.this.unlockFields();
                    return;
                }
                if (FragmentChangePassword.this.validatePassword(userNewPassword, true, true)) {
                    String params = NativeSettings.changePasswordParams(userOldPassword, userNewPassword, userConfirmPassword);
                    RbxHttpPostRequest changePasswordRequest = new RbxHttpPostRequest(NativeSettings.changePasswordUrl(), params, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.FragmentChangePassword.9.1
                        @Override // com.native.client.http.OnRbxHttpRequestFinished
                        public void onFinished(HttpResponse response) {
                            FragmentChangePassword.this.onPasswordChangeFinished(response.responseBodyAsString(), savedUsername, userNewPassword);
                        }
                    });
                    changePasswordRequest.execute();
                }
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validatePassword(String userNewPassword, boolean showErrorNewPass, boolean showErrorConfirmPass) {
        if (AndroidAppSettings.EnableXBOXSignupRules()) {
            if (userNewPassword.length() >= 8) {
                return true;
            }
            if (showErrorNewPass) {
                this.mNewPasswordField.showErrorText(R.string.SignupXBOXPasswordTooShort);
            }
            if (!showErrorConfirmPass) {
                return true;
            }
            this.mConfirmPasswordField.showErrorText((String) null);
            return true;
        }
        Pattern p = Pattern.compile(".*[0-9].*[0-9].*");
        Matcher m = p.matcher(userNewPassword);
        boolean matches = m.matches();
        if (userNewPassword.length() < 4) {
            if (showErrorNewPass) {
                this.mNewPasswordField.showErrorText(R.string.SignupPasswordTooShort);
            }
            if (showErrorConfirmPass) {
                this.mConfirmPasswordField.showErrorText((String) null);
            }
        } else if (userNewPassword.length() > 20) {
            if (showErrorNewPass) {
                this.mNewPasswordField.showErrorText(R.string.SignupPasswordTooLong);
            }
            if (showErrorConfirmPass) {
                this.mConfirmPasswordField.showErrorText((String) null);
            }
        } else {
            if (matches) {
                return true;
            }
            if (showErrorNewPass) {
                this.mNewPasswordField.showErrorText(R.string.SignupPasswordNoNumbers);
            }
            if (showErrorConfirmPass) {
                this.mConfirmPasswordField.showErrorText((String) null);
            }
        }
        return false;
    }

    private void lockFields() {
        this.mSaveBtn.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.Working);
        this.mOldPasswordField.lock();
        this.mNewPasswordField.lock();
        this.mConfirmPasswordField.lock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockFields() {
        this.mSaveBtn.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
        this.mOldPasswordField.unlock();
        this.mNewPasswordField.unlock();
        this.mConfirmPasswordField.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPasswordChangeFinished(String response, String savedUsername, String userNewPassword) {
        Log.i(this.TAG, "Change password response: " + response);
        boolean success = false;
        String message = "Request failed. Your password was not changed.";
        try {
            JSONObject mJson = new JSONObject(response);
            if (mJson != null) {
                try {
                    success = mJson.getBoolean(RbxReportingManager.ACTION_SUCCESS);
                    message = mJson.getString("Message");
                } catch (JSONException e) {
                    e = e;
                    e.printStackTrace();
                    unlockFields();
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        if (success) {
            if (!NativeSettings.userHasPassword && NativeSettings.isPasswordNotificationEnabled()) {
                NativeSettings.userHasPassword = true;
                NativeSettings.disablePasswordNotification();
                ((ActivityNativeMain) getActivity()).clearSettingsNotification();
            }
            Utils.alert("You have successfully changed your password.");
            SessionManager sm = SessionManager.getInstance();
            sm.doLoginFromStart(savedUsername, userNewPassword, (NativeActivity) getActivity());
            closeDialog();
            return;
        }
        processErrorResponse(message);
        unlockFields();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        RbxAnalytics.fireButtonClick(this.ctx, "close");
    }

    private void processErrorResponse(String msg) {
        if (msg.contains("Password must contain at least 2")) {
            this.mNewPasswordField.showErrorText("Invalid password!");
            this.mConfirmPasswordField.showErrorText((String) null);
            this.mOldPasswordField.showSuccessText((String) null);
        } else if (msg.contains("Your password could not be changed")) {
            this.mOldPasswordField.showErrorText("Incorrect password!");
            this.mNewPasswordField.showSuccessText((String) null);
            this.mConfirmPasswordField.showSuccessText((String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onOldPasswordNext(boolean forceFocus) {
        if (this.mOldPasswordField.getText().isEmpty()) {
            this.mOldPasswordField.showErrorText(R.string.ChangePasswordNoOldPassword);
            if (forceFocus) {
                this.mOldPasswordField.requestFocus();
                this.mNewPasswordField.clearFocus();
                this.mConfirmPasswordField.clearFocus();
                return;
            }
            return;
        }
        this.leavingOldPasswordField = true;
        this.mOldPasswordField.showSuccessText((String) null);
        this.mNewPasswordField.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNewPasswordNext(boolean forceFocus) {
        if (this.mNewPasswordField.getText().isEmpty()) {
            this.mNewPasswordField.showErrorText(R.string.ChangePasswordNoNewPassword);
            if (forceFocus) {
                this.mOldPasswordField.clearFocus();
                this.mNewPasswordField.requestFocus();
                this.mConfirmPasswordField.clearFocus();
                return;
            }
            return;
        }
        if (validatePassword(this.mNewPasswordField.getText(), true, false)) {
            this.mNewPasswordField.showSuccessText((String) null);
            this.mConfirmPasswordField.getTextBox().requestFocus();
        }
    }
}
