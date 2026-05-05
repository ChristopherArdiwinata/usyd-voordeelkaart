package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.google.android.material.internal.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ls.j;
import xr.k;
import xr.l;

/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeInterpolator f18545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final ValueAnimator f18546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f18548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f18549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18552i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<c> f18553j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f18554k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f18555l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Paint f18556m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final RectF f18557n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f18558o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f18559p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private double f18561r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f18562x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f18563y;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
    }

    public interface c {
        void a(float f11, boolean z11);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f11, float f12) {
        this.f18563y = ks.a.b((float) (getWidth() / 2), (float) (getHeight() / 2), f11, f12) > ((float) h(2)) + z.g(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f11 = width;
        float fH = h(this.f18563y);
        float fCos = (((float) Math.cos(this.f18561r)) * fH) + f11;
        float f12 = height;
        float fSin = (fH * ((float) Math.sin(this.f18561r))) + f12;
        this.f18556m.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f18554k, this.f18556m);
        double dSin = Math.sin(this.f18561r);
        double dCos = Math.cos(this.f18561r);
        this.f18556m.setStrokeWidth(this.f18558o);
        canvas.drawLine(f11, f12, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f18556m);
        canvas.drawCircle(f11, f12, this.f18555l, this.f18556m);
    }

    private int f(float f11, float f12) {
        int degrees = (int) Math.toDegrees(Math.atan2(f12 - (getHeight() / 2), f11 - (getWidth() / 2)));
        int i11 = degrees + 90;
        return i11 < 0 ? degrees + 450 : i11;
    }

    private int h(int i11) {
        return i11 == 2 ? Math.round(this.f18562x * 0.66f) : this.f18562x;
    }

    private Pair<Float, Float> j(float f11) {
        float fG = g();
        if (Math.abs(fG - f11) > 180.0f) {
            if (fG > 180.0f && f11 < 180.0f) {
                f11 += 360.0f;
            }
            if (fG < 180.0f && f11 > 180.0f) {
                fG += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fG), Float.valueOf(f11));
    }

    private boolean k(float f11, float f12, boolean z11, boolean z12, boolean z13) {
        float f13 = f(f11, f12);
        boolean z14 = false;
        boolean z15 = g() != f13;
        if (z12 && z15) {
            return true;
        }
        if (!z15 && !z11) {
            return false;
        }
        if (z13 && this.f18547d) {
            z14 = true;
        }
        setHandRotation(f13, z14);
        return true;
    }

    private void l() {
        this.f18546c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.a(this.f18575a, valueAnimator);
            }
        });
        this.f18546c.addListener(new a());
    }

    private void m(float f11, boolean z11) {
        float f12 = f11 % 360.0f;
        this.f18559p = f12;
        this.f18561r = Math.toRadians(f12 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fH = h(this.f18563y);
        float fCos = width + (((float) Math.cos(this.f18561r)) * fH);
        float fSin = height + (fH * ((float) Math.sin(this.f18561r)));
        RectF rectF = this.f18557n;
        int i11 = this.f18554k;
        rectF.set(fCos - i11, fSin - i11, fCos + i11, fSin + i11);
        Iterator<c> it = this.f18553j.iterator();
        while (it.hasNext()) {
            it.next().a(f12, z11);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f18553j.add(cVar);
    }

    public RectF e() {
        return this.f18557n;
    }

    public float g() {
        return this.f18559p;
    }

    public int i() {
        return this.f18554k;
    }

    void n(boolean z11) {
        if (this.f18552i && !z11) {
            this.f18563y = 1;
        }
        this.f18552i = z11;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f18546c.isRunning()) {
            return;
        }
        setHandRotation(g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        boolean z12;
        boolean z13;
        int actionMasked = motionEvent.getActionMasked();
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f18548e = x11;
            this.f18549f = y11;
            this.f18550g = true;
            this.f18560q = false;
            z11 = true;
            z12 = false;
            z13 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i11 = (int) (x11 - this.f18548e);
            int i12 = (int) (y11 - this.f18549f);
            this.f18550g = (i11 * i11) + (i12 * i12) > this.f18551h;
            z12 = this.f18560q;
            boolean z14 = actionMasked == 1;
            if (this.f18552i) {
                c(x11, y11);
            }
            z13 = z14;
            z11 = false;
        } else {
            z12 = false;
            z11 = false;
            z13 = false;
        }
        this.f18560q |= k(x11, y11, z12, z11, z13);
        return true;
    }

    public void setAnimateOnTouchUp(boolean z11) {
        this.f18547d = z11;
    }

    public void setCircleRadius(int i11) {
        this.f18562x = i11;
        invalidate();
    }

    public void setHandRotation(float f11) {
        setHandRotation(f11, false);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, xr.c.B);
    }

    public void setHandRotation(float f11, boolean z11) {
        this.f18546c.cancel();
        if (!z11) {
            m(f11, false);
            return;
        }
        Pair<Float, Float> pairJ = j(f11);
        this.f18546c.setFloatValues(((Float) pairJ.first).floatValue(), ((Float) pairJ.second).floatValue());
        this.f18546c.setDuration(this.f18544a);
        this.f18546c.setInterpolator(this.f18545b);
        this.f18546c.start();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18546c = new ValueAnimator();
        this.f18553j = new ArrayList();
        Paint paint = new Paint();
        this.f18556m = paint;
        this.f18557n = new RectF();
        this.f18563y = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.G1, i11, k.B);
        this.f18544a = j.f(context, xr.c.I, 200);
        this.f18545b = j.g(context, xr.c.S, yr.b.f91154b);
        this.f18562x = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.I1, 0);
        this.f18554k = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.J1, 0);
        this.f18558o = getResources().getDimensionPixelSize(xr.e.B);
        this.f18555l = r7.getDimensionPixelSize(xr.e.f87921z);
        int color = typedArrayObtainStyledAttributes.getColor(l.H1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        setHandRotation(0.0f);
        this.f18551h = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        l();
    }

    public void setOnActionUpListener(b bVar) {
    }
}
