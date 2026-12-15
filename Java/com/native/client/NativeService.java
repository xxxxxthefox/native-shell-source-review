package com.native.client;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class NativeService extends Service {
    public static final int MSG_NOTIFICATION = 3;
    public static final int MSG_REGISTER_CLIENT = 1;
    public static final int MSG_UNREGISTER_CLIENT = 2;
    private static String SERVICETAG = "nativeservice";
    private Messenger mMessenger = new Messenger(new IncomingHandler());
    private ArrayList<Messenger> mClients = new ArrayList<>();
    private boolean mWaitForDebugger = false;
    private boolean mAlreadyWaitedForDebugger = false;

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        boolean launcherDebuggerAttached = intent.getBooleanExtra("native_launcher_debugger_attached", false);
        if (launcherDebuggerAttached) {
            this.mWaitForDebugger = true;
        }
        return this.mMessenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.i(SERVICETAG, "NativeService onCreate");
        XAPKManager.unpackAssetsAsync(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.w(SERVICETAG, "NativeService onDestroy");
        super.onDestroy();
    }

    @SuppressLint({"HandlerLeak"})
    private class IncomingHandler extends Handler {
        private IncomingHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (NativeService.this.mWaitForDebugger && !NativeService.this.mAlreadyWaitedForDebugger) {
                Log.w(NativeService.SERVICETAG, "NativeService waiting for debugger");
                Debug.waitForDebugger();
                NativeService.this.mAlreadyWaitedForDebugger = true;
            }
            switch (msg.what) {
                case 1:
                    NativeService.this.mClients.add(msg.replyTo);
                    break;
                case 2:
                    NativeService.this.mClients.remove(msg.replyTo);
                    break;
                case 3:
                    for (Messenger messenger : NativeService.this.mClients) {
                        if (!msg.replyTo.equals(messenger)) {
                            try {
                                Message message = Message.obtain(msg);
                                messenger.send(message);
                            } catch (RemoteException e) {
                                Log.e(NativeService.SERVICETAG, Utils.format("Remote exception: ." + e.getMessage(), new Object[0]));
                            }
                        }
                    }
                    break;
                default:
                    super.handleMessage(msg);
                    break;
            }
        }
    }
}
