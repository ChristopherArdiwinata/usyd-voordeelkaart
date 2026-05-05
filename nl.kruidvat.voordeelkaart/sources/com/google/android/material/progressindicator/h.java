package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.b;
import com.google.android.material.progressindicator.h;
import com.google.android.material.progressindicator.j;

/* JADX INFO: compiled from: DeterminateDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h<S extends b> extends i {
    private static final x7.f<h<?>> M = new a("indicatorLevel");
    private final j.a A;
    private float B;
    private boolean C;

    @NonNull
    private final ValueAnimator D;

    @NonNull
    private ValueAnimator E;
    private TimeInterpolator F;

    @NonNull
    private TimeInterpolator H;

    @NonNull
    private TimeInterpolator L;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private j<S> f18039r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final x7.j f18040x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final x7.i f18041y;

    /* JADX INFO: compiled from: DeterminateDrawable.java */
    class a extends x7.f<h<?>> {
        a(String str) {
            super(str);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(h<?> hVar) {
            return hVar.E() * 10000.0f;
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(h<?> hVar, float f11) {
            hVar.K(f11 / 10000.0f);
            hVar.G((int) f11);
        }
    }

    h(@NonNull Context context, @NonNull final b bVar, @NonNull j<S> jVar) {
        super(context, bVar);
        this.C = false;
        I(jVar);
        j.a aVar = new j.a();
        this.A = aVar;
        aVar.f18073h = true;
        x7.j jVar2 = new x7.j();
        this.f18040x = jVar2;
        jVar2.f(1.0f);
        jVar2.h(50.0f);
        x7.i iVar = new x7.i(this, M);
        this.f18041y = iVar;
        iVar.x(jVar2);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.D = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ms.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                h.v(this.f50019a, bVar, valueAnimator2);
            }
        });
        if (bVar.b(true) && bVar.f17989m != 0) {
            valueAnimator.start();
        }
        p(1.0f);
    }

    @NonNull
    static h<g> A(@NonNull Context context, @NonNull g gVar, @NonNull c cVar) {
        return new h<>(context, gVar, cVar);
    }

    @NonNull
    static h<p> B(@NonNull Context context, @NonNull p pVar, @NonNull m mVar) {
        return new h<>(context, pVar, mVar);
    }

    private float C(int i11) {
        float f11 = i11;
        return (f11 < 1000.0f || f11 > 9000.0f) ? 0.0f : 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float E() {
        return this.A.f18067b;
    }

    private void F() {
        if (this.E != null) {
            return;
        }
        Context context = this.f18043a;
        int i11 = xr.c.U;
        TimeInterpolator timeInterpolator = yr.b.f91153a;
        this.H = ls.j.g(context, i11, timeInterpolator);
        this.L = ls.j.g(this.f18043a, xr.c.Q, timeInterpolator);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.E = valueAnimator;
        valueAnimator.setDuration(500L);
        this.E.setFloatValues(0.0f, 1.0f);
        this.E.setInterpolator(null);
        this.E.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ms.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                h hVar = this.f50021a;
                hVar.A.f18070e = hVar.F.getInterpolation(hVar.E.getAnimatedFraction());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i11) {
        if (this.f18044b.b(true)) {
            F();
            float fC = C(i11);
            if (fC == this.B) {
                if (this.E.isRunning()) {
                    return;
                }
                H(fC);
                return;
            }
            if (this.E.isRunning()) {
                this.E.cancel();
            }
            this.B = fC;
            if (fC == 1.0f) {
                this.F = this.H;
                this.E.start();
            } else {
                this.F = this.L;
                this.E.reverse();
            }
        }
    }

    private void H(float f11) {
        this.A.f18070e = f11;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(float f11) {
        this.A.f18067b = f11;
        invalidateSelf();
    }

    public static /* synthetic */ void v(h hVar, b bVar, ValueAnimator valueAnimator) {
        hVar.getClass();
        if (bVar.b(true) && bVar.f17989m != 0 && hVar.isVisible()) {
            hVar.invalidateSelf();
        }
    }

    @NonNull
    j<S> D() {
        return this.f18039r;
    }

    void I(@NonNull j<S> jVar) {
        this.f18039r = jVar;
    }

    void J(boolean z11) {
        if (z11 && !this.D.isRunning()) {
            this.D.start();
        } else {
            if (z11 || !this.D.isRunning()) {
                return;
            }
            this.D.cancel();
        }
    }

    void L(float f11) {
        setLevel((int) (f11 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f18058p)) {
            canvas.save();
            this.f18039r.h(canvas, getBounds(), h(), m(), l());
            this.A.f18071f = i();
            this.f18056n.setStyle(Paint.Style.FILL);
            this.f18056n.setAntiAlias(true);
            j.a aVar = this.A;
            b bVar = this.f18044b;
            aVar.f18068c = bVar.f17981e[0];
            int iA = bVar.f17985i;
            if (iA > 0) {
                if (!(this.f18039r instanceof m)) {
                    iA = (int) ((iA * h7.a.a(E(), 0.0f, 0.01f)) / 0.01f);
                }
                this.f18039r.d(canvas, this.f18056n, E(), 1.0f, this.f18044b.f17982f, getAlpha(), iA);
            } else {
                this.f18039r.d(canvas, this.f18056n, 0.0f, 1.0f, bVar.f17982f, getAlpha(), 0);
            }
            this.f18039r.c(canvas, this.f18056n, this.A, getAlpha());
            this.f18039r.b(canvas, this.f18056n, this.f18044b.f17981e[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f18039r.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f18039r.f();
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f18041y.y();
        K(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ void o(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        super.o(bVar);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i11) {
        float fC = C(i11);
        if (!this.C) {
            this.f18041y.n(E() * 10000.0f);
            this.f18041y.t(i11);
            return true;
        }
        this.f18041y.y();
        K(i11 / 10000.0f);
        H(fC);
        return true;
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean s(boolean z11, boolean z12, boolean z13) {
        return super.s(z11, z12, z13);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i11) {
        super.setAlpha(i11);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z11, boolean z12) {
        return super.setVisible(z11, z12);
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.i, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.i
    boolean t(boolean z11, boolean z12, boolean z13) {
        boolean zT = super.t(z11, z12, z13);
        float fA = this.f18045c.a(this.f18043a.getContentResolver());
        if (fA == 0.0f) {
            this.C = true;
            return zT;
        }
        this.C = false;
        this.f18040x.h(50.0f / fA);
        return zT;
    }

    @Override // com.google.android.material.progressindicator.i
    public /* bridge */ /* synthetic */ boolean u(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        return super.u(bVar);
    }
}
