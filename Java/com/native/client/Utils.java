package com.native.client;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.drive.DriveFile;
import com.native.client.managers.SessionManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static final String CRASH_GUARD = "crash_guard";
    public static final String CRASH_GUARD_CHANNEL = "MTBF_CRASH_GUARD_3";
    public static final String CRASH_GUARD_OK = "crash_guard_ok";
    private static final String TAG = "native.utils";
    public static DisplayMetrics mDeviceDisplayMetrics;
    private static AlertDialog mExclusiveDialog = null;
    private static int mExclusiveDialogContext = 0;
    private static RateMeMaybe mRateMeMaybe = null;

    public static int getDeviceTotalMegabytes() throws Throwable {
        RandomAccessFile reader = null;
        String s = null;
        try {
            RandomAccessFile reader2 = new RandomAccessFile("/proc/meminfo", "r");
            try {
                s = reader2.readLine();
                try {
                    reader2.close();
                } catch (IOException e) {
                }
            } catch (IOException e2) {
                reader = reader2;
                try {
                    reader.close();
                } catch (IOException e3) {
                }
            } catch (Throwable th) {
                th = th;
                reader = reader2;
                try {
                    reader.close();
                } catch (IOException e4) {
                }
                throw th;
            }
        } catch (IOException e5) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (s == null) {
            return 0;
        }
        String[] tokens = s.split("\\s+");
        if (tokens.length < 2) {
            return 0;
        }
        long mb = 0;
        try {
            long kb = Long.parseLong(tokens[1]);
            mb = kb / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        } catch (NumberFormatException e6) {
        }
        return (int) mb;
    }

    public static boolean getDeviceHasNEON() {
        List<String> lines = readTextFile("/proc/cpuinfo");
        for (String line : lines) {
            if (line.contains("neon")) {
                return true;
            }
        }
        new InfluxBuilderV2("NeonNotFound").addField("cpuinfo", lines.toString()).fireReport();
        return false;
    }

    public static Point getScreenSize(Context c) {
        WindowManager wm = (WindowManager) c.getSystemService("window");
        Display display = wm.getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return size;
    }

    public static Point getScreenDpi(Context c) {
        DisplayMetrics metrics = c.getResources().getDisplayMetrics();
        Point dpi = new Point();
        dpi.x = (int) metrics.xdpi;
        dpi.y = (int) metrics.ydpi;
        return dpi;
    }

    public static Point getScreenDpSize(Context c) {
        DisplayMetrics metrics = c.getResources().getDisplayMetrics();
        Point dp = new Point();
        dp.x = (int) (metrics.widthPixels / metrics.density);
        dp.y = (int) (metrics.heightPixels / metrics.density);
        return dp;
    }

    public static String getDeviceName() {
        String name;
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer)) {
            name = model;
        } else {
            name = manufacturer + " " + model;
        }
        char capital = Character.toUpperCase(name.charAt(0));
        return capital + name.substring(1, name.length());
    }

    public static String getWebkitVersion(Context c) {
        String userAgent = new WebView(c).getSettings().getUserAgentString();
        String[] tokens = userAgent.split("\\s+");
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].startsWith("AppleWebKit")) {
                return tokens[i];
            }
        }
        return "AppleWebKit/Unknown";
    }

    public static boolean isDevicePhone(Context c) {
        return new WebView(c).getSettings().getUserAgentString().contains("Mobile");
    }

    public static void createDirectory(File path) {
        path.mkdirs();
    }

    public static void writeToFile(File path, String data) {
        BufferedWriter writer = null;
        try {
            try {
                BufferedWriter writer2 = new BufferedWriter(new FileWriter(path));
                try {
                    writer2.write(data);
                    if (writer2 != null) {
                        try {
                            writer2.close();
                        } catch (IOException e) {
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    writer = writer2;
                    Log.e("Exception", "File write failed: " + e.toString());
                    if (writer != null) {
                        try {
                            writer.close();
                        } catch (IOException e3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    writer = writer2;
                    if (writer != null) {
                        try {
                            writer.close();
                        } catch (IOException e4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static List<String> readTextFile(String path) {
        List<String> strings = new ArrayList<>();
        File file = new File(path);
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                try {
                    strings.add(scanner.nextLine());
                } catch (Throwable th) {
                    scanner.close();
                    throw th;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
        }
        return strings;
    }

    static boolean checkForRawResource(Context context, String name) {
        int id = context.getResources().getIdentifier(name, "raw", context.getPackageName());
        return id != 0;
    }

    static JSONObject loadJson(Context context, int res) throws IOException {
        InputStream is = context.getResources().openRawResource(res);
        Writer writer = new StringWriter();
        char[] buffer = new char[1024];
        try {
            try {
                Reader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                while (true) {
                    int n = reader.read(buffer);
                    if (n == -1) {
                        break;
                    }
                    writer.write(buffer, 0, n);
                }
                String jsonString = writer.toString();
                JSONObject json = new JSONObject(jsonString);
                try {
                    is.close();
                } catch (IOException e) {
                }
                return json;
            } catch (Throwable th) {
                try {
                    is.close();
                } catch (IOException e2) {
                }
                throw th;
            }
        } catch (IOException e3) {
            Log.e(TAG, "IOException loading JSON.");
            throw new IOException("IOException loading JSON resource # " + res);
        } catch (JSONException e4) {
            Log.e(TAG, "Cannot parse JSON.");
            throw new IOException("Cannot parse JSON resource # " + res);
        }
    }

    public static void killBackgroundProcesses(Context c) {
        String packageName = c.getPackageName();
        ActivityManager activityManager = (ActivityManager) c.getSystemService("activity");
        activityManager.killBackgroundProcesses(packageName);
    }

    public static String format(String format, Object... args) {
        return String.format(Locale.ROOT, format, args);
    }

    public static boolean isNetworkConnected() {
        Context context = NativeApplication.getInstance();
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
        return cm.getActiveNetworkInfo() != null && cm.getActiveNetworkInfo().isConnected();
    }

    private static void setExclusiveDialog(AlertDialog alertDialog) {
        Context context = NativeApplication.getInstance().getCurrentActivity();
        if (context != null) {
            mExclusiveDialog = alertDialog;
            mExclusiveDialogContext = System.identityHashCode(context);
            mExclusiveDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.native.client.Utils.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface arg0) {
                    AlertDialog unused = Utils.mExclusiveDialog = null;
                    int unused2 = Utils.mExclusiveDialogContext = 0;
                }
            });
        }
    }

    public static AlertDialog alert(int stringResource) {
        Context context = NativeApplication.getInstance().getCurrentActivity();
        if (context == null) {
            return alert("Critical error! For safety, please restart this app.");
        }
        String s = context.getResources().getString(stringResource);
        return alert(s);
    }

    protected static AlertDialog alert(String s) {
        Context context = NativeApplication.getInstance().getCurrentActivity();
        TextView t = new TextView(context);
        t.setText(s);
        t.setTextAppearance(context, android.R.style.TextAppearance.DeviceDefault.Large);
        t.setTextSize(20.0f);
        t.setEllipsize(null);
        AlertDialog alertDialog = new AlertDialog.Builder(context).create();
        alertDialog.setView(t, 150, 100, 150, 100);
        alertDialog.setCanceledOnTouchOutside(true);
        try {
            alertDialog.show();
        } catch (WindowManager.BadTokenException e) {
        }
        return alertDialog;
    }

    protected static AlertDialog alertFormatted(int stringResource, Object... args) {
        Context context = NativeApplication.getInstance().getCurrentActivity();
        String format = context.getResources().getString(stringResource);
        String s = String.format(Locale.ROOT, format, args);
        return alert(s);
    }

    public static synchronized AlertDialog alertExclusively(int stringResource) {
        AlertDialog alertDialog;
        if (mExclusiveDialog == null) {
            setExclusiveDialog(alert(stringResource));
            alertDialog = mExclusiveDialog;
        } else {
            alertDialog = null;
        }
        return alertDialog;
    }

    public static synchronized AlertDialog alertExclusively(String s) {
        AlertDialog alertDialog;
        if (mExclusiveDialog == null) {
            setExclusiveDialog(alert(s));
            alertDialog = mExclusiveDialog;
        } else {
            alertDialog = null;
        }
        return alertDialog;
    }

    public static synchronized AlertDialog alertExclusivelyFormatted(int stringResource, Object... args) {
        AlertDialog alertDialog;
        if (mExclusiveDialog == null) {
            setExclusiveDialog(alertFormatted(stringResource, args));
            alertDialog = mExclusiveDialog;
        } else {
            alertDialog = null;
        }
        return alertDialog;
    }

    public static synchronized AlertDialog alertUnexpectedError(String err) {
        sendAnalytics("UnexpectedError", err);
        return alertFormatted(R.string.UnexpectedError, err);
    }

    public static synchronized void sendUnexpectedError(String err) {
        sendAnalytics("UnexpectedErrorSilent", err);
    }

    public static boolean alertIfNetworkNotConnected() {
        boolean isNotConnected = !isNetworkConnected();
        if (isNotConnected) {
            alertExclusively(R.string.ConnectionError);
        }
        return isNotConnected;
    }

    public static void sendAnalytics(String category, String action) {
        if (AndroidAppSettings.EnableGoogleAnalyticsChange()) {
            sendAnalytics(category, action, null, null);
            return;
        }
        NativeApplication app = NativeApplication.getInstance();
        if (app.isGooglePlayServicesAvailable()) {
            Tracker t = app.getAndroidTracker();
            t.send(new HitBuilders.EventBuilder().setCategory(category).setAction(action).build());
            Log.i(TAG, format("sendAnalytics: %s %s", category, action));
        }
    }

    public static void sendAnalytics(String category, String action, String label) {
        sendAnalytics(category, action, label, null);
    }

    public static void sendAnalytics(String category, String action, Long value) {
        sendAnalytics(category, action, null, value);
    }

    public static void sendAnalytics(String category, String action, String label, Long value) {
        if ((category != null && !category.isEmpty()) || (action != null && !action.isEmpty())) {
            NativeApplication app = NativeApplication.getInstance();
            if (app.isGooglePlayServicesAvailable()) {
                Tracker t = app.getAndroidTracker();
                HitBuilders.EventBuilder action2 = new HitBuilders.EventBuilder().setCategory(category).setAction(action);
                if (label != null && !label.isEmpty()) {
                    action2.setLabel(label);
                } else {
                    label = "NO_LABEL";
                }
                if (value != null) {
                    action2.setValue(value.longValue());
                } else {
                    value = 0L;
                }
                t.send(action2.build());
                Log.i(TAG, format("sendAnalytics: %s %s %s %s", category, action, label, value.toString()));
            }
        }
    }

    public static void sendTiming(String category, String action, long milliseconds) {
        NativeApplication app = NativeApplication.getInstance();
        if (app.isGooglePlayServicesAvailable()) {
            Tracker t = app.getAndroidTracker();
            HitBuilders.EventBuilder action2 = new HitBuilders.EventBuilder().setCategory(category).setAction(action);
            action2.setValue(milliseconds / 1000);
            t.send(action2.build());
            Log.i(TAG, format("sendTiming: %s %s %d", category, action, Long.valueOf(milliseconds / 1000)));
        }
    }

    public static void sendAnalyticsScreen(String category) {
        NativeApplication app = NativeApplication.getInstance();
        if (app.isGooglePlayServicesAvailable()) {
            Tracker t = app.getAndroidTracker();
            t.setScreenName(category);
            t.send(new HitBuilders.EventBuilder().setCategory(category).setAction("ScreenView").build());
        }
    }

    public static void onRateMeMaybe(Activity a2) {
        if (mRateMeMaybe == null) {
            RateMeMaybe.resetData(a2);
            mRateMeMaybe = new RateMeMaybe(a2);
        }
        mRateMeMaybe.setPromptMinimums(10, 1, 10, 2);
        mRateMeMaybe.setHandleCancelAsNeutral(false);
        String rateMeDialogTitle = a2.getResources().getString(R.string.RateMeDialogTitle);
        String rateMeDialogMessage = a2.getResources().getString(R.string.RateMeDialogMessage);
        String rateMeRateIt = a2.getResources().getString(R.string.RateMeRateIt);
        String rateMeNotNow = a2.getResources().getString(R.string.RateMeNotNow);
        String rateMeNever = a2.getResources().getString(R.string.RateMeNever);
        mRateMeMaybe.setDialogTitle(rateMeDialogTitle);
        mRateMeMaybe.setDialogMessage(rateMeDialogMessage);
        mRateMeMaybe.setPositiveBtn(rateMeRateIt);
        mRateMeMaybe.setNeutralBtn(rateMeNotNow);
        mRateMeMaybe.setNegativeBtn(rateMeNever);
        mRateMeMaybe.run();
    }

    public static void chmod(String path, int mode) {
        try {
            File f = new File(path);
            Method setPermissions = Class.forName("android.os.FileUtils").getMethod("setPermissions", String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            setPermissions.invoke(null, f.getAbsolutePath(), Integer.valueOf(mode), -1, -1);
        } catch (Exception e) {
            Log.e(TAG, "chmod: " + e.getLocalizedMessage());
        }
    }

    public static void makeTextViewHtml(final Activity a2, TextView tv, String s) {
        Spanned html = Html.fromHtml(s);
        tv.setText(html);
        tv.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = tv.getText();
        if (text instanceof Spannable) {
            Spannable sp = (Spannable) text;
            URLSpan[] urls = (URLSpan[]) sp.getSpans(0, text.length(), URLSpan.class);
            SpannableStringBuilder style = new SpannableStringBuilder(text);
            style.clearSpans();
            for (final URLSpan url : urls) {
                ClickableSpan click = new ClickableSpan() { // from class: com.native.client.Utils.2
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View widget) {
                        try {
                            Intent i = new Intent("android.intent.action.MAIN");
                            i.setComponent(ComponentName.unflattenFromString("com.android.chrome/com.android.chrome.Main"));
                            i.addCategory("android.intent.category.LAUNCHER");
                            i.setData(Uri.parse(url.getURL()));
                            a2.startActivity(i);
                        } catch (ActivityNotFoundException e) {
                            Intent i2 = new Intent("android.intent.action.VIEW", Uri.parse(url.getURL()));
                            i2.addFlags(DriveFile.MODE_READ_ONLY);
                            a2.startActivity(i2);
                        }
                    }
                };
                style.setSpan(click, sp.getSpanStart(url), sp.getSpanEnd(url), 33);
            }
            tv.setText(style);
        }
    }

    public static void doCrashGuardCheck(boolean alertIfCrashed) {
        Context context = NativeApplication.getInstance();
        boolean wasOk = false;
        try {
            context.openFileInput(CRASH_GUARD_OK).close();
            wasOk = true;
        } catch (Exception e) {
        }
        try {
            FileInputStream fis = context.openFileInput(CRASH_GUARD);
            byte[] buffer = new byte[256];
            int nRead = fis.read(buffer);
            char[] chars = new char[nRead];
            for (int i = 0; i < nRead; i++) {
                chars[i] = (char) buffer[i];
            }
            String str = String.copyValueOf(chars);
            if (!wasOk) {
                Log.e(TAG, "*** Found Crash Guard: " + str);
            }
            long milliseconds = Long.parseLong(str);
            long bucket = milliseconds / 1000;
            if (bucket > 0) {
                bucket = (long) Math.pow(2.0d, (long) Math.log(bucket));
            }
            if (wasOk) {
                sendTiming(CRASH_GUARD_CHANNEL, "TimeTeardownOk", milliseconds);
                sendTiming(CRASH_GUARD_CHANNEL, "TimeTeardownOk_" + bucket, milliseconds);
            } else {
                sendTiming(CRASH_GUARD_CHANNEL, "CrashFound", milliseconds);
                sendTiming(CRASH_GUARD_CHANNEL, "CrashFound_" + bucket, milliseconds);
            }
            sendTiming(CRASH_GUARD_CHANNEL, "Time", milliseconds);
            fis.close();
        } catch (FileNotFoundException e2) {
        } catch (Exception e3) {
            sendAnalytics(CRASH_GUARD_CHANNEL, "CrashFoundTimeReadFailure");
        }
        context.deleteFile(CRASH_GUARD);
        context.deleteFile(CRASH_GUARD_OK);
    }

    public static String formatRobuxBalance(int bal) {
        char mod;
        String balString;
        if (bal < 1000) {
            return "" + bal;
        }
        if (bal < 1000000) {
            mod = 'K';
            int rem = bal % 1000;
            String balString2 = "" + (bal - rem);
            balString = balString2.replace("000", "");
        } else {
            mod = 'M';
            int rem2 = bal % 1000000;
            String balString3 = "" + (bal - rem2);
            balString = balString3.replace("000000", "");
        }
        return "" + balString + mod + (mod == 'a' ? "" : "+");
    }

    public static DisplayMetrics getDeviceDisplayMetrics() {
        if (mDeviceDisplayMetrics == null) {
            DisplayMetrics displayMetrics = SessionManager.mCurrentActivity.getResources().getDisplayMetrics();
            mDeviceDisplayMetrics = displayMetrics;
            return displayMetrics;
        }
        return mDeviceDisplayMetrics;
    }

    public static int getCurrentActivityId(Activity a2) {
        return a2.findViewById(android.R.id.content).getId();
    }

    public static float dpToPixel(int pixel) {
        return pixel * getDeviceDisplayMetrics().density;
    }

    public static float dpToPixel(float pixel) {
        return getDeviceDisplayMetrics().density * pixel;
    }

    public static float pixelToDp(float dp) {
        return dp / getDeviceDisplayMetrics().density;
    }

    public static float pixelToDp(int dp) {
        return dp / getDeviceDisplayMetrics().density;
    }

    public static void showKeyboard(final View viewRef, final EditText editRef) {
        if (viewRef != null && editRef != null) {
            Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
            mUIThreadHandler.post(new Runnable() { // from class: com.native.client.Utils.3
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager imm = (InputMethodManager) viewRef.getContext().getSystemService("input_method");
                    imm.showSoftInput(editRef, 1);
                }
            });
        } else if (viewRef != null && editRef == null) {
            showKeyboard(viewRef);
        }
    }

    public static void showKeyboard(final View viewRef) {
        if (viewRef != null) {
            Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
            mUIThreadHandler.post(new Runnable() { // from class: com.native.client.Utils.4
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager imm = (InputMethodManager) viewRef.getContext().getSystemService("input_method");
                    imm.showSoftInput(viewRef, 1);
                }
            });
        }
    }

    public static void hideKeyboard(final View viewRef, EditText editRef) {
        if (viewRef != null && editRef != null) {
            Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
            mUIThreadHandler.post(new Runnable() { // from class: com.native.client.Utils.5
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager imm = (InputMethodManager) viewRef.getContext().getSystemService("input_method");
                    imm.hideSoftInputFromWindow(viewRef.getWindowToken(), 0);
                }
            });
        } else if (viewRef != null && editRef == null) {
            hideKeyboard(viewRef);
        }
    }

    public static void hideKeyboard(final View viewRef) {
        if (viewRef != null) {
            Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
            mUIThreadHandler.post(new Runnable() { // from class: com.native.client.Utils.6
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager imm = (InputMethodManager) viewRef.getContext().getSystemService("input_method");
                    imm.hideSoftInputFromWindow(viewRef.getWindowToken(), 0);
                }
            });
        }
    }

    public static String sanitizeEmailAddress(String email) {
        if (email == null) {
            return "";
        }
        int pos = email.indexOf("@");
        StringBuilder newEm = new StringBuilder();
        if (pos != -1) {
            String sub = email.substring(0, pos);
            for (int i = 0; i < sub.length(); i++) {
                newEm.append("*");
            }
            newEm.append(email.substring(pos, email.length()));
        }
        return newEm.toString();
    }

    public static void DoProtocolRegistrationCheck(Intent incomingIntent, ProtocolLaunchCheckHandler handler) {
        Log.i(TAG, "in DoProtocolRegistrationCheck");
        if (handler == null) {
            Log.e(TAG, "Can't run ProtocolRegistrationCheck without a ProtocolCheckHandler!");
            return;
        }
        if (incomingIntent == null) {
            Log.e(TAG, "Launching Web View Activity without Intent.");
            return;
        }
        if (incomingIntent.getAction() == "android.intent.action.VIEW") {
            RbxAnalytics.fireAppLaunch("protocolLaunch");
            String str = incomingIntent.getDataString();
            String placeID = str.replace("nativemobile://", "").replace("placeID=", "");
            Log.i(TAG, "Launching from Protocol, Place ID: " + placeID);
            if (str.matches("nativemobile://\\??(placeID=)?(\\d+)")) {
                handler.onParseFinished(placeID);
                return;
            }
            return;
        }
        handler.onParseFinished("");
    }

    public static String stripSubDomain(String domain) {
        return domain.replace("m.", "").replace("www.", "").replace("api.", "").replace("web.", "");
    }

    public static int[] getNumberAndLengthOfAuthCookies() {
        int[] output = new int[2];
        String cookie = CookieManager.getInstance().getCookie(NativeSettings.baseUrl());
        if (cookie != null) {
            int lastIndex = 0;
            while (lastIndex != -1) {
                lastIndex = cookie.indexOf(".ROBLOSECURITY", lastIndex);
                if (lastIndex != -1) {
                    output[0] = output[0] + 1;
                    lastIndex += ".ROBLOSECURITY".length();
                }
            }
            if (output[0] > 0) {
                int start = cookie.indexOf(".ROBLOSECURITY", 0);
                int length = cookie.indexOf(";", ".ROBLOSECURITY".length() + start);
                if (length != -1) {
                    output[1] = length;
                } else {
                    output[1] = cookie.length() - start;
                }
            }
        }
        return output;
    }
}
