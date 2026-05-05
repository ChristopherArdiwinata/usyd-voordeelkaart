package jm;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import hm.a0;
import hm.g0;
import java.util.List;
import km.a;
import qm.k;
import qm.t;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class n implements m, a.b, k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0 f42355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k.a f42356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f42357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f42358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final km.a<?, Float> f42359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final km.a<?, PointF> f42360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final km.a<?, Float> f42361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final km.a<?, Float> f42362m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final km.a<?, Float> f42363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final km.a<?, Float> f42364o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final km.a<?, Float> f42365p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f42367r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f42350a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f42351b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PathMeasure f42352c = new PathMeasure();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f42353d = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b f42366q = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42368a;

        static {
            int[] iArr = new int[k.a.values().length];
            f42368a = iArr;
            try {
                iArr[k.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42368a[k.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(a0 a0Var, rm.b bVar, qm.k kVar) {
        this.f42355f = a0Var;
        this.f42354e = kVar.d();
        k.a aVarJ = kVar.j();
        this.f42356g = aVarJ;
        this.f42357h = kVar.k();
        this.f42358i = kVar.l();
        km.d dVarA = kVar.g().a();
        this.f42359j = dVarA;
        km.a<PointF, PointF> aVarA = kVar.h().a();
        this.f42360k = aVarA;
        km.d dVarA2 = kVar.i().a();
        this.f42361l = dVarA2;
        km.d dVarA3 = kVar.e().a();
        this.f42363n = dVarA3;
        km.d dVarA4 = kVar.f().a();
        this.f42365p = dVarA4;
        k.a aVar = k.a.STAR;
        if (aVarJ == aVar) {
            this.f42362m = kVar.b().a();
            this.f42364o = kVar.c().a();
        } else {
            this.f42362m = null;
            this.f42364o = null;
        }
        bVar.j(dVarA);
        bVar.j(aVarA);
        bVar.j(dVarA2);
        bVar.j(dVarA3);
        bVar.j(dVarA4);
        if (aVarJ == aVar) {
            bVar.j(this.f42362m);
            bVar.j(this.f42364o);
        }
        dVarA.a(this);
        aVarA.a(this);
        dVarA2.a(this);
        dVarA3.a(this);
        dVarA4.a(this);
        if (aVarJ == aVar) {
            this.f42362m.a(this);
            this.f42364o.a(this);
        }
    }

    private void h() {
        double d11;
        float f11;
        float f12;
        float f13;
        int iFloor = (int) Math.floor(this.f42359j.h().floatValue());
        double radians = Math.toRadians((this.f42361l == null ? 0.0d : r2.h().floatValue()) - 90.0d);
        double d12 = iFloor;
        float fFloatValue = this.f42365p.h().floatValue() / 100.0f;
        float fFloatValue2 = this.f42363n.h().floatValue();
        double d13 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d13);
        float fSin = (float) (Math.sin(radians) * d13);
        this.f42350a.moveTo(fCos, fSin);
        double d14 = (float) (6.283185307179586d / d12);
        double dCeil = Math.ceil(d12);
        double d15 = radians + d14;
        int i11 = 0;
        while (true) {
            double d16 = i11;
            if (d16 >= dCeil) {
                PointF pointFH = this.f42360k.h();
                this.f42350a.offset(pointFH.x, pointFH.y);
                this.f42350a.close();
                return;
            }
            float fCos2 = (float) (d13 * Math.cos(d15));
            float fSin2 = (float) (Math.sin(d15) * d13);
            if (fFloatValue != 0.0f) {
                d11 = dCeil;
                f11 = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f14 = fFloatValue2 * f11 * 0.25f;
                float f15 = f14 * fCos3;
                float f16 = f14 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan22)) * f14;
                float fSin4 = f14 * ((float) Math.sin(dAtan22));
                if (d16 == d11 - 1.0d) {
                    this.f42351b.reset();
                    this.f42351b.moveTo(fCos, fSin);
                    float f17 = fCos - f15;
                    float f18 = fSin - f16;
                    float f19 = fCos2 + fCos4;
                    float f21 = fSin2 + fSin4;
                    f12 = fCos2;
                    f13 = fSin2;
                    this.f42351b.cubicTo(f17, f18, f19, f21, f12, f13);
                    this.f42352c.setPath(this.f42351b, false);
                    PathMeasure pathMeasure = this.f42352c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.f42353d, null);
                    Path path = this.f42350a;
                    float[] fArr = this.f42353d;
                    path.cubicTo(f17, f18, f19, f21, fArr[0], fArr[1]);
                } else {
                    f12 = fCos2;
                    f13 = fSin2;
                    this.f42350a.cubicTo(fCos - f15, fSin - f16, f12 + fCos4, f13 + fSin4, f12, f13);
                }
                fCos = f12;
                fSin = f13;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d11 = dCeil;
                f11 = fFloatValue;
                if (d16 == d11 - 1.0d) {
                    i11++;
                    dCeil = d11;
                    fFloatValue = f11;
                } else {
                    this.f42350a.lineTo(fCos, fSin);
                }
            }
            d15 += d14;
            i11++;
            dCeil = d11;
            fFloatValue = f11;
        }
    }

    private void j() {
        float f11;
        float f12;
        int i11;
        float fCos;
        float fSin;
        float f13;
        float f14;
        double d11;
        float f15;
        int i12;
        float f16;
        double d12;
        float f17;
        float f18;
        double d13;
        float f19;
        float f21;
        float fFloatValue = this.f42359j.h().floatValue();
        double radians = Math.toRadians((this.f42361l == null ? 0.0d : r2.h().floatValue()) - 90.0d);
        double d14 = fFloatValue;
        float f22 = (float) (6.283185307179586d / d14);
        if (this.f42358i) {
            f22 *= -1.0f;
        }
        float f23 = f22 / 2.0f;
        float f24 = fFloatValue - ((int) fFloatValue);
        int i13 = (f24 > 0.0f ? 1 : (f24 == 0.0f ? 0 : -1));
        if (i13 != 0) {
            radians += (double) ((1.0f - f24) * f23);
        }
        float fFloatValue2 = this.f42363n.h().floatValue();
        float fFloatValue3 = this.f42362m.h().floatValue();
        km.a<?, Float> aVar = this.f42364o;
        float fFloatValue4 = aVar != null ? aVar.h().floatValue() / 100.0f : 0.0f;
        km.a<?, Float> aVar2 = this.f42365p;
        float fFloatValue5 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        if (i13 != 0) {
            f15 = ((fFloatValue2 - fFloatValue3) * f24) + fFloatValue3;
            f12 = 0.0f;
            i11 = i13;
            double d15 = f15;
            f11 = 2.0f;
            float fCos2 = (float) (d15 * Math.cos(radians));
            fSin = (float) (d15 * Math.sin(radians));
            this.f42350a.moveTo(fCos2, fSin);
            d11 = radians + ((double) ((f22 * f24) / 2.0f));
            f13 = f24;
            fCos = fCos2;
            f14 = f23;
        } else {
            f11 = 2.0f;
            f12 = 0.0f;
            i11 = i13;
            double d16 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d16);
            fSin = (float) (d16 * Math.sin(radians));
            this.f42350a.moveTo(fCos, fSin);
            f13 = f24;
            f14 = f23;
            d11 = radians + ((double) f14);
            f15 = 0.0f;
        }
        double dCeil = Math.ceil(d14) * 2.0d;
        int i14 = 0;
        boolean z11 = false;
        double d17 = d11;
        float f25 = fSin;
        float f26 = fCos;
        double d18 = d17;
        while (true) {
            double d19 = i14;
            if (d19 >= dCeil) {
                PointF pointFH = this.f42360k.h();
                this.f42350a.offset(pointFH.x, pointFH.y);
                this.f42350a.close();
                return;
            }
            float f27 = z11 ? fFloatValue2 : fFloatValue3;
            if (f15 == f12 || d19 != dCeil - 2.0d) {
                i12 = i14;
                f16 = f14;
            } else {
                i12 = i14;
                f16 = (f22 * f13) / f11;
            }
            if (f15 == f12 || d19 != dCeil - 1.0d) {
                d12 = d19;
                f17 = f27;
            } else {
                d12 = d19;
                f17 = f15;
            }
            double d21 = f17;
            float fCos3 = (float) (d21 * Math.cos(d18));
            float f28 = f22;
            float fSin2 = (float) (d21 * Math.sin(d18));
            if (fFloatValue4 == f12 && fFloatValue5 == f12) {
                this.f42350a.lineTo(fCos3, fSin2);
                f21 = fCos3;
                f19 = fSin2;
                f18 = f14;
                d13 = d18;
            } else {
                f18 = f14;
                d13 = d18;
                double dAtan2 = (float) (Math.atan2(f25, f26) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f29 = f26;
                float f31 = f25;
                f19 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f32 = z11 ? fFloatValue4 : fFloatValue5;
                float f33 = z11 ? fFloatValue5 : fFloatValue4;
                float f34 = (z11 ? fFloatValue3 : fFloatValue2) * f32 * 0.47829f;
                float f35 = fCos4 * f34;
                float f36 = f34 * fSin3;
                float f37 = (z11 ? fFloatValue2 : fFloatValue3) * f33 * 0.47829f;
                float f38 = fCos5 * f37;
                float f39 = f37 * fSin4;
                if (i11 != 0) {
                    if (i12 == 0) {
                        f35 *= f13;
                        f36 *= f13;
                    } else if (d12 == dCeil - 1.0d) {
                        f38 *= f13;
                        f39 *= f13;
                    }
                }
                f21 = fCos3;
                this.f42350a.cubicTo(f29 - f35, f31 - f36, fCos3 + f38, f19 + f39, f21, f19);
            }
            d18 = d13 + ((double) f16);
            z11 = !z11;
            i14 = i12 + 1;
            f14 = f18;
            f26 = f21;
            f25 = f19;
            f22 = f28;
        }
    }

    private void k() {
        this.f42367r = false;
        this.f42355f.invalidateSelf();
    }

    @Override // km.a.b
    public void a() {
        k();
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = list.get(i11);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == t.a.SIMULTANEOUSLY) {
                    this.f42366q.a(uVar);
                    uVar.e(this);
                }
            }
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        km.a<?, Float> aVar;
        km.a<?, Float> aVar2;
        if (t11 == g0.f35463z) {
            this.f42359j.o(cVar);
            return;
        }
        if (t11 == g0.A) {
            this.f42361l.o(cVar);
            return;
        }
        if (t11 == g0.f35451n) {
            this.f42360k.o(cVar);
            return;
        }
        if (t11 == g0.B && (aVar2 = this.f42362m) != null) {
            aVar2.o(cVar);
            return;
        }
        if (t11 == g0.C) {
            this.f42363n.o(cVar);
            return;
        }
        if (t11 == g0.D && (aVar = this.f42364o) != null) {
            aVar.o(cVar);
        } else if (t11 == g0.E) {
            this.f42365p.o(cVar);
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42354e;
    }

    @Override // jm.m
    public Path getPath() {
        if (this.f42367r) {
            return this.f42350a;
        }
        this.f42350a.reset();
        if (this.f42357h) {
            this.f42367r = true;
            return this.f42350a;
        }
        int i11 = a.f42368a[this.f42356g.ordinal()];
        if (i11 == 1) {
            j();
        } else if (i11 == 2) {
            h();
        }
        this.f42350a.close();
        this.f42366q.b(this.f42350a);
        this.f42367r = true;
        return this.f42350a;
    }
}
