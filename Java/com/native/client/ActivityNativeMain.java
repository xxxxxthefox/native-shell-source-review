package com.native.client;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Process;
import android.support.v4.view.MenuItemCompat;
import android.support.v7.widget.SearchView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TabHost;
import android.widget.TextView;
import com.facebook.GraphResponse;
import com.google.android.gms.actions.SearchIntents;
import com.jirbo.adcolony.AdColony;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.SessionManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ActivityNativeMain extends NativeActivity implements NotificationManager.Observer, TabHost.OnTabChangeListener {
    private static final int MENU_OPEN_LOCAL_PLACE = 8127;
    private static final int OPEN_LOCAL_PLACE_REQUEST = 8126;
    private static String ctx = "nativeMain";
    public static String latestMorePage = "";
    private Toolbar mToolbar;
    TextView mRobuxBalanceTextView = null;
    TextView mTicketsBalanceTextView = null;
    private ReclickableTabHost mTabHost = null;
    private int mTabRequestedByUser = -1;
    private int mActiveTab = 0;
    private ArrayList<Fragment> mTabContents = new ArrayList<>();
    private Menu mMenu = null;
    private boolean mHideSearchIcon = false;
    private String TAG = "ActivityNativeMain";
    private boolean mIsForeground = false;
    private MenuItem mSearchMenuItem = null;
    private MenuItem mLogoutMenuItem = null;
    private boolean mUseSpecificIcons = false;
    private Integer mPrevColor = 0;
    private ValueAnimator mColorAnimation = null;
    private String mMoreCurrentHeader = null;
    private Integer mMoreCurrentColor = null;
    private boolean mHasFinishedSetup = false;
    private int mMoreIconOffId = R.drawable.icon_more2;
    private int mMoreIconOnId = R.drawable.icon_more2_on;
    OnRbxHttpRequestFinished sessionCheckHandler = new OnRbxHttpRequestFinished() { // from class: com.native.client.ActivityNativeMain.3
        @Override // com.native.client.http.OnRbxHttpRequestFinished
        public void onFinished(HttpResponse response) {
            if (response.responseCode() != 200) {
                SessionManager.getInstance().doLogout(false);
            }
        }
    };

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager.mCurrentActivity = this;
        if (!SessionManager.getInstance().getIsLoggedIn() && SessionManager.getInstance().willStartLogin()) {
            SessionManager.getInstance().retryLogin(this);
        }
        if (!AndroidAppSettings.wereSettingsLoaded()) {
            AndroidAppSettings.fetchFromServer(null);
        }
        if (NativeSettings.isPhone()) {
            setContentView(R.layout.activity_main_phone);
        } else {
            setContentView(R.layout.activity_main);
        }
        this.mToolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(this.mToolbar);
        launchOnStartupRequests();
        this.mTabHost = (ReclickableTabHost) findViewById(android.R.id.tabhost);
        this.mTabHost.setActivityRef(this);
        this.mTabHost.setOnTabChangedListener(this);
        this.mTabHost.setup();
        if (!AndroidAppSettings.EnableValuePages()) {
            createLoggedInTabs();
        } else {
            createGuestTabs();
        }
        this.mMoreCurrentHeader = "More";
        this.mMoreCurrentColor = Integer.valueOf(getResources().getColor(R.color.black));
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        setToolbarIcon(R.drawable.ic_launcher_transparent);
        if (this.mUseSpecificIcons) {
            setToolbarIcon(R.drawable.icon_home);
        }
        getSupportActionBar().setTitle("Home");
        setToolbarTitleTextColor(getResources().getColor(R.color.white));
        this.mPrevColor = Integer.valueOf(getResources().getColor(R.color.RbxGreen1));
        if (SessionManager.getInstance().getIsLoggedIn()) {
            this.mTabHost.setCurrentTab(0);
            this.mTabRequestedByUser = 0;
        } else {
            this.mTabHost.setCurrentTab(1);
            this.mTabRequestedByUser = 1;
            getSupportActionBar().setTitle(R.string.GameWord);
            resetMenuButtons(false, false, true, false);
            changeSearchButton(2);
        }
        updateTabsStatus();
        setTabIndicators();
        this.mHasFinishedSetup = true;
        onTabChanged(this.mTabHost.getCurrentTabTag());
        WelcomeAnimation.start(this, null);
    }

    private void launchOnStartupRequests() {
        RbxHttpGetRequest notificationsRequest = new RbxHttpGetRequest(NativeSettings.accountNotificationsUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.ActivityNativeMain.1
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                if (!response.responseBodyAsString().isEmpty()) {
                    try {
                        JSONObject json = new JSONObject(response.responseBodyAsString());
                        NativeSettings.setAccountNotificationSettings(json);
                        if ((NativeSettings.isEmailNotificationEnabled() && NativeSettings.getUserEmail().isEmpty()) || (NativeSettings.isPasswordNotificationEnabled() && !NativeSettings.userHasPassword)) {
                            ActivityNativeMain.this.mMoreIconOffId = R.drawable.icon_more2_notification;
                            ActivityNativeMain.this.mMoreIconOnId = R.drawable.icon_more2_on_notification;
                            ActivityNativeMain.this.updateIcons();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        notificationsRequest.execute();
        if (AndroidAppSettings.EnableFacebookAuth()) {
            RbxHttpGetRequest hasPasswordRequest = new RbxHttpGetRequest(NativeSettings.userHasPasswordUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.ActivityNativeMain.2
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    if (!response.responseBodyAsString().isEmpty()) {
                        try {
                            JSONObject json = new JSONObject(response.responseBodyAsString());
                            if (response.responseCode() == 200 && json.getString("status").equals(GraphResponse.SUCCESS_KEY)) {
                                NativeSettings.userHasPassword = json.optBoolean("result", true);
                            }
                        } catch (Exception e) {
                            Log.i(ActivityNativeMain.this.TAG, e.toString());
                        }
                    }
                }
            });
            hasPasswordRequest.execute();
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        Utils.mDeviceDisplayMetrics = getResources().getDisplayMetrics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIcons() {
        int tabId = NativeSettings.isPhone() ? 4 : 5;
        View tab = this.mTabHost.getTabWidget().getChildAt(tabId);
        int iconId = this.mActiveTab == tabId ? this.mMoreIconOnId : this.mMoreIconOffId;
        ((ImageView) tab.findViewById(android.R.id.icon)).setImageResource(iconId);
    }

    public void clearSettingsNotification() {
        if (!NativeSettings.isEmailNotificationEnabled() && !NativeSettings.isPasswordNotificationEnabled()) {
            this.mMoreIconOffId = R.drawable.icon_more2;
            this.mMoreIconOnId = R.drawable.icon_more2_on;
            updateIcons();
            ((NativeWebFragment) this.mTabContents.get(this.mActiveTab)).getJavascriptInterface().clearSettingsNotification();
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        UpgradeCheckHelper.checkForUpdate(this);
        if (SessionManager.getInstance().getIsLoggedIn()) {
            SessionManager.getInstance().doSessionCheck(this.sessionCheckHandler);
        }
        NotificationManager.getInstance().addObserver(this);
        SessionManager.mCurrentActivity = this;
        File file = new File(getCacheDir(), NativeSettings.exceptionReasonFilename());
        if (file.exists()) {
            List<String> lines = Utils.readTextFile(file.toString());
            file.delete();
            Utils.alertUnexpectedError(lines.get(0));
        }
        Utils.onRateMeMaybe(this);
        AdColony.resume(this);
        this.mIsForeground = true;
        Handler handler = new Handler(getMainLooper());
        handler.postDelayed(new Runnable() { // from class: com.native.client.ActivityNativeMain.4
            @Override // java.lang.Runnable
            public void run() {
                if (ActivityNativeMain.this.mIsForeground) {
                    Utils.killBackgroundProcesses(ActivityNativeMain.this);
                }
            }
        }, 2000L);
        Intent incomingIntent = getIntent();
        if (incomingIntent != null && incomingIntent.getBooleanExtra("launchWithProtocol", false) && incomingIntent.getStringExtra("native_placeid") != null) {
            int placeId = 0;
            try {
                placeId = Integer.parseInt(incomingIntent.getStringExtra("native_placeid"));
            } finally {
                if (placeId > 0) {
                    Bundle params = new Bundle();
                    params.putInt("placeId", placeId);
                    params.putInt("requestType", 0);
                    launchGame(params);
                }
            }
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        NotificationManager.getInstance().removerObserver(this);
        AdColony.pause();
        this.mIsForeground = false;
    }

    private void createGuestTabs() {
        createValueSectionTab(FragmentValuePage.PAGE.HOME, "Home", R.string.HomeWord, R.drawable.icon_home);
        createWebSectionTab(NativeSettings.gamesUrl(), "Games", R.string.GameWord, R.drawable.icon_game);
        Utils.sendAnalytics("GamesUrl", NativeSettings.gamesUrlBroken());
        if (NativeSettings.isPhone()) {
            createValueSectionTab(FragmentValuePage.PAGE.FRIENDS, "Friends", R.string.FriendsWord, R.drawable.icon_friends);
            createValueSectionTab(FragmentValuePage.PAGE.MESSAGES, "Messages", R.string.MessagesWordPhone, R.drawable.icon_messages);
            createValueSectionTab(FragmentValuePage.PAGE.MORE, "More", R.string.MoreWord, this.mMoreIconOffId);
        } else {
            createValueSectionTab(FragmentValuePage.PAGE.CATALOG, "Catalog", R.string.CatalogWord, R.drawable.icon_catalog);
            createValueSectionTab(FragmentValuePage.PAGE.FRIENDS, "Friends", R.string.FriendsWord, R.drawable.icon_friends);
            createValueSectionTab(FragmentValuePage.PAGE.MESSAGES, "Messages", R.string.MessagesWord, R.drawable.icon_messages);
            createValueSectionTab(FragmentValuePage.PAGE.MORE, "More", R.string.MoreWord, this.mMoreIconOffId);
        }
    }

    private void createLoggedInTabs() {
        createWebSectionTab(NativeSettings.homeUrl(), "Home", R.string.HomeWord, R.drawable.icon_home);
        createWebSectionTab(NativeSettings.gamesUrl(), "Games", R.string.GameWord, R.drawable.icon_game);
        Utils.sendAnalytics("GamesUrl", NativeSettings.gamesUrlBroken());
        if (NativeSettings.isPhone()) {
            createWebSectionTab(NativeSettings.friendsUrl(), "Friends", R.string.FriendsWord, R.drawable.icon_friends);
            createWebSectionTab(NativeSettings.messagesUrl(), "Messages", R.string.MessagesWordPhone, R.drawable.icon_messages);
            createLocalWebSectionTab("more_phone.html", "More", R.string.MoreWord, this.mMoreIconOffId);
        } else {
            createWebSectionTab(NativeSettings.catalogUrl(), "Catalog", R.string.CatalogWord, R.drawable.icon_catalog);
            createWebSectionTab(NativeSettings.friendsUrl(), "Friends", R.string.FriendsWord, R.drawable.icon_friends);
            createWebSectionTab(NativeSettings.messagesUrl(), "Messages", R.string.MessagesWord, R.drawable.icon_messages);
            createLocalWebSectionTab("more.html", "More", R.string.MoreWord, this.mMoreIconOffId);
        }
    }

    private void createWebSectionTab(String url, String tag, int title_id, int icon_id) {
        NativeWebFragment fragment = new NativeWebFragment();
        this.mTabContents.add(fragment);
        fragment.setDefaultUrl(url);
        fragment.loadURL(url);
        createTabIndicator(tag, title_id, icon_id);
    }

    private void createValueSectionTab(FragmentValuePage.PAGE page, String tag, int title_id, int icon_id) {
        FragmentValuePage fragment = new FragmentValuePage();
        Bundle args = new Bundle();
        args.putSerializable("page", page);
        fragment.setArguments(args);
        this.mTabContents.add(fragment);
        createTabIndicator(tag, title_id, icon_id);
    }

    private void createLocalWebSectionTab(String url, String tag, int title_id, int icon_id) {
        NativeWebFragment fragment = new NativeWebFragment();
        Bundle args = new Bundle();
        args.putBoolean("enablePullToRefresh", false);
        fragment.setArguments(args);
        this.mTabContents.add(fragment);
        fragment.setDefaultUrl("file:///android_asset/html/" + url);
        fragment.loadURL("file:///android_asset/html/" + url);
        createTabIndicator(tag, title_id, icon_id);
    }

    private View createTabIndicator(String tag, int title_id, int icon_id) {
        View button = getLayoutInflater().inflate(R.layout.tab_button_layout, (ViewGroup) null, false);
        ImageView icon = (ImageView) button.findViewById(android.R.id.icon);
        icon.setImageResource(icon_id);
        TextView textView = (TextView) button.findViewById(android.R.id.title);
        textView.setText(title_id);
        if (getResources().getDisplayMetrics().density < 2.0d) {
            textView.setTextSize(2, 8.0f);
        }
        TabHost.TabSpec spec = this.mTabHost.newTabSpec(tag).setIndicator(button).setContent(new TabHost.TabContentFactory() { // from class: com.native.client.ActivityNativeMain.5
            @Override // android.widget.TabHost.TabContentFactory
            public View createTabContent(String s) {
                return new View(ActivityNativeMain.this);
            }
        });
        this.mTabHost.addTab(spec);
        return button;
    }

    private void updateTabsStatus() {
        if (SessionManager.getInstance().getIsLoggedIn()) {
            if (this.mTabRequestedByUser > 0) {
                this.mTabHost.setCurrentTab(this.mTabRequestedByUser);
                this.mTabRequestedByUser = -1;
                return;
            }
            return;
        }
        if (this.mTabHost.getCurrentTab() == 0) {
            this.mTabHost.setCurrentTab(1);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        this.mMenu = menu;
        if (SessionManager.getInstance().getIsLoggedIn()) {
            resetMenuButtons(true, true, true, false);
            changeSearchButton(1);
        } else {
            resetMenuButtons(false, false, true, false);
            changeSearchButton(2);
        }
        menu.add(0, MENU_OPEN_LOCAL_PLACE, 0, "Open local place file");
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == MENU_OPEN_LOCAL_PLACE) {
            Intent picker = new Intent(Build.VERSION.SDK_INT >= 19 ? "android.intent.action.OPEN_DOCUMENT" : "android.intent.action.GET_CONTENT");
            picker.addCategory("android.intent.category.OPENABLE");
            picker.setType("*/*");
            picker.addFlags(1);
            startActivityForResult(picker, OPEN_LOCAL_PLACE_REQUEST);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        Uri source;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != OPEN_LOCAL_PLACE_REQUEST || resultCode != -1 || data == null || (source = data.getData()) == null) {
            return;
        }
        File target = new File(getCacheDir(), "local-place-" + System.currentTimeMillis() + ".rbxl");
        InputStream input = null;
        FileOutputStream output = null;
        try {
            try {
                input = getContentResolver().openInputStream(source);
                if (input == null) {
                    throw new IOException("The selected file could not be opened");
                }
                FileOutputStream output2 = new FileOutputStream(target);
                try {
                    byte[] buffer = new byte[8192];
                    while (true) {
                        int count = input.read(buffer);
                        if (count == -1) {
                            break;
                        } else {
                            output2.write(buffer, 0, count);
                        }
                    }
                    output2.flush();
                    output2.close();
                    FileOutputStream output3 = null;
                    input.close();
                    InputStream input2 = null;
                    Bundle params = new Bundle();
                    params.putInt("placeId", 0);
                    params.putInt("requestType", -1);
                    params.putString("localPlacePath", target.getAbsolutePath());
                    launchGame(params);
                    if (0 != 0) {
                        try {
                            input2.close();
                        } catch (IOException e) {
                        }
                    }
                    if (0 != 0) {
                        try {
                            output3.close();
                        } catch (IOException e2) {
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    output = output2;
                    target.delete();
                    Log.e(this.TAG, "Could not copy selected local place", e);
                    Utils.alert("Could not read the selected place file.");
                    if (input != null) {
                        try {
                            input.close();
                        } catch (IOException e4) {
                        }
                    }
                    if (output != null) {
                        try {
                            output.close();
                        } catch (IOException e5) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    output = output2;
                    if (input != null) {
                        try {
                            input.close();
                        } catch (IOException e6) {
                        }
                    }
                    if (output == null) {
                        throw th;
                    }
                    try {
                        output.close();
                        throw th;
                    } catch (IOException e7) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e = e8;
        }
    }

    private void setTabIndicators() {
        View tab = this.mTabHost.getTabWidget().getChildAt(0);
        tab.setBackgroundResource(R.drawable.tab_indicator_blue_dark);
        View tab2 = this.mTabHost.getTabWidget().getChildAt(1);
        tab2.setBackgroundResource(R.drawable.tab_indicator_green);
        if (NativeSettings.isPhone()) {
            View tab3 = this.mTabHost.getTabWidget().getChildAt(2);
            tab3.setBackgroundResource(R.drawable.tab_indicator_blue);
        } else {
            View tab4 = this.mTabHost.getTabWidget().getChildAt(2);
            tab4.setBackgroundResource(R.drawable.tab_indicator_green);
        }
        View tab5 = this.mTabHost.getTabWidget().getChildAt(3);
        tab5.setBackgroundResource(R.drawable.tab_indicator_blue);
        if (NativeSettings.isPhone()) {
            View tab6 = this.mTabHost.getTabWidget().getChildAt(4);
            tab6.setBackgroundResource(R.drawable.tab_indicator_black);
        } else {
            View tab7 = this.mTabHost.getTabWidget().getChildAt(4);
            tab7.setBackgroundResource(R.drawable.tab_indicator_blue);
            View tab8 = this.mTabHost.getTabWidget().getChildAt(5);
            tab8.setBackgroundResource(R.drawable.tab_indicator_black);
        }
    }

    private void showSignupDialog() {
        Bundle args = new Bundle();
        args.putBoolean("isActivityMain", true);
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        FragmentSignUp fragment = new FragmentSignUp();
        fragment.setArguments(args);
        ft.add(Utils.getCurrentActivityId(this), fragment, FragmentSignUp.FRAGMENT_TAG);
        ft.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLogoutDialog() {
        RbxAnalytics.fireScreenLoaded("logout");
        AlertDialog dialog = new AlertDialog.Builder(this).setMessage(R.string.LogoutConfirmation).setPositiveButton(R.string.LogoutWord, new DialogInterface.OnClickListener() { // from class: com.native.client.ActivityNativeMain.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                RbxAnalytics.fireButtonClick("logout", "yes");
                dialog2.dismiss();
                SessionManager.getInstance().doLogout();
            }
        }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.native.client.ActivityNativeMain.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                RbxAnalytics.fireButtonClick("logout", "no");
                dialog2.dismiss();
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.native.client.ActivityNativeMain.6
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog2) {
                RbxAnalytics.fireButtonClick("logout", "no");
                dialog2.dismiss();
            }
        }).create();
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRobuxDialog() {
        NativeWebFragment fragment = new NativeWebFragment();
        Bundle args = new Bundle();
        int abHeight = getSupportActionBar().getHeight();
        int tabHeight = this.mTabHost.getTabWidget().getHeight();
        args.putBoolean("showRobux", true);
        args.putInt("dialogHeight", getResources().getDisplayMetrics().heightPixels - (abHeight + tabHeight));
        fragment.setArguments(args);
        fragment.loadURL(NativeSettings.robuxOnlyUrl());
        fragment.setStyle(0, R.style.Theme_Native_WebDialogCenteredTitle);
        fragment.show(getFragmentManager(), "dialog");
        fireButtonClick("robux");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBuildersClubDialog() {
        NativeWebFragment fragment = new NativeWebFragment();
        Bundle args = new Bundle();
        int abHeight = getSupportActionBar().getHeight();
        int tabHeight = this.mTabHost.getTabWidget().getHeight();
        args.putBoolean("showBC", true);
        args.putInt("dialogHeight", getResources().getDisplayMetrics().heightPixels - (abHeight + tabHeight));
        fragment.setArguments(args);
        fragment.loadURL(NativeSettings.buildersClubOnlyUrl());
        fragment.setStyle(1, fragment.getTheme());
        fragment.show(getFragmentManager(), "dialog");
        fireButtonClick("buildersClub");
    }

    public void showSettingsDialog() {
        fireButtonClick("settings");
        if (AndroidAppSettings.EnableFacebookAuth()) {
            SocialManager.getInstance().facebookGetUserInfoStart(null);
        }
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        FragmentSettings fragment = new FragmentSettings();
        ft.add(Utils.getCurrentActivityId(this), fragment, FragmentSettings.FRAGMENT_TAG);
        ft.commit();
    }

    private void launchGame(Bundle params) {
        NativeSettings.dontReloadMorePage = true;
        int pid = Process.myPid();
        boolean debuggerAttached = Debug.isDebuggerConnected();
        int placeId = params.getInt("placeId", 0);
        String str = this.TAG;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(placeId);
        objArr[1] = Integer.valueOf(pid);
        objArr[2] = debuggerAttached ? "attached" : "none";
        Log.i(str, Utils.format("Launching PlaceId:%s Pid:%d Debuger:%s", objArr));
        Intent intent = new Intent(this, (Class<?>) ActivityGlView.class);
        intent.setFlags(335544320);
        intent.putExtra("native_placeId", placeId);
        intent.putExtra("native_userId", params.getInt("userId", 0));
        intent.putExtra("native_accessCode", params.getString("accessCode", ""));
        intent.putExtra("native_gameId", params.getString("gameId", ""));
        intent.putExtra("native_joinRequestType", params.getInt("requestType", -1));
        intent.putExtra("native_local_place_path", params.getString("localPlacePath", ""));
        intent.putExtra("native_launcher_pid", pid);
        intent.putExtra("native_launcher_debugger_attached", debuggerAttached);
        startActivity(intent);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String s) {
        MenuItem searchMenuItem;
        SessionManager sm = SessionManager.getInstance();
        if (this.mHasFinishedSetup) {
            if (this.mTabHost.getCurrentTab() != 1 && !sm.getIsLoggedIn() && !AndroidAppSettings.EnableValuePages()) {
                this.mTabRequestedByUser = this.mTabHost.getCurrentTab();
                showSignupDialog();
                this.mTabHost.setCurrentTab(1);
                this.mActiveTab = 1;
            } else {
                resetPrevTab();
                hideKeyboardNoView();
                if (this.mMenu != null && (searchMenuItem = this.mMenu.findItem(R.id.action_search)) != null) {
                    SearchView sv = (SearchView) MenuItemCompat.getActionView(searchMenuItem);
                    sv.onActionViewCollapsed();
                }
                if (AndroidAppSettings.EnableValuePages()) {
                    FragmentTransaction transaction = getFragmentManager().beginTransaction();
                    transaction.setCustomAnimations(R.animator.slide_in_from_right, R.animator.slide_out_to_left);
                    Fragment oldFragment = this.mTabContents.get(this.mActiveTab);
                    transaction.hide(oldFragment);
                    int currentTab = this.mTabHost.getCurrentTab();
                    Fragment newFragment = this.mTabContents.get(currentTab);
                    if (!newFragment.isAdded()) {
                        transaction.add(R.id.realtabcontent, newFragment);
                    } else {
                        transaction.show(newFragment);
                    }
                    transaction.commit();
                    setActiveTabOptions(currentTab);
                    this.mActiveTab = this.mTabHost.getCurrentTab();
                } else {
                    FragmentTransaction transaction2 = getFragmentManager().beginTransaction();
                    Fragment oldFragment2 = this.mTabContents.get(this.mActiveTab);
                    transaction2.hide(oldFragment2);
                    int currentTab2 = this.mTabHost.getCurrentTab();
                    Fragment newFragment2 = this.mTabContents.get(currentTab2);
                    if (!newFragment2.isAdded()) {
                        transaction2.add(R.id.realtabcontent, newFragment2);
                    }
                    transaction2.show(newFragment2);
                    transaction2.commit();
                    setActiveTabOptions(currentTab2);
                    this.mActiveTab = this.mTabHost.getCurrentTab();
                }
            }
            RbxAnalytics.fireButtonClick(ctx, getCurrentTabName(), sm.getIsLoggedIn() ? "isLoggedIn" : "isGuest");
        }
    }

    private void setActiveTabOptions(int currentTab) {
        ImageView icon = (ImageView) this.mTabHost.getCurrentTabView().findViewById(android.R.id.icon);
        TextView title = (TextView) this.mTabHost.getCurrentTabView().findViewById(android.R.id.title);
        switch (currentTab) {
            case 0:
                icon.setImageResource(R.drawable.icon_home_on);
                title.setTextColor(getResources().getColor(R.color.RbxBlue3));
                this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_blue_dark);
                getSupportActionBar().setTitle("Home");
                if (this.mUseSpecificIcons) {
                    setToolbarIcon(R.drawable.icon_home);
                }
                resetMenuButtons(true, true, true, false);
                changeSearchButton(1);
                startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxBlue3)));
                break;
            case 1:
                icon.setImageResource(R.drawable.icon_game_on);
                title.setTextColor(getResources().getColor(R.color.RbxGreen1));
                this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_green);
                getSupportActionBar().setTitle("Games");
                if (this.mUseSpecificIcons) {
                    setToolbarIcon(R.drawable.icon_game);
                }
                if (SessionManager.getInstance().getIsLoggedIn()) {
                    resetMenuButtons(true, true, true, false);
                } else {
                    resetMenuButtons(false, false, true, false);
                }
                changeSearchButton(2);
                startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxGreen1)));
                break;
            case 2:
                if (NativeSettings.isPhone()) {
                    icon.setImageResource(R.drawable.icon_friends_on);
                    title.setTextColor(getResources().getColor(R.color.RbxBlue1));
                    this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_blue);
                    getSupportActionBar().setTitle("Friends");
                    if (this.mUseSpecificIcons) {
                        setToolbarIcon(R.drawable.icon_friends);
                    }
                    resetMenuButtons(true, true, false, false);
                    startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxBlue1)));
                } else {
                    icon.setImageResource(R.drawable.icon_catalog_on);
                    title.setTextColor(getResources().getColor(R.color.RbxGreen1));
                    this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_green);
                    getSupportActionBar().setTitle("Catalog");
                    if (this.mUseSpecificIcons) {
                        setToolbarIcon(R.drawable.icon_catalog);
                    }
                    resetMenuButtons(true, true, true, false);
                    changeSearchButton(3);
                    startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxGreen1)));
                }
                break;
            case 3:
                if (NativeSettings.isPhone()) {
                    icon.setImageResource(R.drawable.icon_messages_on);
                    title.setTextColor(getResources().getColor(R.color.RbxBlue1));
                    this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_blue);
                    getSupportActionBar().setTitle("Messages");
                    if (this.mUseSpecificIcons) {
                        setToolbarIcon(R.drawable.icon_messages);
                    }
                    resetMenuButtons(true, true, false, false);
                    startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxBlue1)));
                } else {
                    icon.setImageResource(R.drawable.icon_friends_on);
                    title.setTextColor(getResources().getColor(R.color.RbxBlue1));
                    this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_blue);
                    getSupportActionBar().setTitle("Friends");
                    if (this.mUseSpecificIcons) {
                        setToolbarIcon(R.drawable.icon_friends);
                    }
                    resetMenuButtons(true, true, false, false);
                    startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxBlue1)));
                }
                break;
            case 4:
                if (NativeSettings.isPhone()) {
                    icon.setImageResource(this.mMoreIconOnId);
                    title.setTextColor(getResources().getColor(R.color.black));
                    this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_black);
                    getSupportActionBar().setTitle(this.mMoreCurrentHeader);
                    if (this.mUseSpecificIcons) {
                        setToolbarIcon(this.mMoreIconOnId);
                    }
                    resetMenuButtons(true, true, false, true);
                    startNewTransition(this.mMoreCurrentColor);
                } else {
                    icon.setImageResource(R.drawable.icon_messages_on);
                    title.setTextColor(getResources().getColor(R.color.RbxBlue1));
                    this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_blue);
                    getSupportActionBar().setTitle("Messages");
                    if (this.mUseSpecificIcons) {
                        setToolbarIcon(R.drawable.icon_messages);
                    }
                    resetMenuButtons(true, true, false, false);
                    startNewTransition(Integer.valueOf(getResources().getColor(R.color.RbxBlue1)));
                }
                break;
            case 5:
                icon.setImageResource(this.mMoreIconOnId);
                title.setTextColor(getResources().getColor(R.color.black));
                this.mTabHost.getCurrentTabView().setBackgroundResource(R.drawable.tab_indicator_black);
                getSupportActionBar().setTitle(this.mMoreCurrentHeader);
                if (this.mUseSpecificIcons) {
                    setToolbarIcon(this.mMoreIconOnId);
                }
                resetMenuButtons(true, true, false, true);
                startNewTransition(this.mMoreCurrentColor);
                break;
        }
    }

    private void resetMenuButtons(boolean showRobux, boolean showBC, boolean showSearch, boolean showLogout) {
        if (this.mMenu != null) {
            this.mMenu.removeItem(R.id.action_logout);
            this.mMenu.removeItem(R.id.action_robux);
            this.mMenu.removeItem(R.id.action_search);
            this.mMenu.removeItem(R.id.action_tickets);
            if (showSearch) {
                MenuInflater inflater = getMenuInflater();
                inflater.inflate(R.menu.menu_button_search, this.mMenu);
                this.mSearchMenuItem = this.mMenu.findItem(R.id.action_search);
            }
            if (showRobux) {
                addRobuxButton();
            }
            if (showBC) {
                addBCButton();
            }
            if (showLogout) {
                addLogoutButton();
            }
        }
    }

    private void addRobuxButton() {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_button_robux, this.mMenu);
        MenuItem robuxItem = this.mMenu.findItem(R.id.action_robux);
        View robux_button = MenuItemCompat.getActionView(robuxItem);
        robux_button.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityNativeMain.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityNativeMain.this.showRobuxDialog();
            }
        });
        this.mRobuxBalanceTextView = (TextView) robux_button.findViewById(R.id.robux_balance);
        this.mRobuxBalanceTextView.setText("" + Utils.formatRobuxBalance(SessionManager.getInstance().getRobuxBalance()));
    }

    private void addBCButton() {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_button_bc, this.mMenu);
        MenuItem ticketsItem = this.mMenu.findItem(R.id.action_tickets);
        View tickets_button = MenuItemCompat.getActionView(ticketsItem);
        tickets_button.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityNativeMain.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityNativeMain.this.showBuildersClubDialog();
            }
        });
    }

    private void addLogoutButton() {
        if (this.mMenu != null && this.mMenu.findItem(R.id.action_logout) == null) {
            MenuInflater inflater = getMenuInflater();
            inflater.inflate(R.menu.menu_button_logout, this.mMenu);
            this.mLogoutMenuItem = this.mMenu.findItem(R.id.action_logout);
            View logout_button = MenuItemCompat.getActionView(this.mLogoutMenuItem);
            logout_button.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityNativeMain.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActivityNativeMain.this.showLogoutDialog();
                }
            });
        }
    }

    public void startNewTransition(final Integer newColor) {
        int duration;
        if (this.mColorAnimation != null && this.mColorAnimation.isRunning()) {
            this.mColorAnimation.cancel();
        }
        if (newColor.equals(this.mPrevColor)) {
            if (this.mPrevColor.intValue() == getResources().getColor(R.color.RbxBlue1)) {
                this.mColorAnimation = ValueAnimator.ofObject(new ArgbEvaluator(), this.mPrevColor, Integer.valueOf(getResources().getColor(R.color.RbxBlueLight)));
            } else if (this.mPrevColor.intValue() == getResources().getColor(R.color.RbxGreen1)) {
                this.mColorAnimation = ValueAnimator.ofObject(new ArgbEvaluator(), this.mPrevColor, Integer.valueOf(getResources().getColor(R.color.RbxGreenLight)));
            } else if (this.mPrevColor.intValue() == getResources().getColor(R.color.black)) {
                this.mColorAnimation = ValueAnimator.ofObject(new ArgbEvaluator(), this.mPrevColor, Integer.valueOf(getResources().getColor(R.color.RbxGray2)));
            }
            duration = 350;
        } else {
            this.mColorAnimation = ValueAnimator.ofObject(new ArgbEvaluator(), this.mPrevColor, newColor);
            duration = 700;
        }
        this.mColorAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.ActivityNativeMain.12
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (ActivityNativeMain.this.mToolbar != null) {
                    ActivityNativeMain.this.mToolbar.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
            }
        });
        this.mColorAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.native.client.ActivityNativeMain.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                if (newColor.equals(ActivityNativeMain.this.mPrevColor)) {
                    if (ActivityNativeMain.this.mPrevColor.intValue() != ActivityNativeMain.this.getResources().getColor(R.color.RbxBlue1)) {
                        if (ActivityNativeMain.this.mPrevColor.intValue() != ActivityNativeMain.this.getResources().getColor(R.color.RbxGreen1)) {
                            if (ActivityNativeMain.this.mPrevColor.intValue() == ActivityNativeMain.this.getResources().getColor(R.color.black)) {
                                ActivityNativeMain.this.mPrevColor = Integer.valueOf(ActivityNativeMain.this.getResources().getColor(R.color.RbxGray2));
                                ActivityNativeMain.this.startNewTransition(newColor);
                                return;
                            }
                            return;
                        }
                        ActivityNativeMain.this.mPrevColor = Integer.valueOf(ActivityNativeMain.this.getResources().getColor(R.color.RbxGreenLight));
                        ActivityNativeMain.this.startNewTransition(newColor);
                        return;
                    }
                    ActivityNativeMain.this.mPrevColor = Integer.valueOf(ActivityNativeMain.this.getResources().getColor(R.color.RbxBlueLight));
                    ActivityNativeMain.this.startNewTransition(newColor);
                    return;
                }
                ActivityNativeMain.this.mPrevColor = newColor;
            }
        });
        this.mColorAnimation.setDuration(duration);
        this.mColorAnimation.start();
    }

    private void changeSearchButton(final int type) {
        if (this.mMenu != null) {
            int notification = -1;
            int stringId = -1;
            if (type == 1) {
                notification = 102;
                stringId = R.string.SearchUsersWord;
            } else if (type == 2) {
                notification = 104;
                stringId = R.string.SearchGamesWord;
            } else if (type == 3) {
                notification = 105;
                stringId = R.string.SearchCatalogWord;
            }
            if (notification != -1 && stringId != -1) {
                final int id = notification;
                MenuItem searchItem = this.mMenu.findItem(R.id.action_search);
                SearchView searchView = (SearchView) MenuItemCompat.getActionView(searchItem);
                searchView.setVisibility(0);
                this.mSearchMenuItem.setEnabled(true);
                this.mHideSearchIcon = false;
                ImageView v = (ImageView) searchView.findViewById(R.id.search_button);
                v.setImageResource(R.drawable.icon_search_32x32);
                v.setOnTouchListener(new View.OnTouchListener() { // from class: com.native.client.ActivityNativeMain.14
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View v2, MotionEvent event) {
                        if (event.getAction() == 0) {
                            switch (type) {
                                case 1:
                                    RbxAnalytics.fireButtonClick(ActivityNativeMain.ctx, "searchOpen", "users");
                                    break;
                                case 2:
                                    RbxAnalytics.fireButtonClick(ActivityNativeMain.ctx, "searchOpen", "games");
                                    break;
                                case 3:
                                    RbxAnalytics.fireButtonClick(ActivityNativeMain.ctx, "searchOpen", "catalog");
                                    break;
                            }
                            return false;
                        }
                        return false;
                    }
                });
                EditText searchText = (EditText) searchView.findViewById(R.id.search_src_text);
                searchText.setTextColor(-1);
                searchText.setHintTextColor(-1);
                View searchPlate = searchView.findViewById(R.id.search_plate);
                searchPlate.setBackgroundResource(R.drawable.textfield_searchview_holo_light);
                ImageView searchCloseView = (ImageView) searchView.findViewById(R.id.search_close_btn);
                searchCloseView.setImageResource(R.drawable.icon_close_14x14);
                searchCloseView.setOnTouchListener(new View.OnTouchListener() { // from class: com.native.client.ActivityNativeMain.15
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View v2, MotionEvent event) {
                        if (event.getAction() == 0) {
                            switch (type) {
                                case 1:
                                    RbxAnalytics.fireButtonClick(ActivityNativeMain.ctx, "searchClose", "users");
                                    break;
                                case 2:
                                    RbxAnalytics.fireButtonClick(ActivityNativeMain.ctx, "searchClose", "games");
                                    break;
                                case 3:
                                    RbxAnalytics.fireButtonClick(ActivityNativeMain.ctx, "searchClose", "catalog");
                                    break;
                            }
                            return false;
                        }
                        return false;
                    }
                });
                searchView.setQueryHint(getResources().getString(stringId));
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.native.client.ActivityNativeMain.16
                    @Override // android.support.v7.widget.SearchView.OnQueryTextListener
                    public boolean onQueryTextSubmit(String s) {
                        Bundle gameData = new Bundle();
                        gameData.putString(SearchIntents.EXTRA_QUERY, s);
                        NotificationManager.getInstance().postNotification(id, gameData);
                        return true;
                    }

                    @Override // android.support.v7.widget.SearchView.OnQueryTextListener
                    public boolean onQueryTextChange(String s) {
                        return false;
                    }
                });
                searchText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.native.client.ActivityNativeMain.17
                    @Override // android.view.View.OnFocusChangeListener
                    public void onFocusChange(View view, boolean hasFocus) {
                        if (!hasFocus) {
                            ActivityNativeMain.this.hideKeyboardNoView();
                            MenuItem searchItem2 = ActivityNativeMain.this.mMenu.findItem(R.id.action_search);
                            SearchView sv = (SearchView) MenuItemCompat.getActionView(searchItem2);
                            sv.onActionViewCollapsed();
                        }
                    }
                });
                return;
            }
            Log.e(this.TAG, "ERROR: Unknown type in changeSearchButton.");
        }
    }

    private void resetPrevTab() {
        ImageView icon = (ImageView) this.mTabHost.getTabWidget().getChildAt(this.mActiveTab).findViewById(android.R.id.icon);
        TextView title = (TextView) this.mTabHost.getTabWidget().getChildAt(this.mActiveTab).findViewById(android.R.id.title);
        title.setTextColor(Color.parseColor("#000000"));
        switch (this.mActiveTab) {
            case 0:
                icon.setImageResource(R.drawable.icon_home);
                break;
            case 1:
                icon.setImageResource(R.drawable.icon_game);
                break;
            case 2:
                if (NativeSettings.isPhone()) {
                    icon.setImageResource(R.drawable.icon_friends);
                } else {
                    icon.setImageResource(R.drawable.icon_catalog);
                }
                break;
            case 3:
                if (NativeSettings.isPhone()) {
                    icon.setImageResource(R.drawable.icon_messages);
                } else {
                    icon.setImageResource(R.drawable.icon_friends);
                }
                break;
            case 4:
                if (NativeSettings.isPhone()) {
                    icon.setImageResource(this.mMoreIconOffId);
                } else {
                    icon.setImageResource(R.drawable.icon_messages);
                }
                break;
            case 5:
                icon.setImageResource(this.mMoreIconOffId);
                break;
        }
    }

    public void updateMoreProperties(String newTitle, Integer newColor) {
        this.mMoreCurrentColor = newColor;
        this.mMoreCurrentHeader = newTitle;
        getSupportActionBar().setTitle(newTitle);
    }

    private void hideKeyboard() {
        View viewWithFocus = getCurrentFocus();
        if (viewWithFocus != null) {
            InputMethodManager inputManager = (InputMethodManager) getSystemService("input_method");
            inputManager.hideSoftInputFromWindow(viewWithFocus.getWindowToken(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideKeyboardNoView() {
        InputMethodManager inputManager = (InputMethodManager) getSystemService("input_method");
        inputManager.hideSoftInputFromWindow(findViewById(android.R.id.content).getWindowToken(), 2);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!closeOpenFrags()) {
            Fragment currentFrag = this.mTabContents.get(this.mTabHost.getCurrentTab());
            boolean promptLogOut = true;
            if (currentFrag instanceof NativeWebFragment) {
                promptLogOut = true & (!((NativeWebFragment) currentFrag).goBack());
            }
            if (promptLogOut) {
                if (!SessionManager.getInstance().getIsLoggedIn()) {
                    launchActivityStart();
                } else {
                    showLogoutDialog();
                }
            }
        }
    }

    private boolean closeOpenFrags() {
        FragmentManager fm = getFragmentManager();
        Fragment frag = fm.findFragmentByTag(FragmentSignUp.FRAGMENT_TAG);
        if (frag != null) {
            ((FragmentSignUp) frag).closeDialog();
            return true;
        }
        Fragment frag2 = fm.findFragmentByTag(FragmentChangeEmail.FRAGMENT_TAG);
        if (frag2 != null) {
            ((FragmentChangeEmail) frag2).closeDialog();
            return true;
        }
        Fragment frag3 = fm.findFragmentByTag(FragmentChangePassword.FRAGMENT_TAG);
        if (frag3 != null) {
            ((FragmentChangePassword) frag3).closeDialog();
            return true;
        }
        Fragment frag4 = fm.findFragmentByTag(FragmentSettings.FRAGMENT_TAG);
        if (frag4 != null) {
            ((FragmentSettings) frag4).closeDialog();
            return true;
        }
        return false;
    }

    private void launchActivityStart() {
        finish();
        Intent intent = new Intent(this, (Class<?>) ActivityStart.class);
        intent.putExtra("returningFromNativeMain", true);
        startActivity(intent);
    }

    @Override // com.native.client.managers.NotificationManager.Observer
    public void handleNotification(int notificationId, Bundle userParam) {
        switch (notificationId) {
            case 1:
                FragmentManager m = getFragmentManager();
                Fragment f = m.findFragmentByTag(FragmentSignUp.FRAGMENT_TAG);
                if (f != null) {
                    m.beginTransaction().remove(f).commit();
                }
                updateTabsStatus();
                return;
            case 2:
                FragmentLogin login = (FragmentLogin) getFragmentManager().findFragmentByTag(FragmentLogin.FRAGMENT_TAG);
                if (login == null || !login.isVisible()) {
                    launchActivityStart();
                    return;
                }
                break;
            case 3:
                break;
            case 6:
            case 103:
                onLoginCaptchaSolved();
                return;
            case 10:
                onFacebookConnectionUpdate();
                onFacebookConnectionUpdateStop();
                return;
            case 11:
                onFacebookConnectionUpdate();
                onFacebookConnectionUpdateStop();
                return;
            case 12:
                onFacebookConnectionUpdate();
                return;
            case 13:
                onFacebookConnectionUpdateStart("Connecting...");
                return;
            case 14:
                onFacebookConnectionUpdateStart("Disconnecting...");
                return;
            case 15:
                onFacebookConnectionUpdateStop();
                return;
            case 16:
                onFacebookConnectionUpdateStop();
                return;
            case 101:
                launchGame(userParam);
                return;
            case 102:
                hideKeyboard();
                String query = userParam.getString(SearchIntents.EXTRA_QUERY);
                String url = NativeSettings.searchUsersUrl(query);
                NativeWebFragment webView = (NativeWebFragment) this.mTabContents.get(this.mTabHost.getCurrentTab());
                webView.loadURL(url);
                return;
            case 104:
                hideKeyboard();
                String query2 = userParam.getString(SearchIntents.EXTRA_QUERY);
                String url2 = NativeSettings.searchGamesUrl(query2);
                NativeWebFragment webView2 = (NativeWebFragment) this.mTabContents.get(this.mTabHost.getCurrentTab());
                webView2.loadURL(url2);
                return;
            case 105:
                hideKeyboard();
                String query3 = userParam.getString(SearchIntents.EXTRA_QUERY);
                String url3 = NativeSettings.searchCatalogUrl(query3);
                NativeWebFragment webView3 = (NativeWebFragment) this.mTabContents.get(this.mTabHost.getCurrentTab());
                webView3.loadURL(url3);
                return;
            default:
                return;
        }
        SessionManager sm = SessionManager.getInstance();
        if (sm.getIsLoggedIn()) {
            getSupportActionBar().show();
            if (sm != null && this.mRobuxBalanceTextView != null) {
                this.mRobuxBalanceTextView.setText("" + Utils.formatRobuxBalance(sm.getRobuxBalance()));
            }
        }
    }

    private void onFacebookConnectionUpdate() {
        Fragment frag = getFragmentManager().findFragmentByTag(FragmentSettings.FRAGMENT_TAG);
        if (frag != null) {
            ((FragmentSettings) frag).updateFacebookButton();
        }
    }

    private void onFacebookConnectionUpdateStart(String message) {
        Fragment frag = getFragmentManager().findFragmentByTag(FragmentSettings.FRAGMENT_TAG);
        if (frag != null) {
            ((FragmentSettings) frag).showSpinner(message);
        }
    }

    private void onFacebookConnectionUpdateStop() {
        Fragment frag = getFragmentManager().findFragmentByTag(FragmentSettings.FRAGMENT_TAG);
        if (frag != null) {
            ((FragmentSettings) frag).closeSpinner();
        }
    }

    private void fireButtonClick(String buttonName) {
        String cstm = getCurrentTabName();
        RbxAnalytics.fireButtonClick(ctx, buttonName, cstm);
    }

    private String getCurrentTabName() {
        int currentTab = this.mTabHost.getCurrentTab();
        boolean isPhone = NativeSettings.isPhone();
        String cstm = "";
        switch (currentTab) {
            case 0:
                cstm = "tabHome";
                break;
            case 1:
                cstm = "tabGames";
                break;
            case 2:
                if (isPhone) {
                    cstm = "tabFriends";
                } else {
                    cstm = "tabCatalog";
                }
                break;
            case 3:
                if (isPhone) {
                    cstm = "tabMessages";
                } else {
                    cstm = "tabFriends";
                }
                break;
            case 4:
                if (isPhone) {
                    cstm = "tabMore";
                } else {
                    cstm = "tabMessages";
                }
                break;
            case 5:
                cstm = "tabMore";
                break;
        }
        if (cstm.equals("tabMore") && !latestMorePage.isEmpty()) {
            String cstm2 = latestMorePage;
            return cstm2;
        }
        return cstm;
    }

    public ArrayList<Fragment> getTabContents() {
        return this.mTabContents;
    }

    private void setToolbarIcon(int res) {
        Drawable logo = getResources().getDrawable(res);
        this.mToolbar.setLogo(logo);
        for (int i = 0; i < this.mToolbar.getChildCount(); i++) {
            View child = this.mToolbar.getChildAt(i);
            if (child != null && child.getClass() == ImageView.class) {
                ImageView iv2 = (ImageView) child;
                if (iv2.getDrawable() == logo) {
                    int padding = (int) (5.0f * getResources().getDisplayMetrics().density);
                    iv2.setPadding(0, padding, 0, padding);
                    return;
                }
            }
        }
    }

    private void setToolbarTitleTextColor(int color) {
        for (int i = 0; i < this.mToolbar.getChildCount(); i++) {
            View child = this.mToolbar.getChildAt(i);
            if (child != null && child.getClass() == TextView.class) {
                TextView tv = (TextView) child;
                tv.setTextColor(color);
            }
        }
    }
}
