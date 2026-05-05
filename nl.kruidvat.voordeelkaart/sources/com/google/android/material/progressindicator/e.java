package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;

/* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class e extends k<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final TimeInterpolator f18018k = yr.b.f91154b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f18019l = {0, 1500, 3000, 4500};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f18020m = {0.1f, 0.87f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property<e, Float> f18021n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property<e, Float> f18022o = new d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f18023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f18024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f18025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f18026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f18028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f18029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f18030j;

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            e eVar = e.this;
            eVar.f18027g = (eVar.f18027g + e.f18019l.length) % e.this.f18026f.f17981e.length;
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            e.this.a();
            e eVar = e.this;
            androidx.vectordrawable.graphics.drawable.b bVar = eVar.f18030j;
            if (bVar != null) {
                bVar.b(eVar.f18078a);
            }
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class c extends Property<e, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(eVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f11) {
            eVar.u(f11.floatValue());
        }
    }

    /* JADX INFO: compiled from: CircularIndeterminateRetreatAnimatorDelegate.java */
    class d extends Property<e, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(eVar.q());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f11) {
            eVar.v(f11.floatValue());
        }
    }

    public e(@NonNull Context context, @NonNull g gVar) {
        super(1);
        this.f18027g = 0;
        this.f18030j = null;
        this.f18026f = gVar;
        this.f18025e = ls.j.g(context, xr.c.U, f18018k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f18028h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.f18029i;
    }

    private void r() {
        if (this.f18023c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f18021n, 0.0f, 1.0f);
            this.f18023c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f18026f.f17990n * 6000.0f));
            this.f18023c.setInterpolator(null);
            this.f18023c.setRepeatCount(-1);
            this.f18023c.addListener(new a());
        }
        if (this.f18024d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f18022o, 0.0f, 1.0f);
            this.f18024d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f18026f.f17990n * 500.0f));
            this.f18024d.addListener(new b());
        }
    }

    private void s(int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = f18019l;
            if (i12 >= iArr.length) {
                return;
            }
            float fB = b(i11, iArr[i12], 100);
            if (fB >= 0.0f && fB <= 1.0f) {
                int i13 = i12 + this.f18027g;
                int[] iArr2 = this.f18026f.f17981e;
                int length = i13 % iArr2.length;
                int length2 = (length + 1) % iArr2.length;
                int i14 = iArr2[length];
                int i15 = iArr2[length2];
                this.f18079b.get(0).f18068c = yr.d.b().evaluate(this.f18025e.getInterpolation(fB), Integer.valueOf(i14), Integer.valueOf(i15)).intValue();
                return;
            }
            i12++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(float f11) {
        this.f18029i = f11;
    }

    private void w() {
        r();
        this.f18023c.setDuration((long) (this.f18026f.f17990n * 6000.0f));
        this.f18024d.setDuration((long) (this.f18026f.f17990n * 500.0f));
    }

    private void x(int i11) {
        j.a aVar = this.f18079b.get(0);
        float f11 = this.f18028h * 1080.0f;
        float interpolation = 0.0f;
        for (int i12 : f18019l) {
            interpolation += this.f18025e.getInterpolation(b(i11, i12, 500)) * 90.0f;
        }
        aVar.f18072g = f11 + interpolation;
        float interpolation2 = this.f18025e.getInterpolation(b(i11, 0, 3000)) - this.f18025e.getInterpolation(b(i11, 3000, 3000));
        aVar.f18066a = 0.0f;
        float[] fArr = f18020m;
        float fE = ks.a.e(fArr[0], fArr[1], interpolation2);
        aVar.f18067b = fE;
        float f12 = this.f18029i;
        if (f12 > 0.0f) {
            aVar.f18067b = fE * (1.0f - f12);
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void a() {
        ObjectAnimator objectAnimator = this.f18023c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.k
    public void c() {
        w();
        t();
    }

    @Override // com.google.android.material.progressindicator.k
    public void d(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        this.f18030j = bVar;
    }

    @Override // com.google.android.material.progressindicator.k
    void f() {
        ObjectAnimator objectAnimator = this.f18024d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f18078a.isVisible()) {
            this.f18024d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void g() {
        r();
        t();
        this.f18023c.start();
    }

    @Override // com.google.android.material.progressindicator.k
    public void h() {
        this.f18030j = null;
    }

    void t() {
        this.f18027g = 0;
        this.f18079b.get(0).f18068c = this.f18026f.f17981e[0];
        this.f18029i = 0.0f;
    }

    void u(float f11) {
        this.f18028h = f11;
        int i11 = (int) (f11 * 6000.0f);
        x(i11);
        s(i11);
        this.f18078a.invalidateSelf();
    }
}
