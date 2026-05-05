package com.cyberfend.cyfsecurity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class CircleProgressBar extends View {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static char[] f14715m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f14716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f14717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f14718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f14722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f14723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f14724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f14725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f14726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Runnable f14727l;

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14716a = 20.0f;
        this.f14717b = 20.0f;
        this.f14718c = 0.0f;
        this.f14719d = 100;
        this.f14720e = 0;
        this.f14721f = 270;
        this.f14725j = 0;
        this.f14726k = new Handler();
        this.f14727l = new d(this);
        f(context);
    }

    static /* synthetic */ int b(CircleProgressBar circleProgressBar) {
        int i11 = circleProgressBar.f14725j;
        circleProgressBar.f14725j = i11 + 1;
        return i11;
    }

    static /* synthetic */ float c(CircleProgressBar circleProgressBar) {
        float f11 = circleProgressBar.f14718c;
        circleProgressBar.f14718c = 1.0f + f11;
        return f11;
    }

    private void f(Context context) {
        this.f14722g = new RectF();
        Paint paint = new Paint(1);
        this.f14723h = paint;
        paint.setColor(context.getResources().getColor(e.f14774b));
        Paint paint2 = this.f14723h;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.f14724i = paint3;
        paint3.setColor(context.getResources().getColor(e.f14775c));
        this.f14724i.setStyle(style);
        this.f14726k.postDelayed(this.f14727l, 100L);
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String h(String str) {
        if (f14715m == null) {
            f14715m = new char[32767];
            int i11 = 3;
            for (int i12 = 0; i12 < 32767; i12++) {
                i11 = ((i11 + (i11 ^ i12)) + 19) % 63;
                f14715m[i12] = (char) i11;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i13 = 0; i13 < str.length(); i13++) {
            cArr[i13] = (char) (cArr[i13] + ((char) (charArray[i13] ^ f14715m[i13])));
        }
        return new String(cArr);
    }

    public void g() {
        this.f14726k.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawOval(this.f14722g, this.f14723h);
        canvas.drawArc(this.f14722g, this.f14721f, (this.f14718c * 360.0f) / this.f14719d, true, this.f14724i);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i11), View.getDefaultSize(getSuggestedMinimumHeight(), i12));
        setMeasuredDimension(iMin, iMin);
        RectF rectF = this.f14722g;
        float f11 = this.f14717b;
        float f12 = iMin;
        rectF.set((f11 / 2.0f) + 0.0f, (f11 / 2.0f) + 0.0f, f12 - (f11 / 2.0f), f12 - (f11 / 2.0f));
    }

    public synchronized void setProgress(float f11) {
        this.f14718c = f11 * this.f14719d;
        this.f14725j = 0;
        this.f14726k.postDelayed(this.f14727l, 100L);
        postInvalidate();
    }

    public void setProgressBarColor(int i11) {
        this.f14724i.setColor(i11);
        this.f14723h.setColor(Color.argb(Math.round(Color.alpha(i11) * 0.25f), Color.red(i11), Color.green(i11), Color.blue(i11)));
    }
}
