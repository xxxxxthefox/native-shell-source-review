package com.flurry.android.tumblr;

import android.os.Bundle;
import android.text.TextUtils;
import com.flurry.sdk.dz;
import com.flurry.sdk.jo;
import com.flurry.sdk.jx;
import com.flurry.sdk.jy;
import com.flurry.sdk.kc;
import com.flurry.sdk.lr;
import com.flurry.sdk.lx;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class Post {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f205a = Post.class.getName();
    private static AtomicInteger g = new AtomicInteger(0);
    private String b;
    private String c;
    private String d;
    private PostListener e;
    private int f;
    private final jx<dz> h = new jx<dz>() { // from class: com.flurry.android.tumblr.Post.1
        @Override // com.flurry.sdk.jx
        public void a(final dz dzVar) {
            final PostListener postListener;
            if (dzVar.c == Post.this.f && dzVar.b != null && (postListener = Post.this.e) != null) {
                jo.a().a(new lr() { // from class: com.flurry.android.tumblr.Post.1.1
                    @Override // com.flurry.sdk.lr
                    public void a() {
                        switch (AnonymousClass2.f208a[dzVar.b.ordinal()]) {
                            case 1:
                                kc.a(3, Post.f205a, "Post success for " + dzVar.c);
                                postListener.onPostSuccess(dzVar.f);
                                jy.a().b("com.flurry.android.impl.analytics.tumblr.TumblrEvents", Post.this.h);
                                lx.a().a(Post.this.f);
                                break;
                            case 2:
                                String str = dzVar.e;
                                if (TextUtils.isEmpty(str)) {
                                    str = "Internal error.";
                                }
                                kc.a(3, Post.f205a, "Post failed for " + dzVar.c + " with error code: " + dzVar.d + "  and error message: " + str);
                                postListener.onPostFailure(str);
                                jy.a().b("com.flurry.android.impl.analytics.tumblr.TumblrEvents", Post.this.h);
                                lx.a().a(Post.this.f);
                                break;
                        }
                    }
                });
            }
        }
    };

    abstract Bundle c();

    /* JADX INFO: renamed from: com.flurry.android.tumblr.Post$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f208a = new int[dz.a.values().length];

        static {
            try {
                f208a[dz.a.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f208a[dz.a.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    Post() {
        this.f = 0;
        this.f = g.incrementAndGet();
        jy.a().a("com.flurry.android.impl.analytics.tumblr.TumblrEvents", this.h);
    }

    public void setAndroidDeeplink(String str) {
        this.c = str;
    }

    public void setIOSDeepLink(String str) {
        this.b = str;
    }

    public void setWebLink(String str) {
        this.d = str;
    }

    public void setPostListener(PostListener postListener) {
        this.e = postListener;
    }

    String d() {
        return this.c;
    }

    String e() {
        return this.b;
    }

    String f() {
        return this.d;
    }

    int g() {
        return this.f;
    }
}
