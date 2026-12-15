package com.flurry.sdk;

/* JADX INFO: loaded from: classes.dex */
public enum io {
    INSTALL(1),
    SESSION_START(2),
    SESSION_END(3),
    APPLICATION_EVENT(4);

    private int e;

    io(int i) {
        this.e = i;
    }

    public static io a(int i) {
        switch (i) {
            case 1:
                return INSTALL;
            case 2:
                return SESSION_START;
            case 3:
                return SESSION_END;
            case 4:
                return APPLICATION_EVENT;
            default:
                return null;
        }
    }

    public int a() {
        return this.e;
    }
}
