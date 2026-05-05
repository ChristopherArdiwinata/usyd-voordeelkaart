package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.s0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: EndCompoundLayout.java */
/* JADX INFO: loaded from: classes4.dex */
class r extends LinearLayout {
    private AccessibilityManager.TouchExplorationStateChangeListener A;
    private final TextWatcher B;
    private final TextInputLayout.g C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f18432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final FrameLayout f18433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final CheckableImageButton f18434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f18435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PorterDuff.Mode f18436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnLongClickListener f18437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final CheckableImageButton f18438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f18439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f18440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashSet<TextInputLayout.h> f18441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f18442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f18443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private ImageView.ScaleType f18445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnLongClickListener f18446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f18447p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final TextView f18448q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18449r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private EditText f18450x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AccessibilityManager f18451y;

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class a extends com.google.android.material.internal.v {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.v, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            r.this.m().b(charSequence, i11, i12, i13);
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(@NonNull TextInputLayout textInputLayout) {
            if (r.this.f18450x == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.f18450x != null) {
                r.this.f18450x.removeTextChangedListener(r.this.B);
                if (r.this.f18450x.getOnFocusChangeListener() == r.this.m().e()) {
                    r.this.f18450x.setOnFocusChangeListener(null);
                }
            }
            r.this.f18450x = textInputLayout.getEditText();
            if (r.this.f18450x != null) {
                r.this.f18450x.addTextChangedListener(r.this.B);
            }
            r.this.m().n(r.this.f18450x);
            r rVar = r.this;
            rVar.h0(rVar.m());
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.M();
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<s> f18455a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f18456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f18458d;

        d(r rVar, s0 s0Var) {
            this.f18456b = rVar;
            this.f18457c = s0Var.n(xr.l.f88239s7, 0);
            this.f18458d = s0Var.n(xr.l.R7, 0);
        }

        private s b(int i11) {
            if (i11 == -1) {
                return new g(this.f18456b);
            }
            if (i11 == 0) {
                return new w(this.f18456b);
            }
            if (i11 == 1) {
                return new y(this.f18456b, this.f18458d);
            }
            if (i11 == 2) {
                return new f(this.f18456b);
            }
            if (i11 == 3) {
                return new p(this.f18456b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i11);
        }

        s c(int i11) {
            s sVar = this.f18455a.get(i11);
            if (sVar != null) {
                return sVar;
            }
            s sVarB = b(i11);
            this.f18455a.append(i11, sVarB);
            return sVarB;
        }
    }

    r(TextInputLayout textInputLayout, s0 s0Var) {
        super(textInputLayout.getContext());
        this.f18440i = 0;
        this.f18441j = new LinkedHashSet<>();
        this.B = new a();
        b bVar = new b();
        this.C = bVar;
        this.f18451y = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f18432a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f18433b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonI = i(this, layoutInflaterFrom, xr.g.f87945f0);
        this.f18434c = checkableImageButtonI;
        CheckableImageButton checkableImageButtonI2 = i(frameLayout, layoutInflaterFrom, xr.g.f87943e0);
        this.f18438g = checkableImageButtonI2;
        this.f18439h = new d(this, s0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f18448q = appCompatTextView;
        C(s0Var);
        B(s0Var);
        D(s0Var);
        frameLayout.addView(checkableImageButtonI2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonI);
        textInputLayout.j(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(s0 s0Var) {
        int i11 = xr.l.S7;
        if (!s0Var.s(i11)) {
            int i12 = xr.l.f88275w7;
            if (s0Var.s(i12)) {
                this.f18442k = ns.c.b(getContext(), s0Var, i12);
            }
            int i13 = xr.l.f88284x7;
            if (s0Var.s(i13)) {
                this.f18443l = com.google.android.material.internal.z.m(s0Var.k(i13, -1), null);
            }
        }
        int i14 = xr.l.f88257u7;
        if (s0Var.s(i14)) {
            U(s0Var.k(i14, 0));
            int i15 = xr.l.f88230r7;
            if (s0Var.s(i15)) {
                Q(s0Var.p(i15));
            }
            O(s0Var.a(xr.l.f88221q7, true));
        } else if (s0Var.s(i11)) {
            int i16 = xr.l.T7;
            if (s0Var.s(i16)) {
                this.f18442k = ns.c.b(getContext(), s0Var, i16);
            }
            int i17 = xr.l.U7;
            if (s0Var.s(i17)) {
                this.f18443l = com.google.android.material.internal.z.m(s0Var.k(i17, -1), null);
            }
            U(s0Var.a(i11, false) ? 1 : 0);
            Q(s0Var.p(xr.l.Q7));
        }
        T(s0Var.f(xr.l.f88248t7, getResources().getDimensionPixelSize(xr.e.f87897k0)));
        int i18 = xr.l.f88266v7;
        if (s0Var.s(i18)) {
            X(t.b(s0Var.k(i18, -1)));
        }
    }

    private void C(s0 s0Var) {
        int i11 = xr.l.C7;
        if (s0Var.s(i11)) {
            this.f18435d = ns.c.b(getContext(), s0Var, i11);
        }
        int i12 = xr.l.D7;
        if (s0Var.s(i12)) {
            this.f18436e = com.google.android.material.internal.z.m(s0Var.k(i12, -1), null);
        }
        int i13 = xr.l.B7;
        if (s0Var.s(i13)) {
            c0(s0Var.g(i13));
        }
        this.f18434c.setContentDescription(getResources().getText(xr.j.f88007f));
        this.f18434c.setImportantForAccessibility(2);
        this.f18434c.setClickable(false);
        this.f18434c.setPressable(false);
        this.f18434c.setCheckable(false);
        this.f18434c.setFocusable(false);
    }

    private void D(s0 s0Var) {
        this.f18448q.setVisibility(8);
        this.f18448q.setId(xr.g.f87957l0);
        this.f18448q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f18448q.setAccessibilityLiveRegion(1);
        q0(s0Var.n(xr.l.f88152j8, 0));
        int i11 = xr.l.f88162k8;
        if (s0Var.s(i11)) {
            r0(s0Var.c(i11));
        }
        p0(s0Var.p(xr.l.f88142i8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.A;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f18451y) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.A == null || this.f18451y == null || !isAttachedToWindow()) {
            return;
        }
        this.f18451y.addTouchExplorationStateChangeListener(this.A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(s sVar) {
        if (this.f18450x == null) {
            return;
        }
        if (sVar.e() != null) {
            this.f18450x.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.f18438g.setOnFocusChangeListener(sVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i11) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(xr.i.f87981e, viewGroup, false);
        checkableImageButton.setId(i11);
        t.e(checkableImageButton);
        if (ns.c.g(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    private void j(int i11) {
        Iterator<TextInputLayout.h> it = this.f18441j.iterator();
        while (it.hasNext()) {
            it.next().a(this.f18432a, i11);
        }
    }

    private void s0(@NonNull s sVar) {
        sVar.s();
        this.A = sVar.h();
        g();
    }

    private int t(s sVar) {
        int i11 = this.f18439h.f18457c;
        return i11 == 0 ? sVar.d() : i11;
    }

    private void t0(@NonNull s sVar) {
        M();
        this.A = null;
        sVar.u();
    }

    private void u0(boolean z11) {
        if (!z11 || n() == null) {
            t.a(this.f18432a, this.f18438g, this.f18442k, this.f18443l);
            return;
        }
        Drawable drawableMutate = f7.a.r(n()).mutate();
        drawableMutate.setTint(this.f18432a.getErrorCurrentTextColors());
        this.f18438g.setImageDrawable(drawableMutate);
    }

    private void v0() {
        this.f18433b.setVisibility((this.f18438g.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.f18447p == null || this.f18449r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.f18434c.setVisibility(s() != null && this.f18432a.O() && this.f18432a.d0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f18432a.p0();
    }

    private void y0() {
        int visibility = this.f18448q.getVisibility();
        int i11 = (this.f18447p == null || this.f18449r) ? 8 : 0;
        if (visibility != i11) {
            m().q(i11 == 0);
        }
        v0();
        this.f18448q.setVisibility(i11);
        this.f18432a.p0();
    }

    boolean A() {
        return this.f18440i != 0;
    }

    boolean E() {
        return A() && this.f18438g.isChecked();
    }

    boolean F() {
        return this.f18433b.getVisibility() == 0 && this.f18438g.getVisibility() == 0;
    }

    boolean G() {
        return this.f18434c.getVisibility() == 0;
    }

    void H(boolean z11) {
        this.f18449r = z11;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f18432a.d0());
        }
    }

    void J() {
        t.d(this.f18432a, this.f18438g, this.f18442k);
    }

    void K() {
        t.d(this.f18432a, this.f18434c, this.f18435d);
    }

    void L(boolean z11) {
        boolean z12;
        boolean zIsActivated;
        boolean zIsChecked;
        s sVarM = m();
        boolean z13 = true;
        if (!sVarM.l() || (zIsChecked = this.f18438g.isChecked()) == sVarM.m()) {
            z12 = false;
        } else {
            this.f18438g.setChecked(!zIsChecked);
            z12 = true;
        }
        if (!sVarM.j() || (zIsActivated = this.f18438g.isActivated()) == sVarM.k()) {
            z13 = z12;
        } else {
            N(!zIsActivated);
        }
        if (z11 || z13) {
            J();
        }
    }

    void N(boolean z11) {
        this.f18438g.setActivated(z11);
    }

    void O(boolean z11) {
        this.f18438g.setCheckable(z11);
    }

    void P(int i11) {
        Q(i11 != 0 ? getResources().getText(i11) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f18438g.setContentDescription(charSequence);
        }
    }

    void R(int i11) {
        S(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    void S(Drawable drawable) {
        this.f18438g.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f18432a, this.f18438g, this.f18442k, this.f18443l);
            J();
        }
    }

    void T(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i11 != this.f18444m) {
            this.f18444m = i11;
            t.g(this.f18438g, i11);
            t.g(this.f18434c, i11);
        }
    }

    void U(int i11) {
        if (this.f18440i == i11) {
            return;
        }
        t0(m());
        int i12 = this.f18440i;
        this.f18440i = i11;
        j(i12);
        a0(i11 != 0);
        s sVarM = m();
        R(t(sVarM));
        P(sVarM.c());
        O(sVarM.l());
        if (!sVarM.i(this.f18432a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f18432a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i11);
        }
        s0(sVarM);
        V(sVarM.f());
        EditText editText = this.f18450x;
        if (editText != null) {
            sVarM.n(editText);
            h0(sVarM);
        }
        t.a(this.f18432a, this.f18438g, this.f18442k, this.f18443l);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        t.h(this.f18438g, onClickListener, this.f18446o);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.f18446o = onLongClickListener;
        t.i(this.f18438g, onLongClickListener);
    }

    void X(@NonNull ImageView.ScaleType scaleType) {
        this.f18445n = scaleType;
        t.j(this.f18438g, scaleType);
        t.j(this.f18434c, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.f18442k != colorStateList) {
            this.f18442k = colorStateList;
            t.a(this.f18432a, this.f18438g, colorStateList, this.f18443l);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.f18443l != mode) {
            this.f18443l = mode;
            t.a(this.f18432a, this.f18438g, this.f18442k, mode);
        }
    }

    void a0(boolean z11) {
        if (F() != z11) {
            this.f18438g.setVisibility(z11 ? 0 : 8);
            v0();
            x0();
            this.f18432a.p0();
        }
    }

    void b0(int i11) {
        c0(i11 != 0 ? i0.a.b(getContext(), i11) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.f18434c.setImageDrawable(drawable);
        w0();
        t.a(this.f18432a, this.f18434c, this.f18435d, this.f18436e);
    }

    void d0(View.OnClickListener onClickListener) {
        t.h(this.f18434c, onClickListener, this.f18437f);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.f18437f = onLongClickListener;
        t.i(this.f18434c, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.f18435d != colorStateList) {
            this.f18435d = colorStateList;
            t.a(this.f18432a, this.f18434c, colorStateList, this.f18436e);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.f18436e != mode) {
            this.f18436e = mode;
            t.a(this.f18432a, this.f18434c, this.f18435d, mode);
        }
    }

    void h() {
        this.f18438g.performClick();
        this.f18438g.jumpDrawablesToCurrentState();
    }

    void i0(int i11) {
        j0(i11 != 0 ? getResources().getText(i11) : null);
    }

    void j0(CharSequence charSequence) {
        this.f18438g.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.f18434c;
        }
        if (A() && F()) {
            return this.f18438g;
        }
        return null;
    }

    void k0(int i11) {
        l0(i11 != 0 ? i0.a.b(getContext(), i11) : null);
    }

    CharSequence l() {
        return this.f18438g.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.f18438g.setImageDrawable(drawable);
    }

    s m() {
        return this.f18439h.c(this.f18440i);
    }

    void m0(boolean z11) {
        if (z11 && this.f18440i != 1) {
            U(1);
        } else {
            if (z11) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.f18438g.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.f18442k = colorStateList;
        t.a(this.f18432a, this.f18438g, colorStateList, this.f18443l);
    }

    int o() {
        return this.f18444m;
    }

    void o0(PorterDuff.Mode mode) {
        this.f18443l = mode;
        t.a(this.f18432a, this.f18438g, this.f18442k, mode);
    }

    int p() {
        return this.f18440i;
    }

    void p0(CharSequence charSequence) {
        this.f18447p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f18448q.setText(charSequence);
        y0();
    }

    @NonNull
    ImageView.ScaleType q() {
        return this.f18445n;
    }

    void q0(int i11) {
        androidx.core.widget.m.m(this.f18448q, i11);
    }

    CheckableImageButton r() {
        return this.f18438g;
    }

    void r0(@NonNull ColorStateList colorStateList) {
        this.f18448q.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.f18434c.getDrawable();
    }

    CharSequence u() {
        return this.f18438g.getContentDescription();
    }

    Drawable v() {
        return this.f18438g.getDrawable();
    }

    CharSequence w() {
        return this.f18447p;
    }

    ColorStateList x() {
        return this.f18448q.getTextColors();
    }

    void x0() {
        if (this.f18432a.f18340e == null) {
            return;
        }
        this.f18448q.setPaddingRelative(getContext().getResources().getDimensionPixelSize(xr.e.N), this.f18432a.f18340e.getPaddingTop(), (F() || G()) ? 0 : this.f18432a.f18340e.getPaddingEnd(), this.f18432a.f18340e.getPaddingBottom());
    }

    int y() {
        return getPaddingEnd() + this.f18448q.getPaddingEnd() + ((F() || G()) ? this.f18438g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f18438g.getLayoutParams()).getMarginStart() : 0);
    }

    TextView z() {
        return this.f18448q;
    }
}
