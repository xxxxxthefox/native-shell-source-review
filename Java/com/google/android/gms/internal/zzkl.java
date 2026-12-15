package com.google.android.gms.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class zzkl extends ImageView {
    private Uri zzPe;
    private int zzPf;
    private int zzPg;
    private zza zzPh;
    private int zzPi;
    private float zzPj;

    public interface zza {
        Path zzk(int i, int i2);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.zzPh != null) {
            canvas.clipPath(this.zzPh.zzk(getWidth(), getHeight()));
        }
        super.onDraw(canvas);
        if (this.zzPg != 0) {
            canvas.drawColor(this.zzPg);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int measuredWidth;
        int measuredHeight;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        switch (this.zzPi) {
            case 1:
                measuredHeight = getMeasuredHeight();
                measuredWidth = (int) (measuredHeight * this.zzPj);
                break;
            case 2:
                measuredWidth = getMeasuredWidth();
                measuredHeight = (int) (measuredWidth / this.zzPj);
                break;
            default:
                return;
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    public void zzaE(int i) {
        this.zzPf = i;
    }

    public void zzi(Uri uri) {
        this.zzPe = uri;
    }

    public int zziK() {
        return this.zzPf;
    }
}
