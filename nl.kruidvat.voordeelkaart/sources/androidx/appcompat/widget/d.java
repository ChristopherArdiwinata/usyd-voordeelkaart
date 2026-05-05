package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f3517a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f3520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q0 f3521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q0 f3522f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3519c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f3518b = h.b();

    d(@NonNull View view) {
        this.f3517a = view;
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f3522f == null) {
            this.f3522f = new q0();
        }
        q0 q0Var = this.f3522f;
        q0Var.a();
        ColorStateList colorStateListR = ViewCompat.r(this.f3517a);
        if (colorStateListR != null) {
            q0Var.f3699d = true;
            q0Var.f3696a = colorStateListR;
        }
        PorterDuff.Mode modeS = ViewCompat.s(this.f3517a);
        if (modeS != null) {
            q0Var.f3698c = true;
            q0Var.f3697b = modeS;
        }
        if (!q0Var.f3699d && !q0Var.f3698c) {
            return false;
        }
        h.i(drawable, q0Var, this.f3517a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f3520d != null;
    }

    void b() {
        Drawable background = this.f3517a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            q0 q0Var = this.f3521e;
            if (q0Var != null) {
                h.i(background, q0Var, this.f3517a.getDrawableState());
                return;
            }
            q0 q0Var2 = this.f3520d;
            if (q0Var2 != null) {
                h.i(background, q0Var2, this.f3517a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        q0 q0Var = this.f3521e;
        if (q0Var != null) {
            return q0Var.f3696a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        q0 q0Var = this.f3521e;
        if (q0Var != null) {
            return q0Var.f3697b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i11) {
        Context context = this.f3517a.getContext();
        int[] iArr = h0.j.Y3;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        View view = this.f3517a;
        ViewCompat.h0(view, view.getContext(), iArr, attributeSet, s0VarV.r(), i11, 0);
        try {
            int i12 = h0.j.Z3;
            if (s0VarV.s(i12)) {
                this.f3519c = s0VarV.n(i12, -1);
                ColorStateList colorStateListF = this.f3518b.f(this.f3517a.getContext(), this.f3519c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i13 = h0.j.f33252a4;
            if (s0VarV.s(i13)) {
                ViewCompat.n0(this.f3517a, s0VarV.c(i13));
            }
            int i14 = h0.j.f33258b4;
            if (s0VarV.s(i14)) {
                ViewCompat.o0(this.f3517a, b0.e(s0VarV.k(i14, -1), null));
            }
            s0VarV.x();
        } catch (Throwable th2) {
            s0VarV.x();
            throw th2;
        }
    }

    void f(Drawable drawable) {
        this.f3519c = -1;
        h(null);
        b();
    }

    void g(int i11) {
        this.f3519c = i11;
        h hVar = this.f3518b;
        h(hVar != null ? hVar.f(this.f3517a.getContext(), i11) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f3520d == null) {
                this.f3520d = new q0();
            }
            q0 q0Var = this.f3520d;
            q0Var.f3696a = colorStateList;
            q0Var.f3699d = true;
        } else {
            this.f3520d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f3521e == null) {
            this.f3521e = new q0();
        }
        q0 q0Var = this.f3521e;
        q0Var.f3696a = colorStateList;
        q0Var.f3699d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f3521e == null) {
            this.f3521e = new q0();
        }
        q0 q0Var = this.f3521e;
        q0Var.f3697b = mode;
        q0Var.f3698c = true;
        b();
    }
}
