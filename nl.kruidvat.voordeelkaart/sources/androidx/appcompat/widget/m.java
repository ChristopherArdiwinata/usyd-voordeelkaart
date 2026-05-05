package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ImageView f3650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q0 f3651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q0 f3652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f3653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3654e = 0;

    public m(@NonNull ImageView imageView) {
        this.f3650a = imageView;
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f3653d == null) {
            this.f3653d = new q0();
        }
        q0 q0Var = this.f3653d;
        q0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.i.a(this.f3650a);
        if (colorStateListA != null) {
            q0Var.f3699d = true;
            q0Var.f3696a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.i.b(this.f3650a);
        if (modeB != null) {
            q0Var.f3698c = true;
            q0Var.f3697b = modeB;
        }
        if (!q0Var.f3699d && !q0Var.f3698c) {
            return false;
        }
        h.i(drawable, q0Var, this.f3650a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f3651b != null;
    }

    void b() {
        if (this.f3650a.getDrawable() != null) {
            this.f3650a.getDrawable().setLevel(this.f3654e);
        }
    }

    void c() {
        Drawable drawable = this.f3650a.getDrawable();
        if (drawable != null) {
            b0.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            q0 q0Var = this.f3652c;
            if (q0Var != null) {
                h.i(drawable, q0Var, this.f3650a.getDrawableState());
                return;
            }
            q0 q0Var2 = this.f3651b;
            if (q0Var2 != null) {
                h.i(drawable, q0Var2, this.f3650a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        q0 q0Var = this.f3652c;
        if (q0Var != null) {
            return q0Var.f3696a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        q0 q0Var = this.f3652c;
        if (q0Var != null) {
            return q0Var.f3697b;
        }
        return null;
    }

    boolean f() {
        return !(this.f3650a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i11) {
        int iN;
        Context context = this.f3650a.getContext();
        int[] iArr = h0.j.P;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        ImageView imageView = this.f3650a;
        ViewCompat.h0(imageView, imageView.getContext(), iArr, attributeSet, s0VarV.r(), i11, 0);
        try {
            Drawable drawable = this.f3650a.getDrawable();
            if (drawable == null && (iN = s0VarV.n(h0.j.Q, -1)) != -1 && (drawable = i0.a.b(this.f3650a.getContext(), iN)) != null) {
                this.f3650a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                b0.b(drawable);
            }
            int i12 = h0.j.R;
            if (s0VarV.s(i12)) {
                androidx.core.widget.i.c(this.f3650a, s0VarV.c(i12));
            }
            int i13 = h0.j.S;
            if (s0VarV.s(i13)) {
                androidx.core.widget.i.d(this.f3650a, b0.e(s0VarV.k(i13, -1), null));
            }
            s0VarV.x();
        } catch (Throwable th2) {
            s0VarV.x();
            throw th2;
        }
    }

    void h(@NonNull Drawable drawable) {
        this.f3654e = drawable.getLevel();
    }

    public void i(int i11) {
        if (i11 != 0) {
            Drawable drawableB = i0.a.b(this.f3650a.getContext(), i11);
            if (drawableB != null) {
                b0.b(drawableB);
            }
            this.f3650a.setImageDrawable(drawableB);
        } else {
            this.f3650a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f3652c == null) {
            this.f3652c = new q0();
        }
        q0 q0Var = this.f3652c;
        q0Var.f3696a = colorStateList;
        q0Var.f3699d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f3652c == null) {
            this.f3652c = new q0();
        }
        q0 q0Var = this.f3652c;
        q0Var.f3697b = mode;
        q0Var.f3698c = true;
        c();
    }
}
