package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import d7.h;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final TextView f3717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q0 f3718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q0 f3719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f3720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q0 f3721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q0 f3722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q0 f3723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q0 f3724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final x f3725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3726j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3727k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f3728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3729m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f3734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f3735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3736c;

        b(TextView textView, Typeface typeface, int i11) {
            this.f3734a = textView;
            this.f3735b = typeface;
            this.f3736c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3734a.setTypeface(this.f3735b, this.f3736c);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i11, int i12, int i13, int i14) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
        }

        static void c(TextView textView, int[] iArr, int i11) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class e {
        static Typeface a(Typeface typeface, int i11, boolean z11) {
            return Typeface.create(typeface, i11, z11);
        }
    }

    w(@NonNull TextView textView) {
        this.f3717a = textView;
        this.f3725i = new x(textView);
    }

    private void B(int i11, float f11) {
        this.f3725i.t(i11, f11);
    }

    private void C(Context context, s0 s0Var) {
        String strO;
        this.f3726j = s0Var.k(h0.j.f33269d3, this.f3726j);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int iK = s0Var.k(h0.j.f33317m3, -1);
            this.f3727k = iK;
            if (iK != -1) {
                this.f3726j &= 2;
            }
        }
        int i12 = h0.j.f33312l3;
        if (!s0Var.s(i12) && !s0Var.s(h0.j.f33322n3)) {
            int i13 = h0.j.f33263c3;
            if (s0Var.s(i13)) {
                this.f3729m = false;
                int iK2 = s0Var.k(i13, 1);
                if (iK2 == 1) {
                    this.f3728l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f3728l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f3728l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f3728l = null;
        int i14 = h0.j.f33322n3;
        if (s0Var.s(i14)) {
            i12 = i14;
        }
        int i15 = this.f3727k;
        int i16 = this.f3726j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = s0Var.j(i12, this.f3726j, new a(i15, i16, new WeakReference(this.f3717a)));
                if (typefaceJ != null) {
                    if (i11 < 28 || this.f3727k == -1) {
                        this.f3728l = typefaceJ;
                    } else {
                        this.f3728l = e.a(Typeface.create(typefaceJ, 0), this.f3727k, (this.f3726j & 2) != 0);
                    }
                }
                this.f3729m = this.f3728l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f3728l != null || (strO = s0Var.o(i12)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f3727k == -1) {
            this.f3728l = Typeface.create(strO, this.f3726j);
        } else {
            this.f3728l = e.a(Typeface.create(strO, 0), this.f3727k, (this.f3726j & 2) != 0);
        }
    }

    private void a(Drawable drawable, q0 q0Var) {
        if (drawable == null || q0Var == null) {
            return;
        }
        h.i(drawable, q0Var, this.f3717a.getDrawableState());
    }

    private static q0 d(Context context, h hVar, int i11) {
        ColorStateList colorStateListF = hVar.f(context, i11);
        if (colorStateListF == null) {
            return null;
        }
        q0 q0Var = new q0();
        q0Var.f3699d = true;
        q0Var.f3696a = colorStateListF;
        return q0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f3717a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f3717a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f3717a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f3717a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f3717a.getCompoundDrawables();
        TextView textView2 = this.f3717a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        q0 q0Var = this.f3724h;
        this.f3718b = q0Var;
        this.f3719c = q0Var;
        this.f3720d = q0Var;
        this.f3721e = q0Var;
        this.f3722f = q0Var;
        this.f3723g = q0Var;
    }

    void A(int i11, float f11) {
        if (d1.f3525c || l()) {
            return;
        }
        B(i11, f11);
    }

    void b() {
        if (this.f3718b != null || this.f3719c != null || this.f3720d != null || this.f3721e != null) {
            Drawable[] compoundDrawables = this.f3717a.getCompoundDrawables();
            a(compoundDrawables[0], this.f3718b);
            a(compoundDrawables[1], this.f3719c);
            a(compoundDrawables[2], this.f3720d);
            a(compoundDrawables[3], this.f3721e);
        }
        if (this.f3722f == null && this.f3723g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f3717a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f3722f);
        a(compoundDrawablesRelative[2], this.f3723g);
    }

    void c() {
        this.f3725i.a();
    }

    int e() {
        return this.f3725i.f();
    }

    int f() {
        return this.f3725i.g();
    }

    int g() {
        return this.f3725i.h();
    }

    int[] h() {
        return this.f3725i.i();
    }

    int i() {
        return this.f3725i.j();
    }

    ColorStateList j() {
        q0 q0Var = this.f3724h;
        if (q0Var != null) {
            return q0Var.f3696a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        q0 q0Var = this.f3724h;
        if (q0Var != null) {
            return q0Var.f3697b;
        }
        return null;
    }

    boolean l() {
        return this.f3725i.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void m(android.util.AttributeSet r19, int r20) {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.w.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f3729m) {
            this.f3728l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f3726j));
                } else {
                    textView.setTypeface(typeface, this.f3726j);
                }
            }
        }
    }

    void o(boolean z11, int i11, int i12, int i13, int i14) {
        if (d1.f3525c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i11) {
        String strO;
        s0 s0VarT = s0.t(context, i11, h0.j.f33251a3);
        int i12 = h0.j.f33332p3;
        if (s0VarT.s(i12)) {
            s(s0VarT.a(i12, false));
        }
        int i13 = Build.VERSION.SDK_INT;
        int i14 = h0.j.f33257b3;
        if (s0VarT.s(i14) && s0VarT.f(i14, -1) == 0) {
            this.f3717a.setTextSize(0, 0.0f);
        }
        C(context, s0VarT);
        if (i13 >= 26) {
            int i15 = h0.j.f33327o3;
            if (s0VarT.s(i15) && (strO = s0VarT.o(i15)) != null) {
                d.d(this.f3717a, strO);
            }
        }
        s0VarT.x();
        Typeface typeface = this.f3728l;
        if (typeface != null) {
            this.f3717a.setTypeface(typeface, this.f3726j);
        }
    }

    void r(@NonNull TextView textView, InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        q7.c.f(editorInfo, textView.getText());
    }

    void s(boolean z11) {
        this.f3717a.setAllCaps(z11);
    }

    void t(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        this.f3725i.p(i11, i12, i13, i14);
    }

    void u(@NonNull int[] iArr, int i11) throws IllegalArgumentException {
        this.f3725i.q(iArr, i11);
    }

    void v(int i11) {
        this.f3725i.r(i11);
    }

    void w(ColorStateList colorStateList) {
        if (this.f3724h == null) {
            this.f3724h = new q0();
        }
        q0 q0Var = this.f3724h;
        q0Var.f3696a = colorStateList;
        q0Var.f3699d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f3724h == null) {
            this.f3724h = new q0();
        }
        q0 q0Var = this.f3724h;
        q0Var.f3697b = mode;
        q0Var.f3698c = mode != null;
        z();
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f3732c;

        a(int i11, int i12, WeakReference weakReference) {
            this.f3730a = i11;
            this.f3731b = i12;
            this.f3732c = weakReference;
        }

        @Override // d7.h.e
        public void g(@NonNull Typeface typeface) {
            int i11;
            if (Build.VERSION.SDK_INT >= 28 && (i11 = this.f3730a) != -1) {
                typeface = e.a(typeface, i11, (this.f3731b & 2) != 0);
            }
            w.this.n(this.f3732c, typeface);
        }

        @Override // d7.h.e
        public void f(int i11) {
        }
    }
}
