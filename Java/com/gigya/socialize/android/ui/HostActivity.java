package com.gigya.socialize.android.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.util.SparseArray;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes.dex */
public class HostActivity extends FragmentActivity {
    private static SparseArray<HostActivity> activities = new SparseArray<>();
    private static SparseArray<HostActivityHandler> handlers = new SparseArray<>();
    private HostActivityHandler handler;
    private int id;
    private ProgressDialog progress;
    private String progressTitle;
    private boolean showingProgress;

    public interface HostActivityHandler {
        void onActivityResult(FragmentActivity fragmentActivity, int i, int i2, Intent intent);

        void onCancel(FragmentActivity fragmentActivity);

        void onCreate(FragmentActivity fragmentActivity, Bundle bundle);

        void onStart(FragmentActivity fragmentActivity);
    }

    public static HostActivity getActivity(Integer id) {
        return activities.get(id.intValue());
    }

    public static void removeActivity(Integer id) {
        activities.remove(id.intValue());
    }

    public static void addActivity(Integer id, HostActivity activity) {
        activities.put(id.intValue(), activity);
    }

    public static HostActivityHandler getHandler(Integer id) {
        return handlers.get(id.intValue());
    }

    public static void removeHandler(Integer id) {
        handlers.remove(id.intValue());
    }

    public static void addHandler(Integer id, HostActivityHandler handler) {
        handlers.put(id.intValue(), handler);
    }

    public static Integer create(Context context, HostActivityHandler handler) {
        int id = handler.hashCode();
        addHandler(Integer.valueOf(id), handler);
        Intent intent = new Intent(context, (Class<?>) HostActivity.class);
        intent.putExtra(ShareConstants.WEB_DIALOG_PARAM_ID, id);
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        context.startActivity(intent);
        return Integer.valueOf(id);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            this.id = getIntent().getIntExtra(ShareConstants.WEB_DIALOG_PARAM_ID, 0);
        } else {
            this.id = savedInstanceState.getInt("handlerId");
            this.showingProgress = savedInstanceState.getBoolean("showingProgress");
            this.progressTitle = savedInstanceState.getString("progressTitle");
        }
        addActivity(Integer.valueOf(this.id), this);
        this.handler = getHandler(Integer.valueOf(this.id));
        if (this.handler != null) {
            this.handler.onCreate(this, savedInstanceState);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (this.handler != null) {
            this.handler.onActivityResult(this, requestCode, resultCode, data);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        removeHandler(Integer.valueOf(this.id));
        super.finish();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.handler != null) {
            this.handler.onCancel(this);
        }
        super.onBackPressed();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        if (this.handler != null) {
            this.handler.onStart(this);
        }
        super.onStart();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.showingProgress && !this.progress.isShowing()) {
            showProgressDialog(this.progressTitle);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("handlerId", this.id);
        outState.putBoolean("showingProgress", this.showingProgress);
        outState.putString("progressTitle", this.progressTitle);
    }

    public void showProgressDialog(String title) {
        this.showingProgress = true;
        this.progress = ProgressDialog.show(this, null, title);
        this.progressTitle = title;
    }

    public void dismissProgressDialog() {
        if (this.showingProgress && this.progress.isShowing()) {
            this.progress.dismiss();
        }
        this.showingProgress = false;
        this.progressTitle = null;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        dismissProgressDialog();
        removeActivity(Integer.valueOf(this.id));
        super.onDestroy();
    }
}
