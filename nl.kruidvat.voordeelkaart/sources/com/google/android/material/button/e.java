package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.NonNull;
import com.google.android.material.internal.z;
import qs.h;
import qs.l;
import qs.o;
import qs.q;
import x7.j;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f17344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private l f17345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f17346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f17347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.d f17348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f17355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f17356m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f17357n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f17358o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f17359p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f17363t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LayerDrawable f17365v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f17366w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17360q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17361r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f17362s = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f17364u = true;

    e(MaterialButton materialButton, @NonNull l lVar) {
        this.f17344a = materialButton;
        this.f17345b = lVar;
    }

    private void L(int i11, int i12) {
        int paddingStart = this.f17344a.getPaddingStart();
        int paddingTop = this.f17344a.getPaddingTop();
        int paddingEnd = this.f17344a.getPaddingEnd();
        int paddingBottom = this.f17344a.getPaddingBottom();
        int i13 = this.f17351h;
        int i14 = this.f17352i;
        this.f17352i = i12;
        this.f17351h = i11;
        if (!this.f17361r) {
            M();
        }
        this.f17344a.setPaddingRelative(paddingStart, (paddingTop + i11) - i13, paddingEnd, (paddingBottom + i12) - i14);
    }

    private void M() {
        this.f17344a.setInternalBackground(a());
        h hVarG = g();
        if (hVarG != null) {
            hVarG.h0(this.f17366w);
            hVarG.setState(this.f17344a.getDrawableState());
        }
    }

    private void N() {
        h hVarG = g();
        if (hVarG != null) {
            q qVar = this.f17346c;
            if (qVar != null) {
                hVarG.r0(qVar);
            } else {
                hVarG.setShapeAppearanceModel(this.f17345b);
            }
            j jVar = this.f17347d;
            if (jVar != null) {
                hVarG.g0(jVar);
            }
        }
        h hVarP = p();
        if (hVarP != null) {
            q qVar2 = this.f17346c;
            if (qVar2 != null) {
                hVarP.r0(qVar2);
            } else {
                hVarP.setShapeAppearanceModel(this.f17345b);
            }
            j jVar2 = this.f17347d;
            if (jVar2 != null) {
                hVarP.g0(jVar2);
            }
        }
        o oVarF = f();
        if (oVarF != null) {
            oVarF.setShapeAppearanceModel(this.f17345b);
            if (oVarF instanceof h) {
                h hVar = (h) oVarF;
                q qVar3 = this.f17346c;
                if (qVar3 != null) {
                    hVar.r0(qVar3);
                }
                j jVar3 = this.f17347d;
                if (jVar3 != null) {
                    hVar.g0(jVar3);
                }
            }
        }
    }

    private void O() {
        h hVarG = g();
        h hVarP = p();
        if (hVarG != null) {
            hVarG.t0(this.f17354k, this.f17357n);
            if (hVarP != null) {
                hVarP.s0(this.f17354k, this.f17360q ? gs.a.d(this.f17344a, xr.c.f87848k) : 0);
            }
        }
    }

    @NonNull
    private InsetDrawable P(Drawable drawable) {
        return new InsetDrawable(drawable, this.f17349f, this.f17351h, this.f17350g, this.f17352i);
    }

    private Drawable a() {
        h hVar = new h(this.f17345b);
        q qVar = this.f17346c;
        if (qVar != null) {
            hVar.r0(qVar);
        }
        j jVar = this.f17347d;
        if (jVar != null) {
            hVar.g0(jVar);
        }
        h.d dVar = this.f17348e;
        if (dVar != null) {
            hVar.k0(dVar);
        }
        hVar.W(this.f17344a.getContext());
        hVar.setTintList(this.f17356m);
        PorterDuff.Mode mode = this.f17355l;
        if (mode != null) {
            hVar.setTintMode(mode);
        }
        hVar.t0(this.f17354k, this.f17357n);
        h hVar2 = new h(this.f17345b);
        q qVar2 = this.f17346c;
        if (qVar2 != null) {
            hVar2.r0(qVar2);
        }
        j jVar2 = this.f17347d;
        if (jVar2 != null) {
            hVar2.g0(jVar2);
        }
        hVar2.setTint(0);
        hVar2.s0(this.f17354k, this.f17360q ? gs.a.d(this.f17344a, xr.c.f87848k) : 0);
        h hVar3 = new h(this.f17345b);
        this.f17359p = hVar3;
        q qVar3 = this.f17346c;
        if (qVar3 != null) {
            hVar3.r0(qVar3);
        }
        j jVar3 = this.f17347d;
        if (jVar3 != null) {
            ((h) this.f17359p).g0(jVar3);
        }
        this.f17359p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(os.a.a(this.f17358o), P(new LayerDrawable(new Drawable[]{hVar2, hVar})), this.f17359p);
        this.f17365v = rippleDrawable;
        return rippleDrawable;
    }

    private h h(boolean z11) {
        LayerDrawable layerDrawable = this.f17365v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (h) ((LayerDrawable) ((InsetDrawable) this.f17365v.getDrawable(0)).getDrawable()).getDrawable(!z11 ? 1 : 0);
    }

    private h p() {
        return h(true);
    }

    public void A(int i11) {
        L(this.f17351h, i11);
    }

    public void B(int i11) {
        L(i11, this.f17352i);
    }

    void C(ColorStateList colorStateList) {
        if (this.f17358o != colorStateList) {
            this.f17358o = colorStateList;
            if (this.f17344a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.f17344a.getBackground()).setColor(os.a.a(colorStateList));
            }
        }
    }

    void D(@NonNull l lVar) {
        this.f17345b = lVar;
        this.f17346c = null;
        N();
    }

    void E(boolean z11) {
        this.f17360q = z11;
        O();
    }

    void F(@NonNull q qVar) {
        this.f17346c = qVar;
        N();
    }

    void G(ColorStateList colorStateList) {
        if (this.f17357n != colorStateList) {
            this.f17357n = colorStateList;
            O();
        }
    }

    void H(int i11) {
        if (this.f17354k != i11) {
            this.f17354k = i11;
            O();
        }
    }

    void I(ColorStateList colorStateList) {
        if (this.f17356m != colorStateList) {
            this.f17356m = colorStateList;
            if (g() != null) {
                g().setTintList(this.f17356m);
            }
        }
    }

    void J(PorterDuff.Mode mode) {
        if (this.f17355l != mode) {
            this.f17355l = mode;
            if (g() == null || this.f17355l == null) {
                return;
            }
            g().setTintMode(this.f17355l);
        }
    }

    void K(boolean z11) {
        this.f17364u = z11;
    }

    int b() {
        return this.f17353j;
    }

    j c() {
        return this.f17347d;
    }

    public int d() {
        return this.f17352i;
    }

    public int e() {
        return this.f17351h;
    }

    public o f() {
        LayerDrawable layerDrawable = this.f17365v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f17365v.getNumberOfLayers() > 2 ? (o) this.f17365v.getDrawable(2) : (o) this.f17365v.getDrawable(1);
    }

    h g() {
        return h(false);
    }

    ColorStateList i() {
        return this.f17358o;
    }

    @NonNull
    l j() {
        return this.f17345b;
    }

    q k() {
        return this.f17346c;
    }

    ColorStateList l() {
        return this.f17357n;
    }

    int m() {
        return this.f17354k;
    }

    ColorStateList n() {
        return this.f17356m;
    }

    PorterDuff.Mode o() {
        return this.f17355l;
    }

    boolean q() {
        return this.f17361r;
    }

    boolean r() {
        return this.f17363t;
    }

    boolean s() {
        return this.f17364u;
    }

    void t(@NonNull TypedArray typedArray) {
        this.f17349f = typedArray.getDimensionPixelOffset(xr.l.f88057a3, 0);
        this.f17350g = typedArray.getDimensionPixelOffset(xr.l.f88067b3, 0);
        this.f17351h = typedArray.getDimensionPixelOffset(xr.l.f88077c3, 0);
        this.f17352i = typedArray.getDimensionPixelOffset(xr.l.f88087d3, 0);
        int i11 = xr.l.f88127h3;
        if (typedArray.hasValue(i11)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i11, -1);
            this.f17353j = dimensionPixelSize;
            D(this.f17345b.x(dimensionPixelSize));
            this.f17362s = true;
        }
        this.f17354k = typedArray.getDimensionPixelSize(xr.l.f88244t3, 0);
        this.f17355l = z.m(typedArray.getInt(xr.l.f88117g3, -1), PorterDuff.Mode.SRC_IN);
        this.f17356m = ns.c.a(this.f17344a.getContext(), typedArray, xr.l.f88107f3);
        this.f17357n = ns.c.a(this.f17344a.getContext(), typedArray, xr.l.f88235s3);
        this.f17358o = ns.c.a(this.f17344a.getContext(), typedArray, xr.l.f88217q3);
        this.f17363t = typedArray.getBoolean(xr.l.f88097e3, false);
        this.f17366w = typedArray.getDimensionPixelSize(xr.l.f88137i3, 0);
        this.f17364u = typedArray.getBoolean(xr.l.f88253u3, true);
        int paddingStart = this.f17344a.getPaddingStart();
        int paddingTop = this.f17344a.getPaddingTop();
        int paddingEnd = this.f17344a.getPaddingEnd();
        int paddingBottom = this.f17344a.getPaddingBottom();
        if (typedArray.hasValue(xr.l.Y2)) {
            v();
        } else {
            M();
        }
        this.f17344a.setPaddingRelative(paddingStart + this.f17349f, paddingTop + this.f17351h, paddingEnd + this.f17350g, paddingBottom + this.f17352i);
    }

    void u(int i11) {
        if (g() != null) {
            g().setTint(i11);
        }
    }

    void v() {
        this.f17361r = true;
        this.f17344a.setSupportBackgroundTintList(this.f17356m);
        this.f17344a.setSupportBackgroundTintMode(this.f17355l);
    }

    void w(boolean z11) {
        this.f17363t = z11;
    }

    void x(int i11) {
        if (this.f17362s && this.f17353j == i11) {
            return;
        }
        this.f17353j = i11;
        this.f17362s = true;
        D(this.f17345b.x(i11));
    }

    void y(h.d dVar) {
        this.f17348e = dVar;
        h hVarG = g();
        if (hVarG != null) {
            hVarG.k0(dVar);
        }
    }

    void z(@NonNull j jVar) {
        this.f17347d = jVar;
        if (this.f17346c != null) {
            N();
        }
    }
}
