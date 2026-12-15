package com.flurry.sdk;

import android.support.v7.widget.ActivityChooserView;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class jz implements Comparator<Runnable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f349a = jz.class.getSimpleName();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Runnable runnable, Runnable runnable2) {
        int iA = a(runnable);
        int iA2 = a(runnable2);
        if (iA < iA2) {
            return -1;
        }
        if (iA > iA2) {
            return 1;
        }
        return 0;
    }

    private int a(Runnable runnable) {
        int iN;
        if (runnable == null) {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        if (runnable instanceof ka) {
            ls lsVar = (ls) ((ka) runnable).a();
            if (lsVar == null) {
                iN = Integer.MAX_VALUE;
            } else {
                iN = lsVar.n();
            }
            return iN;
        }
        if (runnable instanceof ls) {
            return ((ls) runnable).n();
        }
        kc.a(6, f349a, "Unknown runnable class: " + runnable.getClass().getName());
        return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    }
}
