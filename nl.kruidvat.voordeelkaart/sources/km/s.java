package km;

import android.graphics.Matrix;
import android.graphics.PointF;
import hm.g0;
import java.util.Collections;
import km.a;

/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f44944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f44945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f44946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f44947e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a<PointF, PointF> f44954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a<?, PointF> f44955m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a<wm.d, wm.d> f44956n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a<Float, Float> f44957o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a<Integer, Integer> f44958p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f44959q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f44960r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f44961s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private d f44962t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f44963u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a<?, Float> f44964v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a<?, Float> f44965w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f44966x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f44943a = new Matrix();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44948f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f44949g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f44950h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f44951i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f44952j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f44953k = true;

    public s(pm.n nVar) {
        this.f44954l = nVar.c() == null ? null : nVar.c().a();
        this.f44955m = nVar.f() == null ? null : nVar.f().a();
        this.f44956n = nVar.k() == null ? null : nVar.k().a();
        this.f44957o = nVar.g() == null ? null : nVar.g().a();
        this.f44959q = nVar.l() == null ? null : nVar.l().a();
        this.f44966x = nVar.o();
        this.f44961s = nVar.h() == null ? null : nVar.h().a();
        this.f44962t = nVar.i() == null ? null : nVar.i().a();
        this.f44963u = nVar.j() == null ? null : nVar.j().a();
        if (this.f44959q != null) {
            this.f44944b = new Matrix();
            this.f44945c = new Matrix();
            this.f44946d = new Matrix();
            this.f44947e = new float[9];
        } else {
            this.f44944b = null;
            this.f44945c = null;
            this.f44946d = null;
            this.f44947e = null;
        }
        this.f44960r = nVar.m() == null ? null : nVar.m().a();
        if (nVar.e() != null) {
            this.f44958p = nVar.e().a();
        }
        if (nVar.n() != null) {
            this.f44964v = nVar.n().a();
        } else {
            this.f44964v = null;
        }
        if (nVar.d() != null) {
            this.f44965w = nVar.d().a();
        } else {
            this.f44965w = null;
        }
    }

    private void g() {
        for (int i11 = 0; i11 < 9; i11++) {
            this.f44947e[i11] = 0.0f;
        }
    }

    public void d(rm.b bVar) {
        bVar.j(this.f44958p);
        bVar.j(this.f44964v);
        bVar.j(this.f44965w);
        bVar.j(this.f44954l);
        bVar.j(this.f44955m);
        bVar.j(this.f44956n);
        bVar.j(this.f44957o);
        bVar.j(this.f44959q);
        bVar.j(this.f44960r);
        bVar.j(this.f44961s);
        bVar.j(this.f44962t);
        bVar.j(this.f44963u);
    }

    public void e(a.b bVar) {
        a<Integer, Integer> aVar = this.f44958p;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f44964v;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f44965w;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f44954l;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f44955m;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<wm.d, wm.d> aVar6 = this.f44956n;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f44957o;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.f44959q;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f44960r;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
        d dVar3 = this.f44961s;
        if (dVar3 != null) {
            dVar3.a(bVar);
            this.f44961s.a(new a.b() { // from class: km.p
                @Override // km.a.b
                public final void a() {
                    this.f44940a.f44953k = true;
                }
            });
        }
        d dVar4 = this.f44962t;
        if (dVar4 != null) {
            dVar4.a(bVar);
            this.f44962t.a(new a.b() { // from class: km.q
                @Override // km.a.b
                public final void a() {
                    this.f44941a.f44953k = true;
                }
            });
        }
        d dVar5 = this.f44963u;
        if (dVar5 != null) {
            dVar5.a(bVar);
            this.f44963u.a(new a.b() { // from class: km.r
                @Override // km.a.b
                public final void a() {
                    this.f44942a.f44953k = true;
                }
            });
        }
    }

    public <T> boolean f(T t11, wm.c<T> cVar) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (t11 == g0.f35443f) {
            a<PointF, PointF> aVar = this.f44954l;
            if (aVar == null) {
                this.f44954l = new t(cVar, new PointF());
                return true;
            }
            aVar.o(cVar);
            return true;
        }
        if (t11 == g0.f35444g) {
            a<?, PointF> aVar2 = this.f44955m;
            if (aVar2 == null) {
                this.f44955m = new t(cVar, new PointF());
                return true;
            }
            aVar2.o(cVar);
            return true;
        }
        if (t11 == g0.f35445h) {
            a<?, PointF> aVar3 = this.f44955m;
            if (aVar3 instanceof n) {
                ((n) aVar3).t(cVar);
                return true;
            }
        }
        if (t11 == g0.f35446i) {
            a<?, PointF> aVar4 = this.f44955m;
            if (aVar4 instanceof n) {
                ((n) aVar4).u(cVar);
                return true;
            }
        }
        if (t11 == g0.f35452o) {
            a<wm.d, wm.d> aVar5 = this.f44956n;
            if (aVar5 == null) {
                this.f44956n = new t(cVar, new wm.d());
                return true;
            }
            aVar5.o(cVar);
            return true;
        }
        if (t11 == g0.f35453p) {
            a<Float, Float> aVar6 = this.f44957o;
            if (aVar6 == null) {
                this.f44957o = new t(cVar, fValueOf2);
                return true;
            }
            aVar6.o(cVar);
            return true;
        }
        if (t11 == g0.f35440c) {
            a<Integer, Integer> aVar7 = this.f44958p;
            if (aVar7 == null) {
                this.f44958p = new t(cVar, 100);
                return true;
            }
            aVar7.o(cVar);
            return true;
        }
        if (t11 == g0.F) {
            a<?, Float> aVar8 = this.f44964v;
            if (aVar8 == null) {
                this.f44964v = new t(cVar, fValueOf);
                return true;
            }
            aVar8.o(cVar);
            return true;
        }
        if (t11 == g0.G) {
            a<?, Float> aVar9 = this.f44965w;
            if (aVar9 == null) {
                this.f44965w = new t(cVar, fValueOf);
                return true;
            }
            aVar9.o(cVar);
            return true;
        }
        if (t11 == g0.f35457t) {
            if (this.f44959q == null) {
                this.f44959q = new d(Collections.singletonList(new wm.a(fValueOf2)));
            }
            this.f44959q.o(cVar);
            return true;
        }
        if (t11 == g0.f35458u) {
            if (this.f44960r == null) {
                this.f44960r = new d(Collections.singletonList(new wm.a(fValueOf2)));
            }
            this.f44960r.o(cVar);
            return true;
        }
        if (t11 == g0.f35454q) {
            if (this.f44961s == null) {
                this.f44961s = new d(Collections.singletonList(new wm.a(fValueOf2)));
            }
            this.f44961s.o(cVar);
            return true;
        }
        if (t11 == g0.f35455r) {
            if (this.f44962t == null) {
                this.f44962t = new d(Collections.singletonList(new wm.a(fValueOf2)));
            }
            this.f44962t.o(cVar);
            return true;
        }
        if (t11 != g0.f35456s) {
            return false;
        }
        if (this.f44963u == null) {
            this.f44963u = new d(Collections.singletonList(new wm.a(fValueOf2)));
        }
        this.f44963u.o(cVar);
        return true;
    }

    public a<?, Float> h() {
        return this.f44965w;
    }

    public Matrix i() {
        d dVar;
        d dVar2;
        PointF pointFH;
        wm.d dVarH;
        PointF pointFH2;
        this.f44943a.reset();
        d dVar3 = this.f44961s;
        if ((dVar3 != null && dVar3.r() != 0.0f) || (((dVar = this.f44962t) != null && dVar.r() != 0.0f) || ((dVar2 = this.f44963u) != null && dVar2.r() != 0.0f))) {
            d dVar4 = this.f44961s;
            float fR = dVar4 != null ? dVar4.r() : 0.0f;
            d dVar5 = this.f44962t;
            float fR2 = dVar5 != null ? dVar5.r() : 0.0f;
            d dVar6 = this.f44963u;
            float fR3 = dVar6 != null ? dVar6.r() : 0.0f;
            if (this.f44953k || fR != this.f44948f || fR2 != this.f44949g || fR3 != this.f44950h) {
                this.f44948f = fR;
                this.f44949g = fR2;
                this.f44950h = fR3;
                if (fR != 0.0f) {
                    this.f44951i = (float) Math.cos(Math.toRadians(fR));
                } else {
                    this.f44951i = 1.0f;
                }
                if (fR2 != 0.0f) {
                    this.f44952j = (float) Math.cos(Math.toRadians(fR2));
                } else {
                    this.f44952j = 1.0f;
                }
                this.f44953k = false;
            }
            a<PointF, PointF> aVar = this.f44954l;
            PointF pointFH3 = aVar == null ? null : aVar.h();
            a<?, PointF> aVar2 = this.f44955m;
            PointF pointFH4 = aVar2 == null ? null : aVar2.h();
            a<wm.d, wm.d> aVar3 = this.f44956n;
            wm.d dVarH2 = aVar3 != null ? aVar3.h() : null;
            vm.l.b(this.f44943a, pointFH3, pointFH4, dVarH2 != null ? dVarH2.b() : 1.0f, dVarH2 != null ? dVarH2.c() : 1.0f, fR, fR2, fR3, this.f44951i, this.f44952j);
            return this.f44943a;
        }
        a<?, PointF> aVar4 = this.f44955m;
        if (aVar4 != null && (pointFH2 = aVar4.h()) != null) {
            float f11 = pointFH2.x;
            if (f11 != 0.0f || pointFH2.y != 0.0f) {
                this.f44943a.preTranslate(f11, pointFH2.y);
            }
        }
        if (!this.f44966x) {
            a<Float, Float> aVar5 = this.f44957o;
            if (aVar5 != null) {
                float fFloatValue = aVar5 instanceof t ? aVar5.h().floatValue() : ((d) aVar5).r();
                if (fFloatValue != 0.0f) {
                    this.f44943a.preRotate(fFloatValue);
                }
            }
        } else if (aVar4 != null) {
            float f12 = aVar4.f();
            PointF pointFH5 = aVar4.h();
            float f13 = pointFH5.x;
            float f14 = pointFH5.y;
            aVar4.n(1.0E-4f + f12);
            PointF pointFH6 = aVar4.h();
            aVar4.n(f12);
            this.f44943a.preRotate((float) Math.toDegrees(Math.atan2(pointFH6.y - f14, pointFH6.x - f13)));
        }
        if (this.f44959q != null) {
            float fCos = this.f44960r == null ? 0.0f : (float) Math.cos(Math.toRadians((-r4.r()) + 90.0f));
            float fSin = this.f44960r == null ? 1.0f : (float) Math.sin(Math.toRadians((-r6.r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.r()));
            g();
            float[] fArr = this.f44947e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f15 = -fSin;
            fArr[3] = f15;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f44944b.setValues(fArr);
            g();
            float[] fArr2 = this.f44947e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f44945c.setValues(fArr2);
            g();
            float[] fArr3 = this.f44947e;
            fArr3[0] = fCos;
            fArr3[1] = f15;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f44946d.setValues(fArr3);
            this.f44945c.preConcat(this.f44944b);
            this.f44946d.preConcat(this.f44945c);
            this.f44943a.preConcat(this.f44946d);
        }
        a<wm.d, wm.d> aVar6 = this.f44956n;
        if (aVar6 != null && (dVarH = aVar6.h()) != null && (dVarH.b() != 1.0f || dVarH.c() != 1.0f)) {
            this.f44943a.preScale(dVarH.b(), dVarH.c());
        }
        a<PointF, PointF> aVar7 = this.f44954l;
        if (aVar7 != null && (pointFH = aVar7.h()) != null) {
            float f16 = pointFH.x;
            if (f16 != 0.0f || pointFH.y != 0.0f) {
                this.f44943a.preTranslate(-f16, -pointFH.y);
            }
        }
        return this.f44943a;
    }

    public Matrix j(float f11) {
        a<?, PointF> aVar = this.f44955m;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<wm.d, wm.d> aVar2 = this.f44956n;
        wm.d dVarH = aVar2 == null ? null : aVar2.h();
        a<PointF, PointF> aVar3 = this.f44954l;
        PointF pointFH2 = aVar3 != null ? aVar3.h() : null;
        this.f44943a.reset();
        if (pointFH != null) {
            this.f44943a.preTranslate(pointFH.x * f11, pointFH.y * f11);
        }
        d dVar = this.f44961s;
        float fR = dVar != null ? dVar.r() * f11 : 0.0f;
        d dVar2 = this.f44962t;
        float fR2 = dVar2 != null ? dVar2.r() * f11 : 0.0f;
        d dVar3 = this.f44963u;
        float fR3 = dVar3 != null ? dVar3.r() * f11 : 0.0f;
        if (fR == 0.0f && fR2 == 0.0f && fR3 == 0.0f) {
            a<Float, Float> aVar4 = this.f44957o;
            if (aVar4 != null) {
                this.f44943a.preRotate(aVar4.h().floatValue() * f11, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
            }
        } else {
            float fCos = fR != 0.0f ? (float) Math.cos(Math.toRadians(fR)) : 1.0f;
            float fCos2 = fR2 != 0.0f ? (float) Math.cos(Math.toRadians(fR2)) : 1.0f;
            if (fR3 != 0.0f) {
                this.f44943a.preRotate(fR3, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
            }
            vm.l.a(this.f44943a, fR, fR2, 0.0f, fCos, fCos2);
        }
        if (dVarH != null) {
            double d11 = f11;
            this.f44943a.preScale((float) Math.pow(dVarH.b(), d11), (float) Math.pow(dVarH.c(), d11));
        }
        return this.f44943a;
    }

    public a<?, Integer> k() {
        return this.f44958p;
    }

    public a<?, Float> l() {
        return this.f44964v;
    }

    public void m(float f11) {
        a<Integer, Integer> aVar = this.f44958p;
        if (aVar != null) {
            aVar.n(f11);
        }
        a<?, Float> aVar2 = this.f44964v;
        if (aVar2 != null) {
            aVar2.n(f11);
        }
        a<?, Float> aVar3 = this.f44965w;
        if (aVar3 != null) {
            aVar3.n(f11);
        }
        a<PointF, PointF> aVar4 = this.f44954l;
        if (aVar4 != null) {
            aVar4.n(f11);
        }
        a<?, PointF> aVar5 = this.f44955m;
        if (aVar5 != null) {
            aVar5.n(f11);
        }
        a<wm.d, wm.d> aVar6 = this.f44956n;
        if (aVar6 != null) {
            aVar6.n(f11);
        }
        a<Float, Float> aVar7 = this.f44957o;
        if (aVar7 != null) {
            aVar7.n(f11);
        }
        d dVar = this.f44959q;
        if (dVar != null) {
            dVar.n(f11);
        }
        d dVar2 = this.f44960r;
        if (dVar2 != null) {
            dVar2.n(f11);
        }
        d dVar3 = this.f44961s;
        if (dVar3 != null) {
            dVar3.n(f11);
        }
        d dVar4 = this.f44962t;
        if (dVar4 != null) {
            dVar4.n(f11);
        }
        d dVar5 = this.f44963u;
        if (dVar5 != null) {
            dVar5.n(f11);
        }
    }
}
