package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import qs.l;
import qs.m;

/* JADX INFO: compiled from: BorderDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Paint f17745b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f17751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17754k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17755l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17756m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private l f17758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f17759p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f17744a = m.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f17746c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f17747d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f17748e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f17749f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f17750g = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17757n = true;

    /* JADX INFO: compiled from: BorderDrawable.java */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return c.this;
        }
    }

    c(l lVar) {
        this.f17758o = lVar;
        Paint paint = new Paint(1);
        this.f17745b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @NonNull
    private Shader a() {
        copyBounds(this.f17747d);
        float fHeight = this.f17751h / r1.height();
        return new LinearGradient(0.0f, r1.top, 0.0f, r1.bottom, new int[]{e7.c.g(this.f17752i, this.f17756m), e7.c.g(this.f17753j, this.f17756m), e7.c.g(e7.c.k(this.f17753j, 0), this.f17756m), e7.c.g(e7.c.k(this.f17755l, 0), this.f17756m), e7.c.g(this.f17755l, this.f17756m), e7.c.g(this.f17754k, this.f17756m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @NonNull
    protected RectF b() {
        this.f17749f.set(getBounds());
        return this.f17749f;
    }

    void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f17756m = colorStateList.getColorForState(getState(), this.f17756m);
        }
        this.f17759p = colorStateList;
        this.f17757n = true;
        invalidateSelf();
    }

    public void d(float f11) {
        if (this.f17751h != f11) {
            this.f17751h = f11;
            this.f17745b.setStrokeWidth(f11 * 1.3333f);
            this.f17757n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f17757n) {
            this.f17745b.setShader(a());
            this.f17757n = false;
        }
        float strokeWidth = this.f17745b.getStrokeWidth() / 2.0f;
        copyBounds(this.f17747d);
        this.f17748e.set(this.f17747d);
        float fMin = Math.min(this.f17758o.r().a(b()), this.f17748e.width() / 2.0f);
        if (this.f17758o.v(b())) {
            this.f17748e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f17748e, fMin, fMin, this.f17745b);
        }
    }

    void e(int i11, int i12, int i13, int i14) {
        this.f17752i = i11;
        this.f17753j = i12;
        this.f17754k = i13;
        this.f17755l = i14;
    }

    public void f(l lVar) {
        this.f17758o = lVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f17750g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f17751h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        if (this.f17758o.v(b())) {
            outline.setRoundRect(getBounds(), this.f17758o.r().a(b()));
        } else {
            copyBounds(this.f17747d);
            this.f17748e.set(this.f17747d);
            this.f17744a.d(this.f17758o, 1.0f, this.f17748e, this.f17746c);
            com.google.android.material.drawable.c.i(outline, this.f17746c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        if (!this.f17758o.v(b())) {
            return true;
        }
        int iRound = Math.round(this.f17751h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f17759p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f17757n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f17759p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f17756m)) != this.f17756m) {
            this.f17757n = true;
            this.f17756m = colorForState;
        }
        if (this.f17757n) {
            invalidateSelf();
        }
        return this.f17757n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f17745b.setAlpha(i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17745b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
