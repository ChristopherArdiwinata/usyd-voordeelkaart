package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final CompoundButton f3574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f3575b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f3576c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3577d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3578e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3579f;

    g(@NonNull CompoundButton compoundButton) {
        this.f3574a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f3574a);
        if (drawableA != null) {
            if (this.f3577d || this.f3578e) {
                Drawable drawableMutate = f7.a.r(drawableA).mutate();
                if (this.f3577d) {
                    f7.a.o(drawableMutate, this.f3575b);
                }
                if (this.f3578e) {
                    f7.a.p(drawableMutate, this.f3576c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f3574a.getDrawableState());
                }
                this.f3574a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f3575b;
    }

    PorterDuff.Mode c() {
        return this.f3576c;
    }

    void d(AttributeSet attributeSet, int i11) {
        int i12;
        int iN;
        int iN2;
        Context context = this.f3574a.getContext();
        int[] iArr = h0.j.U0;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        CompoundButton compoundButton = this.f3574a;
        ViewCompat.h0(compoundButton, compoundButton.getContext(), iArr, attributeSet, s0VarV.r(), i11, 0);
        try {
            int i13 = h0.j.W0;
            if (!s0VarV.s(i13) || (iN2 = s0VarV.n(i13, 0)) == 0) {
                i12 = h0.j.V0;
                if (s0VarV.s(i12) && (iN = s0VarV.n(i12, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f3574a;
                    compoundButton2.setButtonDrawable(i0.a.b(compoundButton2.getContext(), iN));
                }
            } else {
                try {
                    CompoundButton compoundButton3 = this.f3574a;
                    compoundButton3.setButtonDrawable(i0.a.b(compoundButton3.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    i12 = h0.j.V0;
                    if (s0VarV.s(i12)) {
                        CompoundButton compoundButton22 = this.f3574a;
                        compoundButton22.setButtonDrawable(i0.a.b(compoundButton22.getContext(), iN));
                    }
                }
            }
            int i14 = h0.j.X0;
            if (s0VarV.s(i14)) {
                androidx.core.widget.c.d(this.f3574a, s0VarV.c(i14));
            }
            int i15 = h0.j.Y0;
            if (s0VarV.s(i15)) {
                androidx.core.widget.c.e(this.f3574a, b0.e(s0VarV.k(i15, -1), null));
            }
            s0VarV.x();
        } catch (Throwable th2) {
            s0VarV.x();
            throw th2;
        }
    }

    void e() {
        if (this.f3579f) {
            this.f3579f = false;
        } else {
            this.f3579f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f3575b = colorStateList;
        this.f3577d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f3576c = mode;
        this.f3578e = true;
        a();
    }
}
