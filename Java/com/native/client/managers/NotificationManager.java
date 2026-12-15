package com.native.client.managers;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;
import com.native.client.NativeApplication;
import com.native.client.NativeService;
import com.native.client.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NotificationManager {
    public static final int EVENT_TEST = 999;
    public static final int EVENT_USER_CAPTCHA_REQUESTED = 7;
    public static final int EVENT_USER_CAPTCHA_SOCIAL_REQUESTED = 18;
    public static final int EVENT_USER_CAPTCHA_SOCIAL_SOLVED = 17;
    public static final int EVENT_USER_CAPTCHA_SOLVED = 6;
    public static final int EVENT_USER_CREATE_USERNAME_REQUESTED = 8;
    public static final int EVENT_USER_CREATE_USERNAME_SUCCESSFUL = 9;
    public static final int EVENT_USER_FACEBOOK_CONNECTED = 10;
    public static final int EVENT_USER_FACEBOOK_CONNECT_STARTED = 13;
    public static final int EVENT_USER_FACEBOOK_CONNECT_STOPPED = 15;
    public static final int EVENT_USER_FACEBOOK_DISCONNECTED = 11;
    public static final int EVENT_USER_FACEBOOK_DISCONNECT_STARTED = 14;
    public static final int EVENT_USER_FACEBOOK_DISCONNECT_STOPPED = 16;
    public static final int EVENT_USER_FACEBOOK_INFO_UPDATED = 12;
    public static final int EVENT_USER_INFO_UPDATED = 3;
    public static final int EVENT_USER_LOGIN = 1;
    public static final int EVENT_USER_LOGIN_STARTED = 4;
    public static final int EVENT_USER_LOGIN_STOPPED = 5;
    public static final int EVENT_USER_LOGOUT = 2;
    private static final String NOTIFICATION_MANAGER_POST_ACTION = "com.native.android.notificationmanager.POST";
    public static final int REQUEST_CATALOG_SEARCH = 105;
    public static final int REQUEST_GAME_SEARCH = 104;
    public static final int REQUEST_OPEN_LOGIN = 103;
    public static final int REQUEST_START_PLACEID = 101;
    public static final int REQUEST_USER_SEARCH = 102;
    private static final String TAG = "NotificationManager";
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final ArrayList<Observer> mObservers = new ArrayList<>();
    private List<Message> mPendingMessages = new ArrayList();
    private Messenger mNativeService = null;
    private Messenger mMessenger = new Messenger(new IncomingHandler());
    private ServiceConnection mNativeServiceConnection = new ServiceConnection() { // from class: com.native.client.managers.NotificationManager.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            NotificationManager.this.mNativeService = new Messenger(service);
            try {
                Message msg = Message.obtain((Handler) null, 1);
                msg.replyTo = NotificationManager.this.mMessenger;
                NotificationManager.this.mNativeService.send(msg);
                Log.i(NotificationManager.TAG, "NotificationManager.onServiceConnected success");
                for (Message pendingMsg : NotificationManager.this.mPendingMessages) {
                    try {
                        NotificationManager.this.mNativeService.send(pendingMsg);
                    } catch (RemoteException e) {
                        Log.e(NotificationManager.TAG, Utils.format("NotificationManager.doNotifyService failed service dead", new Object[0]));
                    }
                }
                NotificationManager.this.mPendingMessages.clear();
            } catch (RemoteException e2) {
                Log.e(NotificationManager.TAG, "NotificationManager.onServiceConnected failed");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName className) {
            Log.i(NotificationManager.TAG, "NotificationManager.onServiceDisconnected");
        }
    };
    private BroadcastReceiver mMessageReceiver = new BroadcastReceiver() { // from class: com.native.client.managers.NotificationManager.5
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int notificationId = intent.getIntExtra("notificationId", -1);
            Log.v(NotificationManager.TAG, Utils.format("NotificationManager > BroadcastReceiver.onReceive() notificationId:" + notificationId, new Object[0]));
            if (notificationId == 101) {
                Bundle userParams = intent.getBundleExtra("userParams");
                NotificationManager.this.postNotification(101, userParams);
            }
        }
    };

    public interface Observer {
        void handleNotification(int i, Bundle bundle);
    }

    private static class Holder {
        static final NotificationManager INSTANCE = new NotificationManager();

        private Holder() {
        }
    }

    public static NotificationManager getInstance() {
        return Holder.INSTANCE;
    }

    public NotificationManager() {
        bindService();
    }

    public void addObserver(final Observer observer) {
        this.mHandler.post(new Runnable() { // from class: com.native.client.managers.NotificationManager.1
            @Override // java.lang.Runnable
            public void run() {
                NotificationManager.this.mObservers.add(observer);
            }
        });
    }

    public void removerObserver(final Observer observer) {
        this.mHandler.post(new Runnable() { // from class: com.native.client.managers.NotificationManager.2
            @Override // java.lang.Runnable
            public void run() {
                while (NotificationManager.this.mObservers.remove(observer)) {
                }
            }
        });
    }

    public void postNotification(int notificationId) {
        postNotification(notificationId, null);
    }

    public void postNotification(int notificationId, Bundle userParams) {
        postLocalNotification(notificationId, userParams);
        postRemoteNotification(notificationId, userParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postLocalNotification(final int notificationId, final Bundle userParams) {
        this.mHandler.post(new Runnable() { // from class: com.native.client.managers.NotificationManager.3
            @Override // java.lang.Runnable
            public void run() {
                for (Observer observer : NotificationManager.this.mObservers) {
                    observer.handleNotification(notificationId, userParams);
                }
            }
        });
    }

    private void postRemoteNotification(int notificationId, Bundle userParams) {
        Message message = Message.obtain();
        message.replyTo = this.mMessenger;
        message.what = 3;
        message.arg1 = notificationId;
        message.arg2 = 0;
        message.setData(userParams);
        if (this.mNativeService == null) {
            this.mPendingMessages.add(message);
            return;
        }
        try {
            this.mNativeService.send(message);
        } catch (RemoteException e) {
            Log.e(TAG, Utils.format("NotificationManager.postRemoteNotification failed service dead", new Object[0]));
        }
    }

    protected void bindService() {
        Context context = NativeApplication.getInstance();
        Intent intent = new Intent(context, (Class<?>) NativeService.class);
        boolean debuggerAttached = Debug.isDebuggerConnected();
        intent.putExtra("native_launcher_debugger_attached", debuggerAttached);
        boolean isOk = context.bindService(intent, this.mNativeServiceConnection, 1);
        if (!isOk) {
            Log.e(TAG, Utils.format("NotificationManager.doBindService failed", new Object[0]));
        }
        LocalBroadcastManager.getInstance(context).registerReceiver(this.mMessageReceiver, new IntentFilter(NOTIFICATION_MANAGER_POST_ACTION));
    }

    protected void unbindService() {
        if (this.mNativeService != null) {
            try {
                Message msg = Message.obtain((Handler) null, 2);
                msg.replyTo = this.mMessenger;
                this.mNativeService.send(msg);
            } catch (RemoteException e) {
                Log.e(TAG, Utils.format("NotificationManager.unbindService wtf service already dead.", new Object[0]));
            }
            this.mNativeService = null;
        }
        LocalBroadcastManager.getInstance(NativeApplication.getInstance()).unregisterReceiver(this.mMessageReceiver);
        Context context = NativeApplication.getInstance();
        context.unbindService(this.mNativeServiceConnection);
    }

    private class IncomingHandler extends Handler {
        private IncomingHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 3:
                    int notificationId = msg.arg1;
                    Bundle userParams = msg.getData();
                    NotificationManager.this.postLocalNotification(notificationId, userParams);
                    Log.i(NotificationManager.TAG, String.format("NotificationManager.handleMessage remote %d %s", Integer.valueOf(notificationId), userParams.toString()));
                    break;
                default:
                    super.handleMessage(msg);
                    break;
            }
        }
    }
}
