package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.s0;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: classes4.dex */
class z extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f18511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f18512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f18513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckableImageButton f18514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f18515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PorterDuff.Mode f18516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private ImageView.ScaleType f18518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnLongClickListener f18519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18520j;

    z(TextInputLayout textInputLayout, s0 s0Var) {
        super(textInputLayout.getContext());
        this.f18511a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(xr.i.f87982f, (ViewGroup) this, false);
        this.f18514d = checkableImageButton;
        t.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f18512b = appCompatTextView;
        j(s0Var);
        i(s0Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void C() {
        int i11 = (this.f18513c == null || this.f18520j) ? 8 : 0;
        setVisibility((this.f18514d.getVisibility() == 0 || i11 == 0) ? 0 : 8);
        this.f18512b.setVisibility(i11);
        this.f18511a.p0();
    }

    private void i(s0 s0Var) {
        this.f18512b.setVisibility(8);
        this.f18512b.setId(xr.g.f87955k0);
        this.f18512b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f18512b.setAccessibilityLiveRegion(1);
        o(s0Var.n(xr.l.Z7, 0));
        int i11 = xr.l.f88062a8;
        if (s0Var.s(i11)) {
            p(s0Var.c(i11));
        }
        n(s0Var.p(xr.l.Y7));
    }

    private void j(s0 s0Var) {
        if (ns.c.g(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.f18514d.getLayoutParams()).setMarginEnd(0);
        }
        u(null);
        v(null);
        int i11 = xr.l.f88122g8;
        if (s0Var.s(i11)) {
            this.f18515e = ns.c.b(getContext(), s0Var, i11);
        }
        int i12 = xr.l.f88132h8;
        if (s0Var.s(i12)) {
            this.f18516f = com.google.android.material.internal.z.m(s0Var.k(i12, -1), null);
        }
        int i13 = xr.l.f88092d8;
        if (s0Var.s(i13)) {
            s(s0Var.g(i13));
            int i14 = xr.l.f88082c8;
            if (s0Var.s(i14)) {
                r(s0Var.p(i14));
            }
            q(s0Var.a(xr.l.f88072b8, true));
        }
        t(s0Var.f(xr.l.f88102e8, getResources().getDimensionPixelSize(xr.e.f87897k0)));
        int i15 = xr.l.f88112f8;
        if (s0Var.s(i15)) {
            w(t.b(s0Var.k(i15, -1)));
        }
    }

    void A(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.f18512b.getVisibility() != 0) {
            accessibilityNodeInfoCompat.e1(this.f18514d);
        } else {
            accessibilityNodeInfoCompat.K0(this.f18512b);
            accessibilityNodeInfoCompat.e1(this.f18512b);
        }
    }

    void B() {
        EditText editText = this.f18511a.f18340e;
        if (editText == null) {
            return;
        }
        this.f18512b.setPaddingRelative(k() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(xr.e.N), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f18513c;
    }

    ColorStateList b() {
        return this.f18512b.getTextColors();
    }

    int c() {
        return getPaddingStart() + this.f18512b.getPaddingStart() + (k() ? this.f18514d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f18514d.getLayoutParams()).getMarginEnd() : 0);
    }

    @NonNull
    TextView d() {
        return this.f18512b;
    }

    CharSequence e() {
        return this.f18514d.getContentDescription();
    }

    Drawable f() {
        return this.f18514d.getDrawable();
    }

    int g() {
        return this.f18517g;
    }

    @NonNull
    ImageView.ScaleType h() {
        return this.f18518h;
    }

    boolean k() {
        return this.f18514d.getVisibility() == 0;
    }

    void l(boolean z11) {
        this.f18520j = z11;
        C();
    }

    void m() {
        t.d(this.f18511a, this.f18514d, this.f18515e);
    }

    void n(CharSequence charSequence) {
        this.f18513c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f18512b.setText(charSequence);
        C();
    }

    void o(int i11) {
        androidx.core.widget.m.m(this.f18512b, i11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        B();
    }

    void p(@NonNull ColorStateList colorStateList) {
        this.f18512b.setTextColor(colorStateList);
    }

    void q(boolean z11) {
        this.f18514d.setCheckable(z11);
    }

    void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f18514d.setContentDescription(charSequence);
        }
    }

    void s(Drawable drawable) {
        this.f18514d.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f18511a, this.f18514d, this.f18515e, this.f18516f);
            z(true);
            m();
        } else {
            z(false);
            u(null);
            v(null);
            r(null);
        }
    }

    void t(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i11 != this.f18517g) {
            this.f18517g = i11;
            t.g(this.f18514d, i11);
        }
    }

    void u(View.OnClickListener onClickListener) {
        t.h(this.f18514d, onClickListener, this.f18519i);
    }

    void v(View.OnLongClickListener onLongClickListener) {
        this.f18519i = onLongClickListener;
        t.i(this.f18514d, onLongClickListener);
    }

    void w(@NonNull ImageView.ScaleType scaleType) {
        this.f18518h = scaleType;
        t.j(this.f18514d, scaleType);
    }

    void x(ColorStateList colorStateList) {
        if (this.f18515e != colorStateList) {
            this.f18515e = colorStateList;
            t.a(this.f18511a, this.f18514d, colorStateList, this.f18516f);
        }
    }

    void y(PorterDuff.Mode mode) {
        if (this.f18516f != mode) {
            this.f18516f = mode;
            t.a(this.f18511a, this.f18514d, this.f18515e, mode);
        }
    }

    void z(boolean z11) {
        if (k() != z11) {
            this.f18514d.setVisibility(z11 ? 0 : 8);
            B();
            C();
        }
    }
}
