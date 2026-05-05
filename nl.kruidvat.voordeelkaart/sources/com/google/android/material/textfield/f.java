package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class f extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f18397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f18398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f18399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f18400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f18401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f18402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f18403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f18404l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f18405m;

    /* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.f18460b.a0(true);
        }
    }

    /* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f18460b.a0(false);
        }
    }

    f(@NonNull r rVar) {
        super(rVar);
        this.f18402j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.v(this.f18390a, view);
            }
        };
        this.f18403k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                f fVar = this.f18392a;
                fVar.A(fVar.E());
            }
        };
        Context context = rVar.getContext();
        int i11 = xr.c.O;
        this.f18397e = ls.j.f(context, i11, 100);
        this.f18398f = ls.j.f(rVar.getContext(), i11, 150);
        this.f18399g = ls.j.g(rVar.getContext(), xr.c.T, yr.b.f91153a);
        this.f18400h = ls.j.g(rVar.getContext(), xr.c.S, yr.b.f91156d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z11) {
        boolean z12 = this.f18460b.F() == z11;
        if (z11 && !this.f18404l.isRunning()) {
            this.f18405m.cancel();
            this.f18404l.start();
            if (z12) {
                this.f18404l.end();
                return;
            }
            return;
        }
        if (z11) {
            return;
        }
        this.f18404l.cancel();
        this.f18405m.start();
        if (z12) {
            this.f18405m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f18399g);
        valueAnimatorOfFloat.setDuration(this.f18397e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.x(this.f18393a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f18400h);
        valueAnimatorOfFloat.setDuration(this.f18398f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.y(this.f18396a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f18404l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f18404l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f18405m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f18401i;
        if (editText != null) {
            return (editText.hasFocus() || this.f18462d.hasFocus()) && this.f18401i.getText().length() > 0;
        }
        return false;
    }

    public static /* synthetic */ void v(f fVar, View view) {
        EditText editText = fVar.f18401i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        fVar.r();
    }

    public static /* synthetic */ void x(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        fVar.f18462d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fVar.f18462d.setScaleX(fFloatValue);
        fVar.f18462d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.s
    void a(@NonNull Editable editable) {
        if (this.f18460b.w() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return xr.j.f88006e;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return xr.f.f87932k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f18403k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f18402j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener g() {
        return this.f18403k;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f18401i = editText;
        this.f18459a.setEndIconVisible(E());
    }

    @Override // com.google.android.material.textfield.s
    void q(boolean z11) {
        if (this.f18460b.w() == null) {
            return;
        }
        A(z11);
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f18401i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18395a.A(true);
                }
            });
        }
    }
}
