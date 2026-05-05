package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IndicatorViewController.java */
/* JADX INFO: loaded from: classes4.dex */
final class u {
    private ColorStateList A;
    private Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f18466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f18467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TimeInterpolator f18468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f18469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final TextInputLayout f18470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f18471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f18473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f18474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f18475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f18476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f18478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f18480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f18481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f18482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f18483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f18484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f18485w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f18487y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f18488z;

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f18489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f18490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f18491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f18492d;

        a(int i11, TextView textView, int i12, TextView textView2) {
            this.f18489a = i11;
            this.f18490b = textView;
            this.f18491c = i12;
            this.f18492d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f18476n = this.f18489a;
            u.this.f18474l = null;
            TextView textView = this.f18490b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f18491c == 1 && u.this.f18480r != null) {
                    u.this.f18480r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f18492d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f18492d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f18492d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f18492d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f18470h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f18469g = context;
        this.f18470h = textInputLayout;
        this.f18475m = context.getResources().getDimensionPixelSize(xr.e.f87890h);
        int i11 = xr.c.P;
        this.f18463a = ls.j.f(context, i11, 217);
        this.f18464b = ls.j.f(context, xr.c.L, 167);
        this.f18465c = ls.j.f(context, i11, 167);
        int i12 = xr.c.R;
        this.f18466d = ls.j.g(context, i12, yr.b.f91156d);
        TimeInterpolator timeInterpolator = yr.b.f91153a;
        this.f18467e = ls.j.g(context, i12, timeInterpolator);
        this.f18468f = ls.j.g(context, xr.c.T, timeInterpolator);
    }

    private void D(int i11, int i12) {
        TextView textViewM;
        TextView textViewM2;
        if (i11 == i12) {
            return;
        }
        if (i12 != 0 && (textViewM2 = m(i12)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i11 != 0 && (textViewM = m(i11)) != null) {
            textViewM.setVisibility(4);
            if (i11 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f18476n = i12;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(@NonNull ViewGroup viewGroup, int i11) {
        if (i11 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, @NonNull CharSequence charSequence) {
        if (this.f18470h.isLaidOut() && this.f18470h.isEnabled()) {
            return (this.f18477o == this.f18476n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void S(int i11, int i12, boolean z11) {
        u uVar;
        if (i11 == i12) {
            return;
        }
        if (z11) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f18474l = animatorSet;
            ArrayList arrayList = new ArrayList();
            uVar = this;
            uVar.i(arrayList, this.f18486x, this.f18487y, 2, i11, i12);
            uVar.i(arrayList, uVar.f18479q, uVar.f18480r, 1, i11, i12);
            yr.c.a(animatorSet, arrayList);
            animatorSet.addListener(uVar.new a(i12, m(i11), i11, m(i12)));
            animatorSet.start();
        } else {
            uVar = this;
            D(i11, i12);
        }
        uVar.f18470h.q0();
        uVar.f18470h.w0(z11);
        uVar.f18470h.C0();
    }

    private boolean g() {
        return (this.f18471i == null || this.f18470h.getEditText() == null) ? false : true;
    }

    private void i(@NonNull List<Animator> list, boolean z11, TextView textView, int i11, int i12, int i13) {
        if (textView == null || !z11) {
            return;
        }
        if (i11 == i13 || i11 == i12) {
            ObjectAnimator objectAnimatorJ = j(textView, i13 == i11);
            if (i11 == i13 && i12 != 0) {
                objectAnimatorJ.setStartDelay(this.f18465c);
            }
            list.add(objectAnimatorJ);
            if (i13 != i11 || i12 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f18465c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z11 ? this.f18464b : this.f18465c);
        objectAnimatorOfFloat.setInterpolator(z11 ? this.f18467e : this.f18468f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f18475m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f18463a);
        objectAnimatorOfFloat.setInterpolator(this.f18466d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i11) {
        if (i11 == 1) {
            return this.f18480r;
        }
        if (i11 != 2) {
            return null;
        }
        return this.f18487y;
    }

    private int v(boolean z11, int i11, int i12) {
        return z11 ? this.f18469g.getResources().getDimensionPixelSize(i11) : i12;
    }

    private boolean y(int i11) {
        return (i11 != 1 || this.f18480r == null || TextUtils.isEmpty(this.f18478p)) ? false : true;
    }

    boolean A() {
        return this.f18479q;
    }

    boolean B() {
        return this.f18486x;
    }

    void C(TextView textView, int i11) {
        FrameLayout frameLayout;
        if (this.f18471i == null) {
            return;
        }
        if (!z(i11) || (frameLayout = this.f18473k) == null) {
            this.f18471i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i12 = this.f18472j - 1;
        this.f18472j = i12;
        O(this.f18471i, i12);
    }

    void E(int i11) {
        this.f18482t = i11;
        TextView textView = this.f18480r;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i11);
        }
    }

    void F(CharSequence charSequence) {
        this.f18481s = charSequence;
        TextView textView = this.f18480r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void G(boolean z11) {
        if (this.f18479q == z11) {
            return;
        }
        h();
        if (z11) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f18469g);
            this.f18480r = appCompatTextView;
            appCompatTextView.setId(xr.g.f87949h0);
            this.f18480r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f18480r.setTypeface(typeface);
            }
            H(this.f18483u);
            I(this.f18484v);
            F(this.f18481s);
            E(this.f18482t);
            this.f18480r.setVisibility(4);
            e(this.f18480r, 0);
        } else {
            w();
            C(this.f18480r, 0);
            this.f18480r = null;
            this.f18470h.q0();
            this.f18470h.C0();
        }
        this.f18479q = z11;
    }

    void H(int i11) {
        this.f18483u = i11;
        TextView textView = this.f18480r;
        if (textView != null) {
            this.f18470h.c0(textView, i11);
        }
    }

    void I(ColorStateList colorStateList) {
        this.f18484v = colorStateList;
        TextView textView = this.f18480r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(int i11) {
        this.f18488z = i11;
        TextView textView = this.f18487y;
        if (textView != null) {
            androidx.core.widget.m.m(textView, i11);
        }
    }

    void K(boolean z11) {
        if (this.f18486x == z11) {
            return;
        }
        h();
        if (z11) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f18469g);
            this.f18487y = appCompatTextView;
            appCompatTextView.setId(xr.g.f87951i0);
            this.f18487y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f18487y.setTypeface(typeface);
            }
            this.f18487y.setVisibility(4);
            this.f18487y.setAccessibilityLiveRegion(1);
            J(this.f18488z);
            L(this.A);
            e(this.f18487y, 1);
            this.f18487y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f18487y, 1);
            this.f18487y = null;
            this.f18470h.q0();
            this.f18470h.C0();
        }
        this.f18486x = z11;
    }

    void L(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f18487y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            M(this.f18480r, typeface);
            M(this.f18487y, typeface);
        }
    }

    void Q(CharSequence charSequence) {
        h();
        this.f18478p = charSequence;
        this.f18480r.setText(charSequence);
        int i11 = this.f18476n;
        if (i11 != 1) {
            this.f18477o = 1;
        }
        S(i11, this.f18477o, P(this.f18480r, charSequence));
    }

    void R(CharSequence charSequence) {
        h();
        this.f18485w = charSequence;
        this.f18487y.setText(charSequence);
        int i11 = this.f18476n;
        if (i11 != 2) {
            this.f18477o = 2;
        }
        S(i11, this.f18477o, P(this.f18487y, charSequence));
    }

    void e(TextView textView, int i11) {
        if (this.f18471i == null && this.f18473k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f18469g);
            this.f18471i = linearLayout;
            linearLayout.setOrientation(0);
            this.f18470h.addView(this.f18471i, -1, -2);
            this.f18473k = new FrameLayout(this.f18469g);
            this.f18471i.addView(this.f18473k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f18470h.getEditText() != null) {
                f();
            }
        }
        if (z(i11)) {
            this.f18473k.setVisibility(0);
            this.f18473k.addView(textView);
        } else {
            this.f18471i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f18471i.setVisibility(0);
        this.f18472j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f18470h.getEditText();
            boolean zG = ns.c.g(this.f18469g);
            LinearLayout linearLayout = this.f18471i;
            int i11 = xr.e.L;
            linearLayout.setPaddingRelative(v(zG, i11, editText.getPaddingStart()), v(zG, xr.e.M, this.f18469g.getResources().getDimensionPixelSize(xr.e.K)), v(zG, i11, editText.getPaddingEnd()), 0);
        }
    }

    void h() {
        Animator animator = this.f18474l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return y(this.f18477o);
    }

    int n() {
        return this.f18482t;
    }

    CharSequence o() {
        return this.f18481s;
    }

    CharSequence p() {
        return this.f18478p;
    }

    int q() {
        TextView textView = this.f18480r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f18480r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f18485w;
    }

    View t() {
        return this.f18487y;
    }

    int u() {
        TextView textView = this.f18487y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void w() {
        this.f18478p = null;
        h();
        if (this.f18476n == 1) {
            if (!this.f18486x || TextUtils.isEmpty(this.f18485w)) {
                this.f18477o = 0;
            } else {
                this.f18477o = 2;
            }
        }
        S(this.f18476n, this.f18477o, P(this.f18480r, ""));
    }

    void x() {
        h();
        int i11 = this.f18476n;
        if (i11 == 2) {
            this.f18477o = 0;
        }
        S(i11, this.f18477o, P(this.f18487y, ""));
    }

    boolean z(int i11) {
        return i11 == 0 || i11 == 1;
    }
}
