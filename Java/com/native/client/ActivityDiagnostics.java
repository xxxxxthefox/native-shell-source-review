package com.native.client;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ActivityDiagnostics extends Activity {
    private static final long LIVE_REFRESH_MS = 1000;
    private static final int REQUEST_EXPORT = 41;
    private final Handler mHandler = new Handler();
    private final Runnable mLiveRefresh = new Runnable() { // from class: com.native.client.ActivityDiagnostics.1
        @Override // java.lang.Runnable
        public void run() {
            ActivityDiagnostics.this.refreshLiveStatus();
            ActivityDiagnostics.this.mHandler.postDelayed(this, ActivityDiagnostics.LIVE_REFRESH_MS);
        }
    };
    private TextView mLiveStatus;
    private String mPendingExport;
    private TextView mReport;

    public static void launch(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent(activity, (Class<?>) ActivityDiagnostics.class));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws Throwable {
        super.onCreate(savedInstanceState);
        StartupDiagnostics.attach(this, false);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.rgb(245, 247, 249));
        linearLayout.setPadding(dp(12), dp(8), dp(12), dp(8));
        TextView title = new TextView(this);
        title.setText("تشخيص الحركة واللمس");
        title.setTextColor(Color.rgb(30, 40, 50));
        title.setTextSize(21.0f);
        title.setTypeface(Typeface.DEFAULT, 1);
        title.setPadding(dp(4), dp(6), dp(4), dp(8));
        linearLayout.addView(title, new LinearLayout.LayoutParams(-1, -2));
        TextView explanation = new TextView(this);
        explanation.setText("يعرض أخطاء السكربت والمحرك، الإطارات، أحداث أزرار اللمس، وحالة شخصية R6. السجل محلي؛ لا يجمع نصوص الكتابة أو بيانات الحساب.");
        explanation.setTextColor(Color.rgb(65, 75, 85));
        explanation.setTextSize(14.0f);
        explanation.setPadding(dp(4), 0, dp(4), dp(6));
        linearLayout.addView(explanation, new LinearLayout.LayoutParams(-1, -2));
        this.mLiveStatus = new TextView(this);
        this.mLiveStatus.setTextColor(Color.rgb(20, 42, 58));
        this.mLiveStatus.setTextSize(12.0f);
        this.mLiveStatus.setTypeface(Typeface.MONOSPACE);
        this.mLiveStatus.setPadding(dp(9), dp(8), dp(9), dp(8));
        this.mLiveStatus.setBackgroundColor(-1);
        this.mLiveStatus.setText("الإطارات: بانتظار المحرك\nاللمس: —  | الشخصية: بانتظار الظهور");
        linearLayout.addView(this.mLiveStatus, new LinearLayout.LayoutParams(-1, -2));
        Button runButton = makeButton("ابدأ الاختبار المحلي مع التسجيل");
        runButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityDiagnostics.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                OfflineSampleLauncher.launchWithDiagnostics(ActivityDiagnostics.this);
            }
        });
        linearLayout.addView(runButton, new LinearLayout.LayoutParams(-1, dp(48)));
        LinearLayout firstActions = new LinearLayout(this);
        firstActions.setOrientation(0);
        Button refreshButton = makeButton("تحديث السجل");
        refreshButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityDiagnostics.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityDiagnostics.this.refreshReport();
            }
        });
        firstActions.addView(refreshButton, new LinearLayout.LayoutParams(0, dp(44), 1.0f));
        Button copyButton = makeButton("نسخ التقرير");
        copyButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityDiagnostics.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityDiagnostics.this.refreshReport();
                ClipboardManager clipboard = (ClipboardManager) ActivityDiagnostics.this.getSystemService("clipboard");
                if (clipboard != null) {
                    clipboard.setPrimaryClip(ClipData.newPlainText("Native offline diagnostics", ActivityDiagnostics.this.mReport.getText()));
                    Toast.makeText(ActivityDiagnostics.this, "تم نسخ التقرير.", 0).show();
                }
            }
        });
        firstActions.addView(copyButton, new LinearLayout.LayoutParams(0, dp(44), 1.0f));
        linearLayout.addView(firstActions, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout secondActions = new LinearLayout(this);
        secondActions.setOrientation(0);
        Button exportButton = makeButton("حفظ / تصدير ملف");
        exportButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityDiagnostics.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                ActivityDiagnostics.this.exportReport();
            }
        });
        secondActions.addView(exportButton, new LinearLayout.LayoutParams(0, dp(44), 1.0f));
        Button shareButton = makeButton("مشاركة");
        shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityDiagnostics.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityDiagnostics.this.refreshReport();
                Intent share = new Intent("android.intent.action.SEND");
                share.setType("text/plain");
                share.putExtra("android.intent.extra.SUBJECT", "تقرير تشخيص Native المحلي");
                share.putExtra("android.intent.extra.TEXT", ActivityDiagnostics.this.mReport.getText().toString());
                ActivityDiagnostics.this.startActivity(Intent.createChooser(share, "مشاركة تقرير التشخيص"));
            }
        });
        secondActions.addView(shareButton, new LinearLayout.LayoutParams(0, dp(44), 1.0f));
        linearLayout.addView(secondActions, new LinearLayout.LayoutParams(-1, -2));
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        this.mReport = new TextView(this);
        this.mReport.setTextColor(Color.rgb(25, 35, 45));
        this.mReport.setTextSize(12.0f);
        this.mReport.setTypeface(Typeface.MONOSPACE);
        this.mReport.setTextIsSelectable(true);
        this.mReport.setPadding(dp(8), dp(8), dp(8), dp(8));
        this.mReport.setBackgroundColor(-1);
        scrollView.addView(this.mReport, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams reportParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        reportParams.topMargin = dp(8);
        linearLayout.addView(scrollView, reportParams);
        setContentView(linearLayout);
        refreshReport();
    }

    @Override // android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        StartupDiagnostics.attach(this, false);
        refreshReport();
        this.mHandler.removeCallbacks(this.mLiveRefresh);
        this.mHandler.post(this.mLiveRefresh);
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.mHandler.removeCallbacks(this.mLiveRefresh);
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 41 && resultCode == -1 && data != null) {
            Uri destination = data.getData();
            if (destination == null || this.mPendingExport == null) {
                Toast.makeText(this, "لم يتم تحديد ملف للحفظ.", 0).show();
                return;
            }
            OutputStream output = null;
            try {
                try {
                    OutputStream output2 = getContentResolver().openOutputStream(destination);
                    if (output2 == null) {
                        throw new IllegalStateException("تعذّر فتح الملف المحدد.");
                    }
                    output2.write(this.mPendingExport.getBytes("UTF-8"));
                    output2.flush();
                    Toast.makeText(this, "تم حفظ تقرير التشخيص.", 1).show();
                    if (output2 != null) {
                        try {
                            output2.close();
                        } catch (Exception e) {
                        }
                    }
                    this.mPendingExport = null;
                } catch (Exception error) {
                    Toast.makeText(this, "تعذّر حفظ التقرير: " + error.getMessage(), 1).show();
                    if (0 != 0) {
                        try {
                            output.close();
                        } catch (Exception e2) {
                        }
                    }
                    this.mPendingExport = null;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        output.close();
                    } catch (Exception e3) {
                    }
                }
                this.mPendingExport = null;
                throw th;
            }
        }
    }

    private Button makeButton(String label) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextSize(13.0f);
        button.setGravity(17);
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshReport() {
        if (this.mReport != null) {
            this.mReport.setText(StartupDiagnostics.buildReport(this));
        }
        refreshLiveStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshLiveStatus() {
        if (this.mLiveStatus != null) {
            this.mLiveStatus.setText(StartupDiagnostics.getLatestLiveStatus(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exportReport() throws Throwable {
        refreshReport();
        this.mPendingExport = this.mReport.getText().toString();
        if (Build.VERSION.SDK_INT >= 19) {
            Intent create = new Intent("android.intent.action.CREATE_DOCUMENT");
            create.addCategory("android.intent.category.OPENABLE");
            create.setType("text/plain");
            create.putExtra("android.intent.extra.TITLE", "native-offline-diagnostics-" + exportTimestamp() + ".txt");
            try {
                startActivityForResult(create, 41);
                return;
            } catch (ActivityNotFoundException e) {
            }
        }
        saveToAppFolder();
    }

    private void saveToAppFolder() throws Throwable {
        File directory = getExternalFilesDir("diagnostics");
        if (directory == null) {
            directory = new File(getFilesDir(), "diagnostics");
        }
        if (!directory.exists() && !directory.mkdirs()) {
            Toast.makeText(this, "تعذّر إنشاء مجلد التقرير.", 1).show();
            return;
        }
        File destination = new File(directory, "native-offline-diagnostics-" + exportTimestamp() + ".txt");
        FileOutputStream output = null;
        try {
            try {
                FileOutputStream output2 = new FileOutputStream(destination, false);
                try {
                    output2.write(this.mPendingExport.getBytes("UTF-8"));
                    output2.flush();
                    Toast.makeText(this, "حُفظ التقرير في: " + destination.getAbsolutePath(), 1).show();
                    if (output2 != null) {
                        try {
                            output2.close();
                        } catch (Exception e) {
                        }
                    }
                    this.mPendingExport = null;
                    output = output2;
                } catch (Exception e2) {
                    error = e2;
                    output = output2;
                    Toast.makeText(this, "تعذّر حفظ التقرير: " + error.getMessage(), 1).show();
                    if (output != null) {
                        try {
                            output.close();
                        } catch (Exception e3) {
                        }
                    }
                    this.mPendingExport = null;
                } catch (Throwable th) {
                    th = th;
                    output = output2;
                    if (output != null) {
                        try {
                            output.close();
                        } catch (Exception e4) {
                        }
                    }
                    this.mPendingExport = null;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            error = e5;
        }
    }

    private String exportTimestamp() {
        return new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
    }

    private int dp(int value) {
        return (int) ((value * getResources().getDisplayMetrics().density) + 0.5f);
    }
}
