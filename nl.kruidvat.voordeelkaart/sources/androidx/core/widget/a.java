package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: AutoScrollHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f6735r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f6738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f6739d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6743h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f6748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f6749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f6750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6752q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0077a f6736a = new C0077a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f6737b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f6740e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f6741f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f6744i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f6745j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f6746k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private static class C0077a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f6755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f6756d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f6762j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f6763k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f6757e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f6761i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f6758f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f6759g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f6760h = 0;

        C0077a() {
        }

        private float e(long j11) {
            if (j11 < this.f6757e) {
                return 0.0f;
            }
            long j12 = this.f6761i;
            if (j12 < 0 || j11 < j12) {
                return a.e((j11 - r0) / this.f6753a, 0.0f, 1.0f) * 0.5f;
            }
            float f11 = this.f6762j;
            return (1.0f - f11) + (f11 * a.e((j11 - j12) / this.f6763k, 0.0f, 1.0f));
        }

        private float g(float f11) {
            return ((-4.0f) * f11 * f11) + (f11 * 4.0f);
        }

        public void a() {
            if (this.f6758f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j11 = jCurrentAnimationTimeMillis - this.f6758f;
            this.f6758f = jCurrentAnimationTimeMillis;
            float f11 = j11 * fG;
            this.f6759g = (int) (this.f6755c * f11);
            this.f6760h = (int) (f11 * this.f6756d);
        }

        public int b() {
            return this.f6759g;
        }

        public int c() {
            return this.f6760h;
        }

        public int d() {
            float f11 = this.f6755c;
            return (int) (f11 / Math.abs(f11));
        }

        public int f() {
            float f11 = this.f6756d;
            return (int) (f11 / Math.abs(f11));
        }

        public boolean h() {
            return this.f6761i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f6761i + ((long) this.f6763k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f6763k = a.f((int) (jCurrentAnimationTimeMillis - this.f6757e), 0, this.f6754b);
            this.f6762j = e(jCurrentAnimationTimeMillis);
            this.f6761i = jCurrentAnimationTimeMillis;
        }

        public void j(int i11) {
            this.f6754b = i11;
        }

        public void k(int i11) {
            this.f6753a = i11;
        }

        public void l(float f11, float f12) {
            this.f6755c = f11;
            this.f6756d = f12;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f6757e = jCurrentAnimationTimeMillis;
            this.f6761i = -1L;
            this.f6758f = jCurrentAnimationTimeMillis;
            this.f6762j = 0.5f;
            this.f6759g = 0;
            this.f6760h = 0;
        }
    }

    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f6750o) {
                if (aVar.f6748m) {
                    aVar.f6748m = false;
                    aVar.f6736a.m();
                }
                C0077a c0077a = a.this.f6736a;
                if (c0077a.h() || !a.this.u()) {
                    a.this.f6750o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f6749n) {
                    aVar2.f6749n = false;
                    aVar2.c();
                }
                c0077a.a();
                a.this.j(c0077a.b(), c0077a.c());
                ViewCompat.b0(a.this.f6738c, this);
            }
        }
    }

    public a(View view) {
        this.f6738c = view;
        float f11 = Resources.getSystem().getDisplayMetrics().density;
        float f12 = (int) ((1575.0f * f11) + 0.5f);
        o(f12, f12);
        float f13 = (int) ((f11 * 315.0f) + 0.5f);
        p(f13, f13);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f6735r);
        r(500);
        q(500);
    }

    private float d(int i11, float f11, float f12, float f13) {
        float fH = h(this.f6740e[i11], f12, this.f6741f[i11], f11);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f14 = this.f6744i[i11];
        float f15 = this.f6745j[i11];
        float f16 = this.f6746k[i11];
        float f17 = f14 * f13;
        return fH > 0.0f ? e(fH * f17, f15, f16) : -e((-fH) * f17, f15, f16);
    }

    static float e(float f11, float f12, float f13) {
        return f11 > f13 ? f13 : f11 < f12 ? f12 : f11;
    }

    static int f(int i11, int i12, int i13) {
        return i11 > i13 ? i13 : i11 < i12 ? i12 : i11;
    }

    private float g(float f11, float f12) {
        if (f12 == 0.0f) {
            return 0.0f;
        }
        int i11 = this.f6742g;
        if (i11 == 0 || i11 == 1) {
            if (f11 < f12) {
                if (f11 >= 0.0f) {
                    return 1.0f - (f11 / f12);
                }
                if (this.f6750o && i11 == 1) {
                    return 1.0f;
                }
            }
        } else if (i11 == 2 && f11 < 0.0f) {
            return f11 / (-f12);
        }
        return 0.0f;
    }

    private float h(float f11, float f12, float f13, float f14) {
        float interpolation;
        float fE = e(f11 * f12, 0.0f, f13);
        float fG = g(f12 - f14, fE) - g(f14, fE);
        if (fG < 0.0f) {
            interpolation = -this.f6737b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f6737b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f6748m) {
            this.f6750o = false;
        } else {
            this.f6736a.i();
        }
    }

    private void v() {
        int i11;
        if (this.f6739d == null) {
            this.f6739d = new b();
        }
        this.f6750o = true;
        this.f6748m = true;
        if (this.f6747l || (i11 = this.f6743h) <= 0) {
            this.f6739d.run();
        } else {
            ViewCompat.c0(this.f6738c, this.f6739d, i11);
        }
        this.f6747l = true;
    }

    public abstract boolean a(int i11);

    public abstract boolean b(int i11);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f6738c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i11, int i12);

    public a k(int i11) {
        this.f6743h = i11;
        return this;
    }

    public a l(int i11) {
        this.f6742g = i11;
        return this;
    }

    public a m(boolean z11) {
        if (this.f6751p && !z11) {
            i();
        }
        this.f6751p = z11;
        return this;
    }

    public a n(float f11, float f12) {
        float[] fArr = this.f6741f;
        fArr[0] = f11;
        fArr[1] = f12;
        return this;
    }

    public a o(float f11, float f12) {
        float[] fArr = this.f6746k;
        fArr[0] = f11 / 1000.0f;
        fArr[1] = f12 / 1000.0f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f6751p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f6749n = r2
            r5.f6747l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f6738c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f6738c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f6736a
            r7.l(r0, r6)
            boolean r6 = r5.f6750o
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f6752q
            if (r6 == 0) goto L61
            boolean r6 = r5.f6750o
            if (r6 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f11, float f12) {
        float[] fArr = this.f6745j;
        fArr[0] = f11 / 1000.0f;
        fArr[1] = f12 / 1000.0f;
        return this;
    }

    public a q(int i11) {
        this.f6736a.j(i11);
        return this;
    }

    public a r(int i11) {
        this.f6736a.k(i11);
        return this;
    }

    public a s(float f11, float f12) {
        float[] fArr = this.f6740e;
        fArr[0] = f11;
        fArr[1] = f12;
        return this;
    }

    public a t(float f11, float f12) {
        float[] fArr = this.f6744i;
        fArr[0] = f11 / 1000.0f;
        fArr[1] = f12 / 1000.0f;
        return this;
    }

    boolean u() {
        C0077a c0077a = this.f6736a;
        int iF = c0077a.f();
        int iD = c0077a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
