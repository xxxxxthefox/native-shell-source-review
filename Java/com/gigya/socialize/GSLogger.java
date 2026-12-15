package com.gigya.socialize;

import com.immersion.hapticmediasdk.HapticContentSDK;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public class GSLogger {
    private StringBuilder sb = new StringBuilder();

    public void write(Object data) {
        if (data != null) {
            write(null, data.toString());
        }
    }

    public void write(Exception ex) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);
        write(sw);
    }

    public void write(String key, Object data) {
        if (key != null) {
            this.sb.append(key + ": ");
        }
        if (data != null) {
            String s = data.toString();
            if (s.length() > 10000) {
                s = String.format("%s.. (value too long)", s.substring(0, HapticContentSDK.f15b04440444044404440444));
            }
            this.sb.append(s + "\n");
        }
    }

    public void writeFormat(String format, Object... args) {
        write(String.format(format, args));
    }

    public String toString() {
        return this.sb.toString();
    }
}
