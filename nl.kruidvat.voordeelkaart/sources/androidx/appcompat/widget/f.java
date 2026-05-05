package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: AppCompatCheckedTextViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final CheckedTextView f3541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f3542b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f3543c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3544d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3545e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3546f;

    f(@NonNull CheckedTextView checkedTextView) {
        this.f3541a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f3541a);
        if (drawableA != null) {
            if (this.f3544d || this.f3545e) {
                Drawable drawableMutate = f7.a.r(drawableA).mutate();
                if (this.f3544d) {
                    f7.a.o(drawableMutate, this.f3542b);
                }
                if (this.f3545e) {
                    f7.a.p(drawableMutate, this.f3543c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f3541a.getDrawableState());
                }
                this.f3541a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f3542b;
    }

    PorterDuff.Mode c() {
        return this.f3543c;
    }

    void d(AttributeSet attributeSet, int i11) {
        int i12;
        int iN;
        int iN2;
        Context context = this.f3541a.getContext();
        int[] iArr = h0.j.P0;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        CheckedTextView checkedTextView = this.f3541a;
        ViewCompat.h0(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, s0VarV.r(), i11, 0);
        try {
            int i13 = h0.j.R0;
            if (!s0VarV.s(i13) || (iN2 = s0VarV.n(i13, 0)) == 0) {
                i12 = h0.j.Q0;
                if (s0VarV.s(i12) && (iN = s0VarV.n(i12, 0)) != 0) {
                    CheckedTextView checkedTextView2 = this.f3541a;
                    checkedTextView2.setCheckMarkDrawable(i0.a.b(checkedTextView2.getContext(), iN));
                }
            } else {
                try {
                    CheckedTextView checkedTextView3 = this.f3541a;
                    checkedTextView3.setCheckMarkDrawable(i0.a.b(checkedTextView3.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    i12 = h0.j.Q0;
                    if (s0VarV.s(i12)) {
                        CheckedTextView checkedTextView22 = this.f3541a;
                        checkedTextView22.setCheckMarkDrawable(i0.a.b(checkedTextView22.getContext(), iN));
                    }
                }
            }
            int i14 = h0.j.S0;
            if (s0VarV.s(i14)) {
                androidx.core.widget.b.b(this.f3541a, s0VarV.c(i14));
            }
            int i15 = h0.j.T0;
            if (s0VarV.s(i15)) {
                androidx.core.widget.b.c(this.f3541a, b0.e(s0VarV.k(i15, -1), null));
            }
            s0VarV.x();
        } catch (Throwable th2) {
            s0VarV.x();
            throw th2;
        }
    }

    void e() {
        if (this.f3546f) {
            this.f3546f = false;
        } else {
            this.f3546f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f3542b = colorStateList;
        this.f3544d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f3543c = mode;
        this.f3545e = true;
        a();
    }
}
