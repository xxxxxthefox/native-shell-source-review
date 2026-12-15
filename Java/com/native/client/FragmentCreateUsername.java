package com.native.client;

import android.app.DialogFragment;
import android.app.FragmentTransaction;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.share.internal.ShareConstants;
import com.native.client.components.OnRbxClicked;
import com.native.client.components.RbxButton;
import com.native.client.components.RbxEditText;
import com.native.client.components.RbxLinearLayout;
import com.native.client.components.RbxProgressButton;
import com.native.client.components.RbxRipple;
import com.native.client.components.RbxTextView;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpBitmapRequestFinished;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetImageRequest;
import com.native.client.http.RbxHttpGetRequest;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.SessionManager;
import com.native.client.signup.SignUpResult;
import com.native.models.FacebookSignupData;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCreateUsername extends DialogFragment {
    public static final String FRAGMENT_TAG = "create_username_window";
    private String mUsername;
    private RbxProgressButton mCreateUsernameButton = null;
    private RbxEditText mUsernameField = null;
    private EditText mUsernameEditText = null;
    private ValidationState mValidationState = ValidationState.NONE;
    private final String ctx = "socialSignUp";
    private RbxLinearLayout mViewRoot = null;
    private RbxRipple mRipple = null;
    private View mViewRef = null;
    FacebookSignupData fbd = null;

    private enum ValidationState {
        NONE,
        VALID,
        INVALID
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, getTheme());
    }

    @Override // android.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int containerId = NativeSettings.isPhone() ? R.layout.fragment_create_username_card_phone : R.layout.fragment_create_username_card_tablet;
        final View view = inflater.inflate(R.layout.fragment_create_username, container, false);
        LinearLayout swapContainer = (LinearLayout) view.findViewById(R.id.fragment_create_username_swap_container);
        View cardContainer = inflater.inflate(containerId, swapContainer);
        LinearLayout innerContainer = (LinearLayout) cardContainer.findViewById(R.id.fragment_create_username_card_inner_container);
        inflater.inflate(R.layout.fragment_create_username_card_common, innerContainer);
        this.mCreateUsernameButton = (RbxProgressButton) view.findViewById(R.id.fragment_create_username_create_button);
        RbxButton cancelButton = (RbxButton) view.findViewById(R.id.fragment_create_username_cancel_btn);
        this.mUsernameField = (RbxEditText) view.findViewById(R.id.fragment_create_username_username);
        this.mViewRoot = (RbxLinearLayout) view.findViewById(R.id.fragment_create_username_overlay);
        this.mUsernameEditText = this.mUsernameField.getTextBox();
        view.findViewById(R.id.fragment_create_username_background).setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentCreateUsername.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.mCreateUsernameButton.setOnRbxClickedListener(new OnRbxClicked() { // from class: com.native.client.FragmentCreateUsername.2
            @Override // com.native.client.components.OnRbxClicked
            public void onClick(View v) {
                FragmentCreateUsername.this.onCreateUsernameButtonClicked();
            }
        });
        this.mUsernameEditText.setImeOptions(6);
        this.mUsernameEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.FragmentCreateUsername.3
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 6) {
                    return false;
                }
                FragmentCreateUsername.this.mUsernameEditText.clearFocus();
                FragmentCreateUsername.this.onCreateUsernameButtonClicked();
                View focusView = FragmentCreateUsername.this.getActivity().getCurrentFocus();
                if (focusView != null) {
                    InputMethodManager inputManager = (InputMethodManager) FragmentCreateUsername.this.getActivity().getSystemService("input_method");
                    inputManager.hideSoftInputFromWindow(focusView.getWindowToken(), 2);
                }
                return true;
            }
        });
        cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.FragmentCreateUsername.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FragmentCreateUsername.this.closeDialog();
            }
        });
        Bundle argsForSignup = getArguments();
        if (argsForSignup != null) {
            this.fbd = (FacebookSignupData) argsForSignup.getParcelable(SocialManager.FACEBOOK_DATA_KEY);
            if (!this.fbd.realName.isEmpty()) {
                this.mUsername = this.fbd.realName;
                launchUsernameSuggestion(true);
                ((RbxTextView) view.findViewById(R.id.fragment_create_username_header)).setText(this.fbd.realName + ", you're almost done!");
            } else {
                ((RbxTextView) view.findViewById(R.id.fragment_create_username_header)).setText("You're almost done!");
            }
            if (!this.fbd.profileUrl.isEmpty()) {
                RbxHttpGetImageRequest test = new RbxHttpGetImageRequest(this.fbd.profileUrl, new OnRbxHttpBitmapRequestFinished() { // from class: com.native.client.FragmentCreateUsername.5
                    @Override // com.native.client.http.OnRbxHttpBitmapRequestFinished
                    public void onFinished(Bitmap b) {
                        ((ImageView) view.findViewById(R.id.fragment_create_username_profile_image)).setImageBitmap(b);
                    }
                });
                test.execute(new Void[0]);
            }
        } else {
            ((RbxTextView) view.findViewById(R.id.fragment_create_username_header)).setText("You're almost done!");
        }
        this.mViewRef = view;
        RbxAnalytics.fireScreenLoaded("socialSignUp");
        return view;
    }

    public void closeDialog() {
        RbxAnalytics.fireButtonClick("socialSignUp", "cancel");
        Utils.hideKeyboard(this.mViewRef);
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        ft.remove(this);
        ft.commit();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
    }

    private void validateUsername() {
        this.mCreateUsernameButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, "Validating...");
        this.mUsernameField.lock();
        final Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
        mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentCreateUsername.6
            @Override // java.lang.Runnable
            public void run() {
                String error = "";
                FragmentCreateUsername.this.mUsername = FragmentCreateUsername.this.mUsernameEditText.getText().toString();
                if (AndroidAppSettings.EnableXBOXSignupRules()) {
                    if (!FragmentCreateUsername.this.mUsername.isEmpty()) {
                        if (FragmentCreateUsername.this.mUsername.length() >= 3) {
                            if (FragmentCreateUsername.this.mUsername.length() <= 20) {
                                if (Pattern.compile("([A-Z]|[a-z]|[0-9]|_)*").matcher(FragmentCreateUsername.this.mUsername).matches()) {
                                    if (FragmentCreateUsername.this.mUsername.charAt(0) != '_' && FragmentCreateUsername.this.mUsername.charAt(FragmentCreateUsername.this.mUsername.length() - 1) != '_') {
                                        if (!FragmentCreateUsername.this.mUsername.contains("__")) {
                                            FragmentCreateUsername.this.launchRemoteUsernameCheck(mUIThreadHandler);
                                        } else {
                                            error = "InvalidUsernameDoubleUnderscore";
                                            FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                                            FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.SignupXBOXUsernameInvalidDoubleUnderscore);
                                        }
                                    } else {
                                        error = "InvalidFirstOrLastCharacter";
                                        FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                                        FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.SignupXBOXUsernameInvalidFirstOrLastCharacter);
                                    }
                                } else {
                                    error = "InvalidCharacters";
                                    FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                                    FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.SignupXBOXUsernameInvalidCharacters);
                                }
                            } else {
                                error = "TooLong";
                                FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                                FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.SignupXBOXUsernameTooLong);
                            }
                        } else {
                            error = "TooShort";
                            FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                            FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.SignupXBOXUsernameTooShort);
                        }
                    } else {
                        error = "Empty";
                        FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                        FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.CreateUsernameEmpty);
                    }
                } else if (!FragmentCreateUsername.this.mUsername.isEmpty()) {
                    if (FragmentCreateUsername.this.mUsername.length() >= 3) {
                        if (FragmentCreateUsername.this.mUsername.length() <= 20) {
                            FragmentCreateUsername.this.launchRemoteUsernameCheck(mUIThreadHandler);
                        } else {
                            FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                            error = "TooLong";
                            FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.CreateUsernameTooLong);
                        }
                    } else {
                        FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                        error = "TooShort";
                        FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.CreateUsernameTooShort);
                    }
                } else {
                    FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                    error = "Empty";
                    FragmentCreateUsername.this.mUsernameField.showErrorText(R.string.CreateUsernameEmpty);
                }
                if (!error.isEmpty()) {
                    FragmentCreateUsername.this.unlockForm();
                    FragmentCreateUsername.this.mUsernameEditText.requestFocus();
                    RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, error, true);
                }
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchRemoteUsernameCheck(final Handler uiThreadHandler) {
        try {
            this.mUsername = URLEncoder.encode(this.mUsername, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, "NotUTF8", true);
            this.mUsernameField.showErrorText(R.string.InvalidCharactersUsed);
        }
        if (AndroidAppSettings.EnableXBOXSignupRules()) {
            RbxHttpGetRequest validationReq = new RbxHttpGetRequest(NativeSettings.usernameCheckUrlXBOX(this.mUsername), new OnRbxHttpRequestFinished() { // from class: com.native.client.FragmentCreateUsername.7
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    if (!response.responseBodyAsString().isEmpty()) {
                        try {
                            JSONObject j = new JSONObject(response.responseBodyAsString());
                            boolean isValid = j.optBoolean("IsValid", false);
                            if (isValid) {
                                FragmentCreateUsername.this.mValidationState = ValidationState.VALID;
                                FragmentCreateUsername.this.mUsernameField.showSuccessText((String) null);
                                FragmentCreateUsername.this.onCreateUsernameButtonClicked();
                            } else {
                                uiThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentCreateUsername.7.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        FragmentCreateUsername.this.launchUsernameSuggestion(false);
                                    }
                                }, 1000L);
                            }
                            return;
                        } catch (JSONException e2) {
                            RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, "ValidationJSONException", true);
                            FragmentCreateUsername.this.mUsernameField.showErrorText("Server response failed. Please try again later.");
                            FragmentCreateUsername.this.unlockForm();
                            return;
                        }
                    }
                    RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, "NoResponse", true);
                    FragmentCreateUsername.this.mUsernameField.showErrorText("Could not contact server. Please try again later.");
                    FragmentCreateUsername.this.unlockForm();
                }
            });
            validationReq.execute();
        } else {
            RbxHttpGetRequest validationReq2 = new RbxHttpGetRequest(NativeSettings.usernameCheckUrl(this.mUsername), new OnRbxHttpRequestFinished() { // from class: com.native.client.FragmentCreateUsername.8
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    if (!response.responseBodyAsString().isEmpty()) {
                        try {
                            JSONObject j = new JSONObject(response.responseBodyAsString());
                            if (j.getInt(ShareConstants.WEB_DIALOG_PARAM_DATA) != 0) {
                                uiThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.FragmentCreateUsername.8.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        FragmentCreateUsername.this.launchUsernameSuggestion(false);
                                    }
                                }, 1000L);
                            } else {
                                FragmentCreateUsername.this.mValidationState = ValidationState.VALID;
                                FragmentCreateUsername.this.mUsernameField.showSuccessText((String) null);
                                FragmentCreateUsername.this.onCreateUsernameButtonClicked();
                            }
                            return;
                        } catch (JSONException e2) {
                            RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, "ValidationJSONException", true);
                            FragmentCreateUsername.this.mUsernameField.showErrorText("Server response failed. Please try again later.");
                            FragmentCreateUsername.this.unlockForm();
                            return;
                        }
                    }
                    RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, "NoResponse", true);
                    FragmentCreateUsername.this.mUsernameField.showErrorText("Could not contact server. Please try again later.");
                    FragmentCreateUsername.this.unlockForm();
                }
            });
            validationReq2.execute();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCreateUsernameButtonClicked() {
        RbxAnalytics.fireButtonClick("socialSignUp", "signup");
        if (this.mValidationState == ValidationState.VALID) {
            String progressText = getResources().getString(R.string.CreatingUsernameProgress);
            this.mCreateUsernameButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_PROGRESS, progressText);
            this.mUsernameField.lock();
            if (this.fbd != null) {
                this.fbd.rbxUsername = this.mUsername;
                Bundle b = new Bundle();
                b.putParcelable(SocialManager.FACEBOOK_DATA_KEY, this.fbd);
                SocialManager.getInstance().facebookSignupStart(b);
                return;
            }
            return;
        }
        validateUsername();
    }

    public void onCreateSuccess() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        SessionManager.getInstance();
        editor.putString(SessionManager.USERNAME_KEY, this.mUsername);
        editor.apply();
        NotificationManager.getInstance().postNotification(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchUsernameSuggestion(final boolean onLaunch) {
        RbxHttpGetRequest suggestReq = new RbxHttpGetRequest(NativeSettings.recommendUsernameUrl(this.mUsername), new OnRbxHttpRequestFinished() { // from class: com.native.client.FragmentCreateUsername.9
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                String error;
                if (!response.responseBodyAsString().isEmpty()) {
                    if (FragmentCreateUsername.this.mUsername.equals(response.responseBodyAsString())) {
                        FragmentCreateUsername.this.mUsernameField.showErrorText("This username is not allowed! Please try another.");
                        error = "UsernameNotAllowed";
                    } else {
                        FragmentCreateUsername.this.mUsernameField.setTextBoxText(response.responseBodyAsString());
                        if (onLaunch) {
                            FragmentCreateUsername.this.mUsernameField.showSuccessText("Try this username!");
                        } else {
                            FragmentCreateUsername.this.mUsernameField.showSuccessText("That username was already taken! Try this one instead.");
                        }
                        error = SignUpResult.StatusUsernameTaken;
                    }
                } else {
                    error = "NoResponseSuggestion";
                    FragmentCreateUsername.this.mUsernameField.showErrorText("Could not contact server. Please try again later.");
                }
                if (!error.isEmpty()) {
                    FragmentCreateUsername.this.mValidationState = ValidationState.INVALID;
                    FragmentCreateUsername.this.unlockForm();
                    RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, true);
                    return;
                }
                FragmentCreateUsername.this.mValidationState = ValidationState.VALID;
                FragmentCreateUsername.this.onCreateUsernameButtonClicked();
                RbxAnalytics.fireFormFieldValidation("socialSignUp", SessionManager.USERNAME_KEY, error, true);
            }
        });
        suggestReq.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockForm() {
        this.mCreateUsernameButton.toggleState(RbxProgressButton.STATE_COMMAND.SHOW_BUTTON);
        this.mUsernameField.unlock();
    }
}
