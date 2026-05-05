package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Property;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class i extends Drawable implements Animatable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Property<i, Float> f18042q = new c(Float.class, "growFraction");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f18043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.material.progressindicator.b f18044b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f18046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f18047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f18050h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<androidx.vectordrawable.graphics.drawable.b> f18052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.vectordrawable.graphics.drawable.b f18053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f18055m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18057o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f18051i = -1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Paint f18056n = new Paint();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    Rect f18058p = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ms.a f18045c = new ms.a();

    /* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            i.this.f();
        }
    }

    /* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            i.super.setVisible(false, false);
            i.this.e();
        }
    }

    /* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
    class c extends Property<i, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(i iVar) {
            return Float.valueOf(iVar.h());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, Float f11) {
            iVar.p(f11.floatValue());
        }
    }

    i(@NonNull Context context, @NonNull com.google.android.material.progressindicator.b bVar) {
        this.f18043a = context;
        this.f18044b = bVar;
        setAlpha(255);
    }

    private void d(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z11 = this.f18054l;
        this.f18054l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f18054l = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        androidx.vectordrawable.graphics.drawable.b bVar = this.f18053k;
        if (bVar != null) {
            bVar.b(this);
        }
        List<androidx.vectordrawable.graphics.drawable.b> list = this.f18052j;
        if (list == null || this.f18054l) {
            return;
        }
        Iterator<androidx.vectordrawable.graphics.drawable.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        androidx.vectordrawable.graphics.drawable.b bVar = this.f18053k;
        if (bVar != null) {
            bVar.c(this);
        }
        List<androidx.vectordrawable.graphics.drawable.b> list = this.f18052j;
        if (list == null || this.f18054l) {
            return;
        }
        Iterator<androidx.vectordrawable.graphics.drawable.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
    }

    private void g(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z11 = this.f18054l;
        this.f18054l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f18054l = z11;
    }

    private boolean k() {
        return this instanceof h;
    }

    private void n() {
        if (this.f18046d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f18042q, 0.0f, 1.0f);
            this.f18046d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f18046d.setInterpolator(yr.b.f91154b);
            r(this.f18046d);
        }
        if (this.f18047e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f18042q, 1.0f, 0.0f);
            this.f18047e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f18047e.setInterpolator(yr.b.f91154b);
            q(this.f18047e);
        }
    }

    private void q(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f18047e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f18047e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    private void r(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f18046d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f18046d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18057o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    float h() {
        if (this.f18044b.d() || this.f18044b.c()) {
            return (this.f18049g || this.f18048f) ? this.f18050h : this.f18055m;
        }
        return 1.0f;
    }

    float i() {
        float f11 = this.f18051i;
        if (f11 > 0.0f) {
            return f11;
        }
        if (this.f18044b.b(k()) && this.f18044b.f17989m != 0) {
            float fA = this.f18045c.a(this.f18043a.getContentResolver());
            if (fA > 0.0f) {
                float fUptimeMillis = (SystemClock.uptimeMillis() % ((long) r0)) / ((int) ((((k() ? this.f18044b.f17986j : this.f18044b.f17987k) * 1000.0f) / this.f18044b.f17989m) * fA));
                return fUptimeMillis < 0.0f ? (fUptimeMillis % 1.0f) + 1.0f : fUptimeMillis;
            }
        }
        return 0.0f;
    }

    public boolean isRunning() {
        return m() || l();
    }

    public boolean j() {
        return s(false, false, false);
    }

    public boolean l() {
        ValueAnimator valueAnimator = this.f18047e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f18049g;
    }

    public boolean m() {
        ValueAnimator valueAnimator = this.f18046d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f18048f;
    }

    public void o(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        if (this.f18052j == null) {
            this.f18052j = new ArrayList();
        }
        if (this.f18052j.contains(bVar)) {
            return;
        }
        this.f18052j.add(bVar);
    }

    void p(float f11) {
        if (this.f18055m != f11) {
            this.f18055m = f11;
            invalidateSelf();
        }
    }

    public boolean s(boolean z11, boolean z12, boolean z13) {
        return t(z11, z12, z13 && this.f18045c.a(this.f18043a.getContentResolver()) > 0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f18057o = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18056n.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        return s(z11, z12, true);
    }

    public void start() {
        t(true, true, false);
    }

    public void stop() {
        t(false, true, false);
    }

    boolean t(boolean z11, boolean z12, boolean z13) {
        n();
        if (!isVisible() && !z11) {
            return false;
        }
        ValueAnimator valueAnimator = z11 ? this.f18046d : this.f18047e;
        ValueAnimator valueAnimator2 = z11 ? this.f18047e : this.f18046d;
        if (!z13) {
            if (valueAnimator2.isRunning()) {
                d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                g(valueAnimator);
            }
            return super.setVisible(z11, false);
        }
        if (valueAnimator.isRunning()) {
            return false;
        }
        boolean z14 = !z11 || super.setVisible(z11, false);
        if (!(z11 ? this.f18044b.d() : this.f18044b.c())) {
            g(valueAnimator);
            return z14;
        }
        if (z12 || !valueAnimator.isPaused()) {
            valueAnimator.start();
            return z14;
        }
        valueAnimator.resume();
        return z14;
    }

    public boolean u(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        List<androidx.vectordrawable.graphics.drawable.b> list = this.f18052j;
        if (list == null || !list.contains(bVar)) {
            return false;
        }
        this.f18052j.remove(bVar);
        if (!this.f18052j.isEmpty()) {
            return true;
        }
        this.f18052j = null;
        return true;
    }
}
