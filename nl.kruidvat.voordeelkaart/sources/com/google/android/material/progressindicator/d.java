package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;

/* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends k<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f18003k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f18004l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f18005m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property<d, Float> f18006n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property<d, Float> f18007o = new C0259d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f18008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f18009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t8.b f18010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f18011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f18013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f18014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f18015j;

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            d dVar = d.this;
            dVar.f18012g = (dVar.f18012g + 4) % d.this.f18011f.f17981e.length;
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            d.this.a();
            d dVar = d.this;
            androidx.vectordrawable.graphics.drawable.b bVar = dVar.f18015j;
            if (bVar != null) {
                bVar.b(dVar.f18078a);
            }
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class c extends Property<d, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(d dVar) {
            return Float.valueOf(dVar.o());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Float f11) {
            dVar.t(f11.floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularIndeterminateAdvanceAnimatorDelegate.java */
    class C0259d extends Property<d, Float> {
        C0259d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(d dVar) {
            return Float.valueOf(dVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Float f11) {
            dVar.u(f11.floatValue());
        }
    }

    public d(@NonNull g gVar) {
        super(1);
        this.f18012g = 0;
        this.f18015j = null;
        this.f18011f = gVar;
        this.f18010e = new t8.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float o() {
        return this.f18013h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f18014i;
    }

    private void q() {
        if (this.f18008c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f18006n, 0.0f, 1.0f);
            this.f18008c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f18011f.f17990n * 5400.0f));
            this.f18008c.setInterpolator(null);
            this.f18008c.setRepeatCount(-1);
            this.f18008c.addListener(new a());
        }
        if (this.f18009d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f18007o, 0.0f, 1.0f);
            this.f18009d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f18011f.f17990n * 333.0f));
            this.f18009d.setInterpolator(this.f18010e);
            this.f18009d.addListener(new b());
        }
    }

    private void r(int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            float fB = b(i11, f18005m[i12], 333);
            if (fB > 0.0f && fB < 1.0f) {
                int i13 = i12 + this.f18012g;
                int[] iArr = this.f18011f.f17981e;
                int length = i13 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i14 = iArr[length];
                int i15 = iArr[length2];
                this.f18079b.get(0).f18068c = yr.d.b().evaluate(this.f18010e.getInterpolation(fB), Integer.valueOf(i14), Integer.valueOf(i15)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(float f11) {
        this.f18014i = f11;
    }

    private void v() {
        q();
        this.f18008c.setDuration((long) (this.f18011f.f17990n * 5400.0f));
        this.f18009d.setDuration((long) (this.f18011f.f17990n * 333.0f));
    }

    private void w(int i11) {
        j.a aVar = this.f18079b.get(0);
        float f11 = this.f18013h;
        aVar.f18066a = (f11 * 1520.0f) - 20.0f;
        aVar.f18067b = f11 * 1520.0f;
        for (int i12 = 0; i12 < 4; i12++) {
            aVar.f18067b += this.f18010e.getInterpolation(b(i11, f18003k[i12], 667)) * 250.0f;
            aVar.f18066a += this.f18010e.getInterpolation(b(i11, f18004l[i12], 667)) * 250.0f;
        }
        float f12 = aVar.f18066a;
        float f13 = aVar.f18067b;
        aVar.f18066a = (f12 + ((f13 - f12) * this.f18014i)) / 360.0f;
        aVar.f18067b = f13 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.k
    void a() {
        ObjectAnimator objectAnimator = this.f18008c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.k
    public void c() {
        v();
        s();
    }

    @Override // com.google.android.material.progressindicator.k
    public void d(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        this.f18015j = bVar;
    }

    @Override // com.google.android.material.progressindicator.k
    void f() {
        ObjectAnimator objectAnimator = this.f18009d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f18078a.isVisible()) {
            this.f18009d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void g() {
        q();
        s();
        this.f18008c.start();
    }

    @Override // com.google.android.material.progressindicator.k
    public void h() {
        this.f18015j = null;
    }

    void s() {
        this.f18012g = 0;
        this.f18079b.get(0).f18068c = this.f18011f.f17981e[0];
        this.f18014i = 0.0f;
    }

    void t(float f11) {
        this.f18013h = f11;
        int i11 = (int) (f11 * 5400.0f);
        w(i11);
        r(i11);
        this.f18078a.invalidateSelf();
    }
}
