package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;
import java.util.Iterator;

/* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class o extends k<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f18101k = {533, 567, 850, 750};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f18102l = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Property<o, Float> f18103m = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f18104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f18105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator[] f18106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f18107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f18110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f18111j;

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            o oVar = o.this;
            oVar.f18108g = (oVar.f18108g + 1) % o.this.f18107f.f17981e.length;
            o.this.f18109h = true;
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            o.this.a();
            o oVar = o.this;
            androidx.vectordrawable.graphics.drawable.b bVar = oVar.f18111j;
            if (bVar != null) {
                bVar.b(oVar.f18078a);
            }
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class c extends Property<o, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(o oVar) {
            return Float.valueOf(oVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(o oVar, Float f11) {
            oVar.r(f11.floatValue());
        }
    }

    public o(@NonNull Context context, @NonNull p pVar) {
        super(2);
        this.f18108g = 0;
        this.f18111j = null;
        this.f18107f = pVar;
        this.f18106e = new Interpolator[]{androidx.vectordrawable.graphics.drawable.d.a(context, xr.a.f87816a), androidx.vectordrawable.graphics.drawable.d.a(context, xr.a.f87817b), androidx.vectordrawable.graphics.drawable.d.a(context, xr.a.f87818c), androidx.vectordrawable.graphics.drawable.d.a(context, xr.a.f87819d)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f18110i;
    }

    private void o() {
        if (this.f18104c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f18103m, 0.0f, 1.0f);
            this.f18104c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f18107f.f17990n * 1800.0f));
            this.f18104c.setInterpolator(null);
            this.f18104c.setRepeatCount(-1);
            this.f18104c.addListener(new a());
        }
        if (this.f18105d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f18103m, 1.0f);
            this.f18105d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f18107f.f17990n * 1800.0f));
            this.f18105d.setInterpolator(null);
            this.f18105d.addListener(new b());
        }
    }

    private void p() {
        if (this.f18109h) {
            Iterator<j.a> it = this.f18079b.iterator();
            while (it.hasNext()) {
                it.next().f18068c = this.f18107f.f17981e[this.f18108g];
            }
            this.f18109h = false;
        }
    }

    private void s() {
        o();
        this.f18104c.setDuration((long) (this.f18107f.f17990n * 1800.0f));
        this.f18105d.setDuration((long) (this.f18107f.f17990n * 1800.0f));
    }

    private void t(int i11) {
        for (int i12 = 0; i12 < this.f18079b.size(); i12++) {
            j.a aVar = this.f18079b.get(i12);
            int[] iArr = f18102l;
            int i13 = i12 * 2;
            int i14 = iArr[i13];
            int[] iArr2 = f18101k;
            aVar.f18066a = h7.a.a(this.f18106e[i13].getInterpolation(b(i11, i14, iArr2[i13])), 0.0f, 1.0f);
            int i15 = i13 + 1;
            aVar.f18067b = h7.a.a(this.f18106e[i15].getInterpolation(b(i11, iArr[i15], iArr2[i15])), 0.0f, 1.0f);
        }
    }

    @Override // com.google.android.material.progressindicator.k
    public void a() {
        ObjectAnimator objectAnimator = this.f18104c;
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
    public void d(@NonNull androidx.vectordrawable.graphics.drawable.b bVar) {
        this.f18111j = bVar;
    }

    @Override // com.google.android.material.progressindicator.k
    public void f() {
        ObjectAnimator objectAnimator = this.f18105d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (this.f18078a.isVisible()) {
            this.f18105d.setFloatValues(this.f18110i, 1.0f);
            this.f18105d.setDuration((long) ((1.0f - this.f18110i) * 1800.0f));
            this.f18105d.start();
        }
    }

    @Override // com.google.android.material.progressindicator.k
    public void g() {
        o();
        q();
        this.f18104c.start();
    }

    @Override // com.google.android.material.progressindicator.k
    public void h() {
        this.f18111j = null;
    }

    void q() {
        this.f18108g = 0;
        Iterator<j.a> it = this.f18079b.iterator();
        while (it.hasNext()) {
            it.next().f18068c = this.f18107f.f17981e[0];
        }
    }

    void r(float f11) {
        this.f18110i = f11;
        t((int) (f11 * 1800.0f));
        p();
        this.f18078a.invalidateSelf();
    }
}
