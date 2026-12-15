package com.google.ads.interactivemedia.v3.b.b;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.support.v4.view.ViewCompat;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f541a;
    private final TextView b;

    /* JADX INFO: compiled from: IMASDK */
    private static class a extends ShapeDrawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Paint f542a;
        private Paint b;

        public a() {
            super(new Shape() { // from class: com.google.ads.interactivemedia.v3.b.b.b.a.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private Path f543a;

                @Override // android.graphics.drawable.shapes.Shape
                public void onResize(float width, float height) {
                    this.f543a = new Path();
                    this.f543a.moveTo(getWidth(), getHeight());
                    this.f543a.lineTo(6, getHeight());
                    this.f543a.arcTo(new RectF(0.0f, getHeight() - 12, 12, getHeight()), 90.0f, 90.0f);
                    this.f543a.lineTo(0.0f, 6);
                    this.f543a.arcTo(new RectF(0.0f, 0.0f, 12, 12), 180.0f, 90.0f);
                    this.f543a.lineTo(getWidth(), 0.0f);
                }

                @Override // android.graphics.drawable.shapes.Shape
                public void draw(Canvas canvas, Paint paint) {
                    canvas.drawPath(this.f543a, paint);
                }
            });
            this.f542a = new Paint();
            this.f542a.setAntiAlias(true);
            this.f542a.setStyle(Paint.Style.STROKE);
            this.f542a.setStrokeWidth(1.0f);
            this.f542a.setARGB(150, 255, 255, 255);
            this.b = new Paint();
            this.b.setStyle(Paint.Style.FILL);
            this.b.setColor(ViewCompat.MEASURED_STATE_MASK);
            this.b.setAlpha(140);
        }

        @Override // android.graphics.drawable.ShapeDrawable
        protected void onDraw(Shape shape, Canvas canvas, Paint fillpaint) {
            shape.draw(canvas, this.b);
            shape.draw(canvas, this.f542a);
        }
    }

    public b(Context context) {
        super(context);
        this.f541a = getResources().getDisplayMetrics().density;
        setBackgroundDrawable(new a());
        int iA = a(8, this.f541a);
        setPadding(iA, iA, iA, iA);
        this.b = new TextView(context);
        this.b.setTextColor(-3355444);
        this.b.setIncludeFontPadding(false);
        this.b.setGravity(17);
        addView(this.b);
    }

    private int a(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    public void a(String str) {
        this.b.setText(str);
    }
}
