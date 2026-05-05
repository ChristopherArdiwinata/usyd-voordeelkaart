package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;

/* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class n extends k<ObjectAnimator> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Property<n, Float> f18093i = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f18094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t8.b f18095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f18096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f18099h;

    /* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            n nVar = n.this;
            nVar.f18097f = (nVar.f18097f + 1) % n.this.f18096e.f17981e.length;
            n.this.f18098g = true;
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    class b extends Property<n, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(n nVar) {
            return Float.valueOf(nVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(n nVar, Float f11) {
            nVar.r(f11.floatValue());
        }
    }

    public n(@NonNull p pVar) {
        super(3);
        this.f18097f = 1;
        this.f18096e = pVar;
        this.f18095d = new t8.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f18099h;
    }

    private void o() {
        if (this.f18094c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f18093i, 0.0f, 1.0f);
            this.f18094c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f18096e.f17990n * 333.0f));
            this.f18094c.setInterpolator(null);
            this.f18094c.setRepeatCount(-1);
            this.f18094c.addListener(new a());
        }
    }

    private void p() {
        if (!this.f18098g || this.f18079b.get(1).f18067b >= 1.0f) {
            return;
        }
        this.f18079b.get(2).f18068c = this.f18079b.get(1).f18068c;
        this.f18079b.get(1).f18068c = this.f18079b.get(0).f18068c;
        this.f18079b.get(0).f18068c = this.f18096e.f17981e[this.f18097f];
        this.f18098g = false;
    }

    private void s() {
        o();
        this.f18094c.setDuration((long) (this.f18096e.f17990n * 333.0f));
    }

    private void t(int i11) {
        this.f18079b.get(0).f18066a = 0.0f;
        float fB = b(i11, 0, 667);
        j.a aVar = this.f18079b.get(0);
        j.a aVar2 = this.f18079b.get(1);
        float interpolation = this.f18095d.getInterpolation(fB);
        aVar2.f18066a = interpolation;
        aVar.f18067b = interpolation;
        j.a aVar3 = this.f18079b.get(1);
        j.a aVar4 = this.f18079b.get(2);
        float interpolation2 = this.f18095d.getInterpolation(fB + 0.49925038f);
        aVar4.f18066a = interpolation2;
        aVar3.f18067b = interpolation2;
        this.f18079b.get(2).f18067b = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.k
    public void a() {
        ObjectAnimator objectAnimator = this.f18094c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.k
    public void c() {
        s();
        q();
    }

    @Override // com.google.android.material.progressindicator.k
    public void g() {
        o();
        q();
        this.f18094c.start();
    }

    void q() {
        this.f18098g = true;
        this.f18097f = 1;
        for (j.a aVar : this.f18079b) {
            com.google.android.material.progressindicator.b bVar = this.f18096e;
            aVar.f18068c = bVar.f17981e[0];
            aVar.f18069d = bVar.f17985i / 2;
        }
    }

    void r(float f11) {
        this.f18099h = f11;
        t((int) (f11 * 333.0f));
        p();
        this.f18078a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.k
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.k
    public void h() {
    }

    @Override // com.google.android.material.progressindicator.k
    public void d(androidx.vectordrawable.graphics.drawable.b bVar) {
    }
}
