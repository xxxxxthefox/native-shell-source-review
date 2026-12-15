package com.mobileapptracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.share.internal.ShareConstants;
import java.util.Date;
import java.util.concurrent.Semaphore;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MATEventQueue {
    private static long d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f760a;
    private Semaphore b = new Semaphore(1, true);
    private MobileAppTracker c;

    public class Add implements Runnable {
        private String b;
        private String c;
        private JSONObject d;
        private Date e;

        protected Add(String link, String data, JSONObject postBody, Date runDate) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.b = link;
            this.c = data;
            this.d = postBody;
            this.e = runDate;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    MATEventQueue.this.b.acquire();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_LINK, this.b);
                        jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_DATA, this.c);
                        jSONObject.put("post_body", this.d);
                        jSONObject.put("run_date", this.e.getTime());
                        int queueSize = MATEventQueue.this.getQueueSize() + 1;
                        MATEventQueue.this.setQueueSize(queueSize);
                        MATEventQueue.this.setQueueItemForKey(jSONObject, Integer.toString(queueSize));
                        MATEventQueue.this.b.release();
                    } catch (JSONException e) {
                        Log.w("MobileAppTracker", "Failed creating event for queueing");
                        e.printStackTrace();
                        MATEventQueue.this.b.release();
                    }
                } catch (InterruptedException e2) {
                    Log.w("MobileAppTracker", "Interrupted adding event to queue");
                    e2.printStackTrace();
                    MATEventQueue.this.b.release();
                }
            } catch (Throwable th) {
                MATEventQueue.this.b.release();
                throw th;
            }
        }
    }

    public class Dump implements Runnable {
        protected Dump() {
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00e3 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x011e A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }, TRY_ENTER] */
        /* JADX WARN: Code duplicated, block: B:52:0x0128 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }, TRY_LEAVE] */
        /* JADX WARN: Code duplicated, block: B:57:0x0139 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }, TRY_ENTER] */
        /* JADX WARN: Code duplicated, block: B:59:0x0143 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0149 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0153 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0159 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0163 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0169 A[Catch: InterruptedException -> 0x010f, all -> 0x012e, Merged into TryCatch #6 {all -> 0x012e, InterruptedException -> 0x010f, blocks: (B:5:0x0009, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:12:0x0046, B:14:0x0056, B:15:0x0063, B:17:0x006b, B:19:0x0077, B:20:0x0081, B:25:0x009a, B:28:0x00a7, B:29:0x00ab, B:33:0x00b5, B:34:0x00ca, B:45:0x010b, B:35:0x00d9, B:37:0x00e3, B:38:0x00e8, B:40:0x0102, B:50:0x011e, B:52:0x0128, B:57:0x0139, B:59:0x0143, B:60:0x0149, B:62:0x0153, B:63:0x0159, B:65:0x0163, B:66:0x0169, B:67:0x0171, B:68:0x017f, B:22:0x0085, B:48:0x0110), top: B:81:0x0009 }] */
        @Override // java.lang.Runnable
        public void run() {
            int queueSize = MATEventQueue.this.getQueueSize();
            if (queueSize == 0) {
                return;
            }
            try {
                MATEventQueue.this.b.acquire();
                int i = queueSize > 50 ? (queueSize - 50) + 1 : 1;
                while (i <= queueSize) {
                    String string = Integer.toString(i);
                    String keyFromQueue = MATEventQueue.this.getKeyFromQueue(string);
                    if (keyFromQueue != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(keyFromQueue);
                            String string2 = jSONObject.getString(ShareConstants.WEB_DIALOG_PARAM_LINK);
                            String string3 = jSONObject.getString(ShareConstants.WEB_DIALOG_PARAM_DATA);
                            JSONObject jSONObject2 = jSONObject.getJSONObject("post_body");
                            Date date = new Date(jSONObject.getLong("run_date"));
                            Date date2 = new Date();
                            if (date.after(date2)) {
                                try {
                                    Thread.sleep(date.getTime() - date2.getTime());
                                } catch (InterruptedException e) {
                                }
                            }
                            if (MATEventQueue.this.c == null) {
                                Log.d("MobileAppTracker", "Dropping queued request because no MAT object was found");
                                MATEventQueue.this.removeKeyFromQueue(string);
                            } else if (MATEventQueue.this.c.makeRequest(string2, string3, jSONObject2)) {
                                MATEventQueue.this.removeKeyFromQueue(string);
                                long unused = MATEventQueue.d = 0L;
                            } else {
                                i--;
                                int iIndexOf = string2.indexOf("&sdk_retry_attempt=");
                                if (iIndexOf > 0) {
                                    int i2 = -1;
                                    int i3 = iIndexOf + 19;
                                    int i4 = i3 + 1;
                                    while (true) {
                                        try {
                                            try {
                                                i2 = Integer.parseInt(string2.substring(i3, i4));
                                                i4++;
                                            } catch (NumberFormatException e2) {
                                                String strReplaceFirst = string2.replaceFirst("&sdk_retry_attempt=\\d+", "&sdk_retry_attempt=" + (i2 + 1));
                                                try {
                                                    JSONObject jSONObject3 = new JSONObject(keyFromQueue);
                                                    jSONObject3.put(ShareConstants.WEB_DIALOG_PARAM_LINK, strReplaceFirst);
                                                    MATEventQueue.this.setQueueItemForKey(jSONObject3, string);
                                                } catch (JSONException e3) {
                                                    e3.printStackTrace();
                                                }
                                                if (MATEventQueue.d == 0) {
                                                    long unused2 = MATEventQueue.d = 30L;
                                                } else if (MATEventQueue.d <= 30) {
                                                    long unused3 = MATEventQueue.d = 90L;
                                                } else if (MATEventQueue.d <= 90) {
                                                    long unused4 = MATEventQueue.d = 600L;
                                                } else if (MATEventQueue.d <= 600) {
                                                    long unused5 = MATEventQueue.d = 3600L;
                                                } else if (MATEventQueue.d <= 3600) {
                                                    long unused6 = MATEventQueue.d = 21600L;
                                                } else {
                                                    long unused7 = MATEventQueue.d = 86400L;
                                                }
                                                Thread.sleep((long) ((1.0d + (0.1d * Math.random())) * MATEventQueue.d * 1000.0d));
                                                i++;
                                            }
                                        } catch (StringIndexOutOfBoundsException e4) {
                                        }
                                    }
                                }
                                if (MATEventQueue.d == 0) {
                                    long unused8 = MATEventQueue.d = 30L;
                                } else if (MATEventQueue.d <= 30) {
                                    long unused9 = MATEventQueue.d = 90L;
                                } else if (MATEventQueue.d <= 90) {
                                    long unused10 = MATEventQueue.d = 600L;
                                } else if (MATEventQueue.d <= 600) {
                                    long unused11 = MATEventQueue.d = 3600L;
                                } else if (MATEventQueue.d <= 3600) {
                                    long unused12 = MATEventQueue.d = 21600L;
                                } else {
                                    long unused13 = MATEventQueue.d = 86400L;
                                }
                                try {
                                    Thread.sleep((long) ((1.0d + (0.1d * Math.random())) * MATEventQueue.d * 1000.0d));
                                } catch (InterruptedException e5) {
                                }
                            }
                        } catch (JSONException e6) {
                            e6.printStackTrace();
                            MATEventQueue.this.removeKeyFromQueue(string);
                            return;
                        }
                    } else {
                        Log.d("MobileAppTracker", "Null request skipped from queue");
                        MATEventQueue.this.removeKeyFromQueue(string);
                    }
                    i++;
                }
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            } finally {
                MATEventQueue.this.b.release();
            }
        }
    }

    public MATEventQueue(Context context, MobileAppTracker mat) {
        this.f760a = context.getSharedPreferences("mat_queue", 0);
        this.c = mat;
    }

    protected synchronized String getKeyFromQueue(String key) {
        return this.f760a.getString(key, null);
    }

    protected synchronized int getQueueSize() {
        return this.f760a.getInt("queuesize", 0);
    }

    protected synchronized void removeKeyFromQueue(String key) {
        setQueueSize(getQueueSize() - 1);
        SharedPreferences.Editor editorEdit = this.f760a.edit();
        editorEdit.remove(key);
        editorEdit.commit();
    }

    protected synchronized void setQueueItemForKey(JSONObject item, String key) {
        SharedPreferences.Editor editorEdit = this.f760a.edit();
        editorEdit.putString(key, item.toString());
        editorEdit.commit();
    }

    protected synchronized void setQueueSize(int size) {
        SharedPreferences.Editor editorEdit = this.f760a.edit();
        if (size < 0) {
            size = 0;
        }
        editorEdit.putInt("queuesize", size);
        editorEdit.commit();
    }
}
