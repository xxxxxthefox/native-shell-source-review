package com.native.client;

import android.app.DialogFragment;
import android.app.FragmentTransaction;
import android.content.DialogInterface;
import android.os.Bundle;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FragmentChangeEmail extends DialogFragment {
    public static final String FRAGMENT_TAG = "change_email_window";
    private RbxEditText mNewEmailField;
    private String TAG = "FragmentChangeEmail";
    private Bundle mArgs = null;
    private RbxTextView mTitleText = null;
    private RbxEditText mCurrentPasswordField = null;
    private RbxButton mCancelBtn = null;
    private RbxProgressButton mSaveBtn = null;
    private View mViewRef = null;
    private boolean leavingNewEmailField = false;
    private String ctx = "changeEmail";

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
        int containerId = NativeSettings.isPhone() ? R.layout.fragment_change_email_card_phone : R.layout.fragment_change_email_card_tablet;
        View view = inflater.inflate(R.layout.fragment_change_email_new, container, false);
        LinearLayout swapContainer = (LinearLayout) view.findViewById(R.id.fragment_change_email_swap_container);
        View cardContainer = inflater.inflate(containerId, swapContainer);
        LinearLayout innerContainer = (LinearLayout) cardContainer.findViewById(R.id.fragment_change_email_card_inner_container);
        inflater.inflate(R.layout.fragment_change_email_card_common, innerContainer);
        this.mViewRef = view;
        this.mTitleText = (RbxTextView) view.findViewById(R.id.fragment_change_email_header);
        this.mNewEmailField = (RbxEditText) view.findViewById(R.id.fragment_change_email_new_email);
        this.mCurrentPasswordField = (RbxEditText) view.findViewById(R.id.fragment_change_email_current_password);
        this.mCancelBtn = (RbxButton) view.findViewById(R.id.fragment_change_email_cancel_btn);
        this.mSaveBtn = (RbxProgressButton) view.findViewById(R.id.fragment_change_email_save_btn);
        if (!NativeSettings.getUserEmail().isEmpty()) {
            this.mNewEmailField.setTextBoxText(NativeSettings.getSanitizedUserEmail());
            if (NativeSettings.isUserUnder13) {
                this.mTitleText.setText(R.string.ChangeEmailTitleUnder13);
                this.mNewEmailField.setHintText(R.string.ChangeEmailNewEmailUnder13);
            } else {
                this.mTitleText.setText(R.string.ChangeEmailTitle);
                this.mNewEmailField.setHintText(R.string.ChangeEmailNewEmail);
            }
        } else if (NativeSettings.isUserUnder13) {
            this.mTitleText.setText(R.string.ChangeEmailAddTitleUnder13);
            this.mNewEmailField.setHintText(R.string.ChangeEmailNewEmailUnder13);
        } else {
            this.mTitleText.setText(R.string.ChangeEmailAddTitle);
            this.mNewEmailField.setHintText(R.string.ChangeEmailNewEmail);
        }
        if (NativeSettings.isEmailNotificationEnabled() && NativeSettings.getUserEmail().isEmpty()) {
            view.findViewById(R.id.fragment_change_email_value).setVisibility(0);
            view.findViewById(R.id.fragment_change_email_spacer).setVisibility(8);
            if (NativeSettings.isUserUnder13) {
                this.mNewEmailField.showErrorText(R.string.ChangeEmailNewEmailUnder13);
            } else {
                this.mNewEmailField.showErrorText(R.string.ChangeEmailNewEmail);
            }
        } else {
            ((RbxTextView) view.findViewById(R.id.fragment_change_email_value_text)).setHeight((int) Utils.pixelToDp(20));
            view.findViewById(R.id.fragment_change_email_value_icon).setVisibility(8);
            view.findViewById(R.id.fragment_change_email_spacer).setVisibility(4);
        }
        this.mNewEmailField.requestFocus();
        Utils.showKeyboard(this.mViewRef, this.mNewEmailField.getTextBox());
        view.findViewById(R.id.fragment_change_email_background).setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentChangeEmail.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.mCancelBtn.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentChangeEmail.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FragmentChangeEmail.this.closeDialog();
            }
        });
        this.mSaveBtn.setOnRbxClickedListener(new OnRbxClicked() { // from class: com.native.client.FragmentChangeEmail.3
            @Override // com.native.client.components.OnRbxClicked
            public void onClick(View v) {
                FragmentChangeEmail.this.onButtonClicked();
            }
        });
        this.mNewEmailField.getTextBox().setImeOptions(5);
        this.mNewEmailField.getTextBox().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentChangeEmail.4
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 5) {
                    return false;
                }
                FragmentChangeEmail.this.onNewEmailNext(true);
                return true;
            }
        });
        this.mNewEmailField.setRbxFocusChangedListener(new OnRbxFocusChanged() { // from class: com.native.client.FragmentChangeEmail.5
            @Override // com.native.client.components.OnRbxFocusChanged
            public void focusChanged(View v, boolean hasFocus) {
                if (!hasFocus) {
                    FragmentChangeEmail.this.onNewEmailNext(false);
                }
            }
        });
        this.mCurrentPasswordField.getTextBox().setImeOptions(6);
        this.mCurrentPasswordField.getTextBox().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentChangeEmail.6
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == 6) {
                    if (FragmentChangeEmail.this.mCurrentPasswordField.getText().isEmpty()) {
                        FragmentChangeEmail.this.mCurrentPasswordField.showErrorText(R.string.ChangeEmailNoPassword);
                        FragmentChangeEmail.this.mCurrentPasswordField.requestFocus();
                    } else {
                        Utils.hideKeyboard(FragmentChangeEmail.this.mViewRef, FragmentChangeEmail.this.mCurrentPasswordField.getTextBox());
                        FragmentChangeEmail.this.mCurrentPasswordField.getTextBox().clearFocus();
                        FragmentChangeEmail.this.mNewEmailField.showSuccessText((String) null);
                        FragmentChangeEmail.this.mCurrentPasswordField.showSuccessText((String) null);
                        FragmentChangeEmail.this.onButtonClicked();
                    }
                    return true;
                }
                return false;
            }
        });
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNewEmailNext(boolean forceFocus) {
        if (this.mNewEmailField.getText().isEmpty()) {
            this.mNewEmailField.showErrorText(R.string.ChangeEmailNoNewEmail);
            if (forceFocus) {
                this.mNewEmailField.requestFocus();
                this.mCurrentPasswordField.clearFocus();
                return;
            }
            return;
        }
        if (this.mNewEmailField.getText().equals(NativeSettings.getSanitizedUserEmail())) {
            this.mNewEmailField.showErrorText(R.string.ChangeEmailSameAsCurrent);
            if (forceFocus) {
                this.mNewEmailField.requestFocus();
                this.mCurrentPasswordField.clearFocus();
                return;
            }
            return;
        }
        this.leavingNewEmailField = true;
        this.mNewEmailField.showSuccessText((String) null);
        this.mCurrentPasswordField.requestFocus();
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
        String userNewEmail = this.mNewEmailField.getText();
        String userCurrPassword = this.mCurrentPasswordField.getText();
        boolean wasError = false;
        if (userNewEmail == null || userNewEmail.equals("")) {
            this.mNewEmailField.showErrorText(R.string.ChangeEmailNoNewEmail);
            this.mNewEmailField.requestFocus();
            Utils.showKeyboard(this.mViewRef, this.mNewEmailField.getTextBox());
            wasError = true;
        } else if (NativeSettings.getUserEmail().equals(userNewEmail) || userNewEmail.equals(NativeSettings.getSanitizedUserEmail())) {
            this.mNewEmailField.showErrorText(R.string.ChangeEmailSameAsCurrent);
            this.mNewEmailField.requestFocus();
            Utils.showKeyboard(this.mViewRef, this.mNewEmailField.getTextBox());
            wasError = true;
        }
        if (userCurrPassword == null || userCurrPassword.equals("")) {
            this.mCurrentPasswordField.showErrorText(R.string.ChangeEmailNoPassword);
            this.mCurrentPasswordField.requestFocus();
            Utils.showKeyboard(this.mViewRef, this.mCurrentPasswordField.getTextBox());
            wasError = true;
        }
        if (wasError) {
            unlockFields();
            return;
        }
        this.mCurrentPasswordField.showSuccessText((String) null);
        this.mCurrentPasswordField.clearFocus();
        Utils.hideKeyboard(this.mViewRef);
        String params = NativeSettings.changeEmailParams(userNewEmail, userCurrPassword);
        RbxHttpPostRequest changeEmailRequest = new RbxHttpPostRequest(NativeSettings.changeEmailUrl(), params, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.FragmentChangeEmail.7
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                FragmentChangeEmail.this.onEmailChangeFinished(response.responseBodyAsString());
            }
        });
        changeEmailRequest.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEmailChangeFinished(String response) {
        Log.i(this.TAG, "Change email response: " + response);
        boolean success = false;
        String message = "Request failed. Your email was not changed.";
        try {
            JSONObject mJson = new JSONObject(response);
            if (mJson != null) {
                try {
                    success = mJson.getBoolean(RbxReportingManager.ACTION_SUCCESS);
                    message = mJson.getString("Message");
                } catch (JSONException e) {
                    e = e;
                    e.printStackTrace();
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        if (success) {
            onSuccess();
        } else {
            Utils.alert(message);
            unlockFields();
        }
    }

    private void onSuccess() {
        NativeSettings.setUserEmail(this.mNewEmailField.getText());
        if (NativeSettings.isEmailNotificationEnabled() && NativeSettings.getUserEmail().isEmpty()) {
            NativeSettings.disableEmailNotification();
            ((ActivityNativeMain) getActivity()).clearSettingsNotification();
        }
        Utils.alert("You have successfully changed your email address.");
        closeDialog();
    }

    private void lockFields() {
        this.mSaveBtn.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, R.string.Working);
        this.mNewEmailField.lock();
        this.mCurrentPasswordField.lock();
    }

    private void unlockFields() {
        this.mSaveBtn.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
        this.mNewEmailField.unlock();
        this.mCurrentPasswordField.unlock();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        RbxAnalytics.fireButtonClick(this.ctx, "close");
    }
}
