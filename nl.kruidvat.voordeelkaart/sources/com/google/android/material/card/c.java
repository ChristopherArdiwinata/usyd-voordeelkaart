package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import e2.d;
import ls.j;
import qs.e;
import qs.f;
import qs.h;
import qs.k;
import qs.l;
import xr.g;

/* JADX INFO: compiled from: MaterialCardViewHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final double f17376y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Drawable f17377z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final com.google.android.material.card.a f17378a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final h f17380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final h f17381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f17386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f17387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f17388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f17389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l f17390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f17391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f17392o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayerDrawable f17393p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f17394q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f17396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ValueAnimator f17397t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TimeInterpolator f17398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f17399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f17400w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Rect f17379b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17395r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f17401x = 0.0f;

    /* JADX INFO: compiled from: MaterialCardViewHelper.java */
    class a extends InsetDrawable {
        a(Drawable drawable, int i11, int i12, int i13, int i14) {
            super(drawable, i11, i12, i13, i14);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        f17377z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public c(@NonNull com.google.android.material.card.a aVar, AttributeSet attributeSet, int i11, int i12) {
        this.f17378a = aVar;
        h hVar = new h(aVar.getContext(), attributeSet, i11, i12);
        this.f17380c = hVar;
        hVar.W(aVar.getContext());
        hVar.p0(-12303292);
        l.b bVarW = hVar.K().w();
        TypedArray typedArrayObtainStyledAttributes = aVar.getContext().obtainStyledAttributes(attributeSet, d.f24691a, i11, e2.c.f24690a);
        int i13 = d.f24695e;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            bVarW.o(typedArrayObtainStyledAttributes.getDimension(i13, 0.0f));
        }
        this.f17381d = new h();
        W(bVarW.m());
        this.f17398u = j.g(aVar.getContext(), xr.c.T, yr.b.f91153a);
        this.f17399v = j.f(aVar.getContext(), xr.c.N, 300);
        this.f17400w = j.f(aVar.getContext(), xr.c.M, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    @NonNull
    private Drawable B(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f17378a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(f());
            iCeil = (int) Math.ceil(e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean E() {
        return (this.f17384g & 80) == 80;
    }

    private boolean F() {
        return (this.f17384g & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(c cVar, ValueAnimator valueAnimator) {
        cVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        cVar.f17387j.setAlpha((int) (255.0f * fFloatValue));
        cVar.f17401x = fFloatValue;
    }

    private boolean a0() {
        return this.f17378a.getPreventCornerOverlap() && !g();
    }

    private boolean b0() {
        return this.f17378a.getPreventCornerOverlap() && g() && this.f17378a.getUseCompatPadding();
    }

    private float c() {
        return Math.max(Math.max(d(this.f17390m.q(), this.f17380c.P()), d(this.f17390m.s(), this.f17380c.Q())), Math.max(d(this.f17390m.k(), this.f17380c.y()), d(this.f17390m.i(), this.f17380c.x())));
    }

    private boolean c0() {
        if (this.f17378a.isClickable()) {
            return true;
        }
        View view = this.f17378a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    private float d(e eVar, float f11) {
        if (eVar instanceof k) {
            return (float) ((1.0d - f17376y) * ((double) f11));
        }
        if (eVar instanceof f) {
            return f11 / 2.0f;
        }
        return 0.0f;
    }

    private float e() {
        return this.f17378a.getMaxCardElevation() + (b0() ? c() : 0.0f);
    }

    private float f() {
        return (this.f17378a.getMaxCardElevation() * 1.5f) + (b0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.f17380c.Z();
    }

    private void g0(Drawable drawable) {
        if (this.f17378a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f17378a.getForeground()).setDrawable(drawable);
        } else {
            this.f17378a.setForeground(B(drawable));
        }
    }

    @NonNull
    private Drawable h() {
        this.f17394q = new h(this.f17390m);
        return new RippleDrawable(this.f17388k, null, this.f17394q);
    }

    private void i0() {
        Drawable drawable = this.f17392o;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.f17388k);
        }
    }

    @NonNull
    private Drawable r() {
        if (this.f17392o == null) {
            this.f17392o = h();
        }
        if (this.f17393p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f17392o, this.f17381d, this.f17387j});
            this.f17393p = layerDrawable;
            layerDrawable.setId(2, g.D);
        }
        return this.f17393p;
    }

    private float t() {
        if (this.f17378a.getPreventCornerOverlap() && this.f17378a.getUseCompatPadding()) {
            return (float) ((1.0d - f17376y) * ((double) this.f17378a.getCardViewRadius()));
        }
        return 0.0f;
    }

    @NonNull
    Rect A() {
        return this.f17379b;
    }

    boolean C() {
        return this.f17395r;
    }

    boolean D() {
        return this.f17396s;
    }

    void G(@NonNull TypedArray typedArray) {
        ColorStateList colorStateListA = ns.c.a(this.f17378a.getContext(), typedArray, xr.l.f88168l4);
        this.f17391n = colorStateListA;
        if (colorStateListA == null) {
            this.f17391n = ColorStateList.valueOf(-1);
        }
        this.f17385h = typedArray.getDimensionPixelSize(xr.l.f88178m4, 0);
        boolean z11 = typedArray.getBoolean(xr.l.f88088d4, false);
        this.f17396s = z11;
        this.f17378a.setLongClickable(z11);
        this.f17389l = ns.c.a(this.f17378a.getContext(), typedArray, xr.l.f88148j4);
        O(ns.c.d(this.f17378a.getContext(), typedArray, xr.l.f88108f4));
        R(typedArray.getDimensionPixelSize(xr.l.f88138i4, 0));
        Q(typedArray.getDimensionPixelSize(xr.l.f88128h4, 0));
        this.f17384g = typedArray.getInteger(xr.l.f88118g4, 8388661);
        ColorStateList colorStateListA2 = ns.c.a(this.f17378a.getContext(), typedArray, xr.l.f88158k4);
        this.f17388k = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f17388k = ColorStateList.valueOf(gs.a.d(this.f17378a, h0.a.f33127x));
        }
        K(ns.c.a(this.f17378a.getContext(), typedArray, xr.l.f88098e4));
        i0();
        f0();
        j0();
        this.f17378a.setBackgroundInternal(B(this.f17380c));
        Drawable drawableR = c0() ? r() : this.f17381d;
        this.f17386i = drawableR;
        this.f17378a.setForeground(B(drawableR));
    }

    void H(int i11, int i12) {
        int iCeil;
        int iCeil2;
        int i13;
        int i14;
        if (this.f17393p != null) {
            if (this.f17378a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(f() * 2.0f);
                iCeil2 = (int) Math.ceil(e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i15 = F() ? ((i11 - this.f17382e) - this.f17383f) - iCeil2 : this.f17382e;
            int i16 = E() ? this.f17382e : ((i12 - this.f17382e) - this.f17383f) - iCeil;
            int i17 = F() ? this.f17382e : ((i11 - this.f17382e) - this.f17383f) - iCeil2;
            int i18 = E() ? ((i12 - this.f17382e) - this.f17383f) - iCeil : this.f17382e;
            if (this.f17378a.getLayoutDirection() == 1) {
                i14 = i17;
                i13 = i15;
            } else {
                i13 = i17;
                i14 = i15;
            }
            this.f17393p.setLayerInset(2, i14, i18, i13, i16);
        }
    }

    void I(boolean z11) {
        this.f17395r = z11;
    }

    void J(ColorStateList colorStateList) {
        this.f17380c.i0(colorStateList);
    }

    void K(ColorStateList colorStateList) {
        h hVar = this.f17381d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.i0(colorStateList);
    }

    void L(boolean z11) {
        this.f17396s = z11;
    }

    public void M(boolean z11) {
        N(z11, false);
    }

    public void N(boolean z11, boolean z12) {
        Drawable drawable = this.f17387j;
        if (drawable != null) {
            if (z12) {
                b(z11);
            } else {
                drawable.setAlpha(z11 ? 255 : 0);
                this.f17401x = z11 ? 1.0f : 0.0f;
            }
        }
    }

    void O(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = f7.a.r(drawable).mutate();
            this.f17387j = drawableMutate;
            drawableMutate.setTintList(this.f17389l);
            M(this.f17378a.isChecked());
        } else {
            this.f17387j = f17377z;
        }
        LayerDrawable layerDrawable = this.f17393p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(g.D, this.f17387j);
        }
    }

    void P(int i11) {
        this.f17384g = i11;
        H(this.f17378a.getMeasuredWidth(), this.f17378a.getMeasuredHeight());
    }

    void Q(int i11) {
        this.f17382e = i11;
    }

    void R(int i11) {
        this.f17383f = i11;
    }

    void S(ColorStateList colorStateList) {
        this.f17389l = colorStateList;
        Drawable drawable = this.f17387j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    void T(float f11) {
        W(this.f17390m.x(f11));
        this.f17386i.invalidateSelf();
        if (b0() || a0()) {
            e0();
        }
        if (b0()) {
            h0();
        }
    }

    void U(float f11) {
        this.f17380c.j0(f11);
        h hVar = this.f17381d;
        if (hVar != null) {
            hVar.j0(f11);
        }
        h hVar2 = this.f17394q;
        if (hVar2 != null) {
            hVar2.j0(f11);
        }
    }

    void V(ColorStateList colorStateList) {
        this.f17388k = colorStateList;
        i0();
    }

    void W(@NonNull l lVar) {
        this.f17390m = lVar;
        this.f17380c.setShapeAppearanceModel(lVar);
        this.f17380c.o0(!r0.Z());
        h hVar = this.f17381d;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(lVar);
        }
        h hVar2 = this.f17394q;
        if (hVar2 != null) {
            hVar2.setShapeAppearanceModel(lVar);
        }
    }

    void X(ColorStateList colorStateList) {
        if (this.f17391n == colorStateList) {
            return;
        }
        this.f17391n = colorStateList;
        j0();
    }

    void Y(int i11) {
        if (i11 == this.f17385h) {
            return;
        }
        this.f17385h = i11;
        j0();
    }

    void Z(int i11, int i12, int i13, int i14) {
        this.f17379b.set(i11, i12, i13, i14);
        e0();
    }

    public void b(boolean z11) {
        float f11 = z11 ? 1.0f : 0.0f;
        float f12 = z11 ? 1.0f - this.f17401x : this.f17401x;
        ValueAnimator valueAnimator = this.f17397t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f17397t = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f17401x, f11);
        this.f17397t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                c.a(this.f17375a, valueAnimator2);
            }
        });
        this.f17397t.setInterpolator(this.f17398u);
        this.f17397t.setDuration((long) ((z11 ? this.f17399v : this.f17400w) * f12));
        this.f17397t.start();
    }

    void d0() {
        Drawable drawable = this.f17386i;
        Drawable drawableR = c0() ? r() : this.f17381d;
        this.f17386i = drawableR;
        if (drawable != drawableR) {
            g0(drawableR);
        }
    }

    void e0() {
        int iC = (int) (((a0() || b0()) ? c() : 0.0f) - t());
        com.google.android.material.card.a aVar = this.f17378a;
        Rect rect = this.f17379b;
        aVar.j(rect.left + iC, rect.top + iC, rect.right + iC, rect.bottom + iC);
    }

    void f0() {
        this.f17380c.h0(this.f17378a.getCardElevation());
    }

    void h0() {
        if (!C()) {
            this.f17378a.setBackgroundInternal(B(this.f17380c));
        }
        this.f17378a.setForeground(B(this.f17386i));
    }

    void i() {
        Drawable drawable = this.f17392o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i11 = bounds.bottom;
            this.f17392o.setBounds(bounds.left, bounds.top, bounds.right, i11 - 1);
            this.f17392o.setBounds(bounds.left, bounds.top, bounds.right, i11);
        }
    }

    @NonNull
    h j() {
        return this.f17380c;
    }

    void j0() {
        this.f17381d.t0(this.f17385h, this.f17391n);
    }

    ColorStateList k() {
        return this.f17380c.D();
    }

    ColorStateList l() {
        return this.f17381d.D();
    }

    Drawable m() {
        return this.f17387j;
    }

    int n() {
        return this.f17384g;
    }

    int o() {
        return this.f17382e;
    }

    int p() {
        return this.f17383f;
    }

    ColorStateList q() {
        return this.f17389l;
    }

    float s() {
        return this.f17380c.P();
    }

    float u() {
        return this.f17380c.E();
    }

    ColorStateList v() {
        return this.f17388k;
    }

    l w() {
        return this.f17390m;
    }

    int x() {
        ColorStateList colorStateList = this.f17391n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.f17391n;
    }

    int z() {
        return this.f17385h;
    }
}
