package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FadeThroughDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f17913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Drawable f17914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f17915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17916d;

    public f(Drawable drawable, Drawable drawable2) {
        Drawable drawableMutate = drawable != null ? drawable.getConstantState().newDrawable().mutate() : new b();
        this.f17913a = drawableMutate;
        Drawable drawableMutate2 = drawable2 != null ? drawable2.getConstantState().newDrawable().mutate() : new b();
        this.f17914b = drawableMutate2;
        int iF = drawable != null ? f7.a.f(drawable) : 3;
        int iF2 = drawable2 != null ? f7.a.f(drawable2) : 3;
        f7.a.m(drawableMutate, iF);
        f7.a.m(drawableMutate2, iF2);
        drawableMutate2.setAlpha(0);
        this.f17915c = new float[2];
    }

    public void a(float f11) {
        if (this.f17916d != f11) {
            this.f17916d = f11;
            h.a(f11, this.f17915c);
            this.f17913a.setAlpha((int) (this.f17915c[0] * 255.0f));
            this.f17914b.setAlpha((int) (this.f17915c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f17913a.draw(canvas);
        this.f17914b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f17913a.getIntrinsicHeight(), this.f17914b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f17913a.getIntrinsicWidth(), this.f17914b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f17913a.getMinimumHeight(), this.f17914b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f17913a.getMinimumWidth(), this.f17914b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f17913a.isStateful() || this.f17914b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.f17916d <= 0.5f) {
            this.f17913a.setAlpha(i11);
            this.f17914b.setAlpha(0);
        } else {
            this.f17913a.setAlpha(0);
            this.f17914b.setAlpha(i11);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i11, int i12, int i13, int i14) {
        super.setBounds(i11, i12, i13, i14);
        this.f17913a.setBounds(i11, i12, i13, i14);
        this.f17914b.setBounds(i11, i12, i13, i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17913a.setColorFilter(colorFilter);
        this.f17914b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f17913a.setState(iArr) || this.f17914b.setState(iArr);
    }

    /* JADX INFO: compiled from: FadeThroughDrawable.java */
    private static class b extends Drawable {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i11) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
