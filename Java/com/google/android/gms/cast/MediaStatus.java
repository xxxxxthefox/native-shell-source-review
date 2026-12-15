package com.google.android.gms.cast;

import com.google.android.gms.internal.zzjv;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MediaStatus {
    public static final long COMMAND_PAUSE = 1;
    public static final long COMMAND_SEEK = 2;
    public static final long COMMAND_SET_VOLUME = 4;
    public static final long COMMAND_SKIP_BACKWARD = 32;
    public static final long COMMAND_SKIP_FORWARD = 16;
    public static final long COMMAND_TOGGLE_MUTE = 8;
    public static final int IDLE_REASON_CANCELED = 2;
    public static final int IDLE_REASON_ERROR = 4;
    public static final int IDLE_REASON_FINISHED = 1;
    public static final int IDLE_REASON_INTERRUPTED = 3;
    public static final int IDLE_REASON_NONE = 0;
    public static final int PLAYER_STATE_BUFFERING = 4;
    public static final int PLAYER_STATE_IDLE = 1;
    public static final int PLAYER_STATE_PAUSED = 3;
    public static final int PLAYER_STATE_PLAYING = 2;
    public static final int PLAYER_STATE_UNKNOWN = 0;
    private JSONObject zzIX;
    private MediaInfo zzIY;
    private long zzJg;
    private double zzJh;
    private int zzJi;
    private int zzJj;
    private long zzJk;
    private long zzJl;
    private double zzJm;
    private boolean zzJn;
    private long[] zzJo;

    public MediaStatus(JSONObject json) throws JSONException {
        zza(json, 0);
    }

    public long[] getActiveTrackIds() {
        return this.zzJo;
    }

    public JSONObject getCustomData() {
        return this.zzIX;
    }

    public int getIdleReason() {
        return this.zzJj;
    }

    public MediaInfo getMediaInfo() {
        return this.zzIY;
    }

    public double getPlaybackRate() {
        return this.zzJh;
    }

    public int getPlayerState() {
        return this.zzJi;
    }

    public long getStreamPosition() {
        return this.zzJk;
    }

    public double getStreamVolume() {
        return this.zzJm;
    }

    public boolean isMediaCommandSupported(long mediaCommand) {
        return (this.zzJl & mediaCommand) != 0;
    }

    public boolean isMute() {
        return this.zzJn;
    }

    public int zza(JSONObject jSONObject, int i) throws JSONException {
        int i2;
        long[] jArr;
        int i3;
        int i4 = 2;
        boolean z = false;
        boolean z2 = true;
        long j = jSONObject.getLong("mediaSessionId");
        if (j != this.zzJg) {
            this.zzJg = j;
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (jSONObject.has("playerState")) {
            String string = jSONObject.getString("playerState");
            if (string.equals("IDLE")) {
                i3 = 1;
            } else if (string.equals("PLAYING")) {
                i3 = 2;
            } else if (string.equals("PAUSED")) {
                i3 = 3;
            } else {
                i3 = string.equals("BUFFERING") ? 4 : 0;
            }
            if (i3 != this.zzJi) {
                this.zzJi = i3;
                i2 |= 2;
            }
            if (i3 == 1 && jSONObject.has("idleReason")) {
                String string2 = jSONObject.getString("idleReason");
                if (!string2.equals("CANCELLED")) {
                    if (string2.equals("INTERRUPTED")) {
                        i4 = 3;
                    } else if (string2.equals("FINISHED")) {
                        i4 = 1;
                    } else {
                        i4 = string2.equals("ERROR") ? 4 : 0;
                    }
                }
                if (i4 != this.zzJj) {
                    this.zzJj = i4;
                    i2 |= 2;
                }
            }
        }
        if (jSONObject.has("playbackRate")) {
            double d = jSONObject.getDouble("playbackRate");
            if (this.zzJh != d) {
                this.zzJh = d;
                i2 |= 2;
            }
        }
        if (jSONObject.has("currentTime") && (i & 2) == 0) {
            long jZzb = zzjv.zzb(jSONObject.getDouble("currentTime"));
            if (jZzb != this.zzJk) {
                this.zzJk = jZzb;
                i2 |= 2;
            }
        }
        if (jSONObject.has("supportedMediaCommands")) {
            long j2 = jSONObject.getLong("supportedMediaCommands");
            if (j2 != this.zzJl) {
                this.zzJl = j2;
                i2 |= 2;
            }
        }
        if (jSONObject.has("volume") && (i & 1) == 0) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("volume");
            double d2 = jSONObject2.getDouble("level");
            if (d2 != this.zzJm) {
                this.zzJm = d2;
                i2 |= 2;
            }
            boolean z3 = jSONObject2.getBoolean("muted");
            if (z3 != this.zzJn) {
                this.zzJn = z3;
                i2 |= 2;
            }
        }
        if (jSONObject.has("activeTrackIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("activeTrackIds");
            int length = jSONArray.length();
            long[] jArr2 = new long[length];
            for (int i5 = 0; i5 < length; i5++) {
                jArr2[i5] = jSONArray.getLong(i5);
            }
            if (this.zzJo != null && this.zzJo.length == length) {
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        z2 = false;
                        break;
                    }
                    if (this.zzJo[i6] != jArr2[i6]) {
                        break;
                    }
                    i6++;
                }
            }
            if (z2) {
                this.zzJo = jArr2;
            }
            z = z2;
            jArr = jArr2;
        } else if (this.zzJo != null) {
            z = true;
            jArr = null;
        } else {
            jArr = null;
        }
        if (z) {
            this.zzJo = jArr;
            i2 |= 2;
        }
        if (jSONObject.has("customData")) {
            this.zzIX = jSONObject.getJSONObject("customData");
            i2 |= 2;
        }
        if (!jSONObject.has("media")) {
            return i2;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("media");
        this.zzIY = new MediaInfo(jSONObject3);
        int i7 = i2 | 2;
        return jSONObject3.has("metadata") ? i7 | 4 : i7;
    }

    public long zzhj() {
        return this.zzJg;
    }
}
