package com.native.client;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.common.Scopes;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ActivityOfflineDemo extends Activity {
    public static final String KEY_AVATAR_PRESET = "avatar_preset";
    public static final String KEY_DIAGNOSTICS = "diagnostics_enabled";
    public static final String KEY_PLAYER_NAME = "player_name";
    private static final long MAX_RBXM_BYTES = 67108864;
    public static final String PREFERENCES_NAME = "offline_local_profile";
    private static final int REQUEST_PICK_RBXL = 4316;
    private static final int REQUEST_PICK_RBXM = 4315;
    private String currentPage = "home";
    private LinearLayout page;
    private static final String[] AVATAR_NAMES = {"أزرق كلاسيكي", "أحمر", "أخضر", "بنفسجي"};
    private static final int BACKGROUND = Color.rgb(22, 26, 34);
    private static final int PANEL = Color.rgb(34, 40, 51);
    private static final int ACCENT = Color.rgb(225, 45, 44);
    private static final int TEXT = Color.rgb(245, 246, 248);
    private static final int MUTED = Color.rgb(183, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 201);

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharedPreferences preferences() {
        return getSharedPreferences(PREFERENCES_NAME, 0);
    }

    private void beginScreen(String pageName) {
        this.currentPage = pageName;
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);
        this.page = new LinearLayout(this);
        this.page.setOrientation(1);
        this.page.setPadding(dp(22), dp(20), dp(22), dp(24));
        scroll.addView(this.page, new FrameLayout.LayoutParams(-1, -2));
        setContentView(scroll);
    }

    private void addText(String value, int size, int color, boolean bold) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);
        text.setGravity(5);
        if (bold) {
            text.setTypeface(null, 1);
        }
        text.setPadding(0, dp(6), 0, dp(6));
        this.page.addView(text, new LinearLayout.LayoutParams(-1, -2));
    }

    private void addButton(String label, boolean primary, View.OnClickListener listener) {
        TextView button = new TextView(this);
        button.setText(label);
        button.setTextColor(TEXT);
        button.setTextSize(17.0f);
        button.setGravity(17);
        button.setTypeface(null, 1);
        button.setPadding(dp(14), dp(14), dp(14), dp(14));
        GradientDrawable background = new GradientDrawable();
        background.setColor(primary ? ACCENT : PANEL);
        background.setCornerRadius(dp(10));
        button.setBackgroundDrawable(background);
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(9);
        this.page.addView(button, params);
    }

    private void addCard(View child) {
        GradientDrawable background = new GradientDrawable();
        background.setColor(PANEL);
        background.setCornerRadius(dp(10));
        child.setBackgroundDrawable(background);
        child.setPadding(dp(14), dp(12), dp(14), dp(12));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(8);
        this.page.addView(child, params);
    }

    private int dp(int value) {
        return (int) ((value * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private String playerName() {
        String name = preferences().getString(KEY_PLAYER_NAME, "Player");
        return (name == null || name.trim().length() == 0) ? "Player" : name.trim();
    }

    private int avatarPreset() {
        int preset = preferences().getInt(KEY_AVATAR_PRESET, 0);
        if (preset < 0 || preset >= AVATAR_NAMES.length) {
            return 0;
        }
        return preset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHome() {
        beginScreen("home");
        addText("NATIVE", 30, ACCENT, true);
        addText("ساحة محلية", 22, TEXT, true);
        addText("اللعب والملف محفوظان على هذا الجهاز فقط. لا يوجد تسجيل دخول أو إنشاء حساب Native.", 15, MUTED, false);
        TextView profileCard = new TextView(this);
        profileCard.setText("اللاعب المحلي: " + playerName() + "\nالمظهر: " + AVATAR_NAMES[avatarPreset()]);
        profileCard.setTextColor(TEXT);
        profileCard.setTextSize(16.0f);
        profileCard.setGravity(5);
        addCard(profileCard);
        addButton("تشغيل الساحة المحلية", true, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                if (ActivityOfflineDemo.this.preferences().getBoolean(ActivityOfflineDemo.KEY_DIAGNOSTICS, false)) {
                    OfflineSampleLauncher.launchWithDiagnostics(ActivityOfflineDemo.this);
                } else {
                    OfflineSampleLauncher.launch(ActivityOfflineDemo.this);
                }
            }
        });
        addButton("تشغيل مع التشخيص", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                OfflineSampleLauncher.launchWithDiagnostics(ActivityOfflineDemo.this);
            }
        });
        addButton("اختيار نموذج محلي \u200e.rbxm واللعب به", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.openRbxmPicker();
            }
        });
        addButton("اختيار مكان كامل محلي \u200e.rbxl", true, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.openRbxlPicker();
            }
        });
        addButton("تشغيل نموذج الكوارث المضمّن مع التشخيص", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                OfflineSampleLauncher.launchBundledConvertedModel(ActivityOfflineDemo.this);
            }
        });
        addButton("ملف اللاعب وتغيير الشخصية", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.showProfile();
            }
        });
        addButton("الإعدادات المحلية", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.showSettings();
            }
        });
        addButton("سجل التشغيل", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.startActivity(new Intent(ActivityOfflineDemo.this, (Class<?>) ActivityDiagnostics.class));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showProfile() {
        beginScreen(Scopes.PROFILE);
        addText("ملف لاعب محلي", 25, TEXT, true);
        addText("هذا الاسم والمظهر محليان ولا ينشئان حسابًا ولا يطلبان بيانات Native.", 15, MUTED, false);
        addText("اسم اللاعب", 16, TEXT, true);
        final EditText nameField = new EditText(this);
        nameField.setSingleLine(true);
        nameField.setTextColor(TEXT);
        nameField.setHintTextColor(MUTED);
        nameField.setHint("اكتب اسمًا محليًا");
        nameField.setText(playerName());
        nameField.setInputType(16385);
        nameField.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
        addCard(nameField);
        addText("اختيار الشخصية", 16, TEXT, true);
        final Spinner avatarSpinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, AVATAR_NAMES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        avatarSpinner.setAdapter((SpinnerAdapter) adapter);
        avatarSpinner.setSelection(avatarPreset());
        addCard(avatarSpinner);
        addButton("حفظ الملف المحلي", true, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String name = nameField.getText().toString().trim();
                if (name.length() == 0) {
                    name = "Player";
                }
                int preset = avatarSpinner.getSelectedItemPosition();
                ActivityOfflineDemo.this.preferences().edit().putString(ActivityOfflineDemo.KEY_PLAYER_NAME, name).putInt(ActivityOfflineDemo.KEY_AVATAR_PRESET, preset).apply();
                Toast.makeText(ActivityOfflineDemo.this, "تم حفظ الملف على هذا الجهاز", 0).show();
                ActivityOfflineDemo.this.showHome();
            }
        });
        addButton("رجوع", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.showHome();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSettings() {
        beginScreen("settings");
        addText("الإعدادات المحلية", 25, TEXT, true);
        addText("هذه النسخة لا تتصل بخوادم Native. تبقى إعدادات اللعب في ملفات اللعبة على الجهاز.", 15, MUTED, false);
        LinearLayout diagnosticRow = new LinearLayout(this);
        diagnosticRow.setOrientation(0);
        diagnosticRow.setGravity(16);
        TextView diagnosticLabel = new TextView(this);
        diagnosticLabel.setText("تفعيل التشخيص عند تشغيل الساحة");
        diagnosticLabel.setTextColor(TEXT);
        diagnosticLabel.setTextSize(15.0f);
        diagnosticLabel.setGravity(21);
        diagnosticRow.addView(diagnosticLabel, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Switch diagnosticSwitch = new Switch(this);
        diagnosticSwitch.setChecked(preferences().getBoolean(KEY_DIAGNOSTICS, false));
        diagnosticRow.addView(diagnosticSwitch, new LinearLayout.LayoutParams(-2, -2));
        addCard(diagnosticRow);
        diagnosticSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.native.client.ActivityOfflineDemo.11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton button, boolean checked) {
                ActivityOfflineDemo.this.preferences().edit().putBoolean(ActivityOfflineDemo.KEY_DIAGNOSTICS, checked).apply();
            }
        });
        addText("إعدادات اللعب داخل الساحة", 18, TEXT, true);
        addText("من زر القائمة أعلى الشاشة افتح Settings لتغيير الرسومات والصوت والكاميرا والتحكم. لوحة الإعدادات المحلية محمّلة من ملفات الحزمة.", 15, MUTED, false);
        addButton("فتح سجل التشغيل", false, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.startActivity(new Intent(ActivityOfflineDemo.this, (Class<?>) ActivityDiagnostics.class));
            }
        });
        addButton("رجوع", true, new View.OnClickListener() { // from class: com.native.client.ActivityOfflineDemo.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityOfflineDemo.this.showHome();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openRbxmPicker() {
        Intent picker = new Intent(Build.VERSION.SDK_INT >= 19 ? "android.intent.action.OPEN_DOCUMENT" : "android.intent.action.GET_CONTENT");
        picker.addCategory("android.intent.category.OPENABLE");
        picker.setType("*/*");
        picker.addFlags(1);
        try {
            startActivityForResult(Intent.createChooser(picker, "اختر ملف نموذج \u200e.rbxm"), REQUEST_PICK_RBXM);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "لا يوجد منتقي ملفات متاح على هذا الجهاز.", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openRbxlPicker() {
        Intent picker = new Intent(Build.VERSION.SDK_INT >= 19 ? "android.intent.action.OPEN_DOCUMENT" : "android.intent.action.GET_CONTENT");
        picker.addCategory("android.intent.category.OPENABLE");
        picker.setType("*/*");
        picker.addFlags(1);
        try {
            startActivityForResult(Intent.createChooser(picker, "اختر مكانًا كاملًا \u200e.rbxl أو \u200e.rbxlx"), REQUEST_PICK_RBXL);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "لا يوجد منتقي ملفات متاح على هذا الجهاز.", 1).show();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PICK_RBXL) {
            if (resultCode != -1 || data == null || data.getData() == null) {
                return;
            }
            copySelectedPlace(data.getData());
            return;
        }
        if (requestCode != REQUEST_PICK_RBXM || resultCode != -1 || data == null || data.getData() == null) {
            return;
        }
        Uri source = data.getData();
        String displayName = getDocumentName(source);
        if (displayName == null || !displayName.toLowerCase(Locale.US).endsWith(".rbxm")) {
            Toast.makeText(this, "اختر ملف نموذج بامتداد \u200e.rbxm.", 1).show();
            return;
        }
        File destination = new File(getFilesDir(), "offline-selected-model.rbxm");
        File temporary = new File(getFilesDir(), "offline-selected-model.tmp");
        InputStream input = null;
        FileOutputStream output = null;
        long total = 0;
        try {
            try {
                input = getContentResolver().openInputStream(source);
                if (input == null) {
                    throw new IOException("The selected model could not be opened");
                }
                FileOutputStream output2 = new FileOutputStream(temporary, false);
                try {
                    byte[] buffer = new byte[8192];
                    while (true) {
                        int count = input.read(buffer);
                        if (count == -1) {
                            if (total == 0) {
                                throw new IOException("The selected model is empty");
                            }
                            output2.flush();
                            output2.getFD().sync();
                            output2.close();
                            FileOutputStream output3 = null;
                            input.close();
                            InputStream input2 = null;
                            if (destination.exists() && !destination.delete()) {
                                throw new IOException("Could not replace the previous local model");
                            }
                            if (!temporary.renameTo(destination)) {
                                throw new IOException("Could not save the selected local model");
                            }
                            Toast.makeText(this, "تم اختيار النموذج: " + displayName, 0).show();
                            OfflineSampleLauncher.launchWithModel(this, destination);
                            if (0 != 0) {
                                try {
                                    input2.close();
                                } catch (IOException e) {
                                }
                            }
                            if (0 != 0) {
                                try {
                                    output3.close();
                                    return;
                                } catch (IOException e2) {
                                    return;
                                }
                            }
                            return;
                        }
                        total += (long) count;
                        if (total > MAX_RBXM_BYTES) {
                            throw new IOException("The selected model exceeds the 64 MB limit");
                        }
                        output2.write(buffer, 0, count);
                    }
                } catch (IOException e3) {
                    output = output2;
                    temporary.delete();
                    Toast.makeText(this, "تعذّرت قراءة النموذج. الحد الأقصى للحجم 64 ميغابايت.", 1).show();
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
        }
    }

    private void copySelectedPlace(Uri source) throws Throwable {
        String extension;
        String displayName = getDocumentName(source);
        if (displayName == null) {
            Toast.makeText(this, "تعذّر قراءة اسم الملف المحدد.", 1).show();
            return;
        }
        String lowerName = displayName.toLowerCase(Locale.US);
        if (lowerName.endsWith(".rbxlx")) {
            extension = ".rbxlx";
        } else {
            extension = lowerName.endsWith(".rbxl") ? ".rbxl" : null;
        }
        if (extension == null) {
            Toast.makeText(this, "اختر مكانًا كاملًا بامتداد \u200e.rbxl أو \u200e.rbxlx.", 1).show();
            return;
        }
        File destination = new File(getFilesDir(), "offline-selected-place" + extension);
        File temporary = new File(getFilesDir(), "offline-selected-place.tmp");
        InputStream input = null;
        FileOutputStream output = null;
        long total = 0;
        try {
            try {
                input = getContentResolver().openInputStream(source);
                if (input == null) {
                    throw new IOException("The selected place could not be opened");
                }
                FileOutputStream output2 = new FileOutputStream(temporary, false);
                try {
                    byte[] buffer = new byte[8192];
                    while (true) {
                        int count = input.read(buffer);
                        if (count == -1) {
                            if (total == 0) {
                                throw new IOException("The selected place is empty");
                            }
                            output2.flush();
                            output2.getFD().sync();
                            output2.close();
                            FileOutputStream output3 = null;
                            input.close();
                            InputStream input2 = null;
                            if (destination.exists() && !destination.delete()) {
                                throw new IOException("Could not replace the previous local place");
                            }
                            if (!temporary.renameTo(destination)) {
                                throw new IOException("Could not save the selected local place");
                            }
                            StartupDiagnostics.beginSession(this, "اختار المستخدم تحميل مكان RBXL محلي كامل");
                            StartupDiagnostics.record("LOCAL_PLACE_SELECTED", "name=" + displayName + ", bytes=" + total + ", path=" + destination.getAbsolutePath());
                            Toast.makeText(this, "تم اختيار المكان: " + displayName, 0).show();
                            OfflineSampleLauncher.launchWithPlace(this, destination, preferences().getBoolean(KEY_DIAGNOSTICS, false));
                            if (0 != 0) {
                                try {
                                    input2.close();
                                } catch (IOException e) {
                                }
                            }
                            if (0 != 0) {
                                try {
                                    output3.close();
                                    return;
                                } catch (IOException e2) {
                                    return;
                                }
                            }
                            return;
                        }
                        total += (long) count;
                        if (total > OfflineSampleLauncher.MAX_LOCAL_PLACE_BYTES) {
                            throw new IOException("The selected place exceeds the 128 MB limit");
                        }
                        output2.write(buffer, 0, count);
                    }
                } catch (IOException e3) {
                    output = output2;
                    temporary.delete();
                    Toast.makeText(this, "تعذّرت قراءة المكان. الحد الأقصى للحجم 128 ميغابايت.", 1).show();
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
        }
    }

    private String getDocumentName(Uri uri) {
        int column;
        Cursor cursor = null;
        try {
            cursor = getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursor != null && cursor.moveToFirst() && (column = cursor.getColumnIndex("_display_name")) >= 0) {
                String string = cursor.getString(column);
                if (cursor == null) {
                    return string;
                }
                cursor.close();
                return string;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (RuntimeException e) {
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        String segment = uri.getLastPathSegment();
        if (segment == null) {
            return null;
        }
        return Uri.decode(segment);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!"home".equals(this.currentPage)) {
            showHome();
        } else {
            super.onBackPressed();
        }
    }
}
