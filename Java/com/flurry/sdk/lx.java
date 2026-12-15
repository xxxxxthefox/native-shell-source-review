package com.flurry.sdk;

import android.util.SparseArray;
import com.flurry.android.tumblr.Post;

/* JADX INFO: loaded from: classes.dex */
public class lx {
    private static lx b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray<Post> f439a = new SparseArray<>();

    private lx() {
    }

    public static lx a() {
        if (b == null) {
            b = new lx();
        }
        return b;
    }

    public void a(int i, Post post) {
        this.f439a.append(i, post);
    }

    public void a(int i) {
        this.f439a.remove(i);
    }
}
