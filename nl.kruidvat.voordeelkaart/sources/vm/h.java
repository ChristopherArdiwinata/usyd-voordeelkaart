package vm;

import android.view.Choreographer;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private hm.f f81296l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f81288d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81289e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f81290f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f81291g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f81292h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f81293i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f81294j = -2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f81295k = 2.1474836E9f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f81297m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f81298n = false;

    private void G() {
        if (this.f81296l == null) {
            return;
        }
        float f11 = this.f81292h;
        if (f11 < this.f81294j || f11 > this.f81295k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f81294j), Float.valueOf(this.f81295k), Float.valueOf(this.f81292h)));
        }
    }

    private void k(float f11) {
        if (this.f81298n && this.f81291g == f11) {
            return;
        }
        j();
    }

    private float p() {
        hm.f fVar = this.f81296l;
        if (fVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / fVar.i()) / Math.abs(this.f81288d);
    }

    private boolean t() {
        return s() < 0.0f;
    }

    public void B() {
        F(-s());
    }

    public void C(hm.f fVar) {
        boolean z11 = this.f81296l == null;
        this.f81296l = fVar;
        if (z11) {
            E(Math.max(this.f81294j, fVar.p()), Math.min(this.f81295k, fVar.f()));
        } else {
            E((int) fVar.p(), (int) fVar.f());
        }
        float f11 = this.f81292h;
        this.f81292h = 0.0f;
        this.f81291g = 0.0f;
        D((int) f11);
        j();
    }

    public void D(float f11) {
        if (this.f81291g == f11) {
            return;
        }
        float fB = j.b(f11, r(), q());
        this.f81291g = fB;
        if (this.f81298n) {
            fB = (float) Math.floor(fB);
        }
        this.f81292h = fB;
        this.f81290f = 0L;
        j();
    }

    public void E(float f11, float f12) {
        if (f11 > f12) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f11), Float.valueOf(f12)));
        }
        hm.f fVar = this.f81296l;
        float fP = fVar == null ? -3.4028235E38f : fVar.p();
        hm.f fVar2 = this.f81296l;
        float f13 = fVar2 == null ? Float.MAX_VALUE : fVar2.f();
        float fB = j.b(f11, fP, f13);
        float fB2 = j.b(f12, fP, f13);
        if (fB == this.f81294j && fB2 == this.f81295k) {
            return;
        }
        this.f81294j = fB;
        this.f81295k = fB2;
        D((int) j.b(this.f81292h, fB, fB2));
    }

    public void F(float f11) {
        this.f81288d = f11;
    }

    @Override // vm.a
    void a() {
        super.a();
        b(t());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        x();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j11) {
        w();
        if (this.f81296l == null || !isRunning()) {
            return;
        }
        if (hm.e.h()) {
            hm.e.b("LottieValueAnimator#doFrame");
        }
        float fP = (this.f81290f != 0 ? j11 - r2 : 0L) / p();
        float f11 = this.f81291g;
        if (t()) {
            fP = -fP;
        }
        float f12 = f11 + fP;
        boolean zD = j.d(f12, r(), q());
        float f13 = this.f81291g;
        float fB = j.b(f12, r(), q());
        this.f81291g = fB;
        if (this.f81298n) {
            fB = (float) Math.floor(fB);
        }
        this.f81292h = fB;
        this.f81290f = j11;
        if (zD) {
            k(f13);
        } else if (getRepeatCount() == -1 || this.f81293i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f81289e = !this.f81289e;
                B();
            } else {
                float fQ = t() ? q() : r();
                this.f81291g = fQ;
                this.f81292h = fQ;
            }
            this.f81290f = j11;
            k(f13);
            d();
            this.f81293i++;
        } else {
            float fR = this.f81288d < 0.0f ? r() : q();
            this.f81291g = fR;
            this.f81292h = fR;
            x();
            k(f13);
            b(t());
        }
        G();
        if (hm.e.h()) {
            hm.e.c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fR;
        float fQ;
        float fR2;
        if (this.f81296l == null) {
            return 0.0f;
        }
        if (t()) {
            fR = q() - this.f81292h;
            fQ = q();
            fR2 = r();
        } else {
            fR = this.f81292h - r();
            fQ = q();
            fR2 = r();
        }
        return fR / (fQ - fR2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(n());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        hm.f fVar = this.f81296l;
        if (fVar == null) {
            return 0L;
        }
        return (long) fVar.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f81297m;
    }

    public void l() {
        this.f81296l = null;
        this.f81294j = -2.1474836E9f;
        this.f81295k = 2.1474836E9f;
    }

    public void m() {
        x();
        b(t());
    }

    public float n() {
        hm.f fVar = this.f81296l;
        if (fVar == null) {
            return 0.0f;
        }
        return (this.f81292h - fVar.p()) / (this.f81296l.f() - this.f81296l.p());
    }

    public float o() {
        return this.f81292h;
    }

    public float q() {
        hm.f fVar = this.f81296l;
        if (fVar == null) {
            return 0.0f;
        }
        float f11 = this.f81295k;
        return f11 == 2.1474836E9f ? fVar.f() : f11;
    }

    public float r() {
        hm.f fVar = this.f81296l;
        if (fVar == null) {
            return 0.0f;
        }
        float f11 = this.f81294j;
        return f11 == -2.1474836E9f ? fVar.p() : f11;
    }

    public float s() {
        return this.f81288d;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i11) {
        super.setRepeatMode(i11);
        if (i11 == 2 || !this.f81289e) {
            return;
        }
        this.f81289e = false;
        B();
    }

    public void u() {
        x();
        c();
    }

    public void v() {
        this.f81297m = true;
        i(t());
        D((int) (t() ? q() : r()));
        this.f81290f = 0L;
        this.f81293i = 0;
        w();
    }

    protected void w() {
        if (isRunning()) {
            y(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void x() {
        y(true);
    }

    protected void y(boolean z11) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z11) {
            this.f81297m = false;
        }
    }

    public void z() {
        this.f81297m = true;
        w();
        this.f81290f = 0L;
        if (t() && o() == r()) {
            D(q());
        } else if (!t() && o() == q()) {
            D(r());
        }
        e();
    }
}
