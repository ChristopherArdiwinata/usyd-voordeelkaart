package tm;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import f2.m1;
import java.io.IOException;
import java.lang.ref.WeakReference;
import um.c;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m1<WeakReference<Interpolator>> f73949b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Interpolator f73948a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static c.a f73950c = c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static c.a f73951d = c.a.a("x", "y");

    t() {
    }

    private static WeakReference<Interpolator> a(int i11) {
        WeakReference<Interpolator> weakReferenceE;
        synchronized (t.class) {
            weakReferenceE = g().e(i11);
        }
        return weakReferenceE;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorA;
        pointF.x = vm.j.b(pointF.x, -1.0f, 1.0f);
        pointF.y = vm.j.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = vm.j.b(pointF2.x, -1.0f, 1.0f);
        float fB = vm.j.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        int i11 = vm.m.i(pointF.x, pointF.y, pointF2.x, fB);
        WeakReference<Interpolator> weakReferenceA = hm.e.e() ? null : a(i11);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorA = p7.a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e11) {
            interpolatorA = "The Path cannot loop back on itself.".equals(e11.getMessage()) ? p7.a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!hm.e.e()) {
            try {
                h(i11, new WeakReference(interpolatorA));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorA;
    }

    static <T> wm.a<T> c(um.c cVar, hm.f fVar, float f11, n0<T> n0Var, boolean z11, boolean z12) throws IOException {
        return (z11 && z12) ? e(fVar, cVar, f11, n0Var) : z11 ? d(fVar, cVar, f11, n0Var) : f(cVar, f11, n0Var);
    }

    private static <T> wm.a<T> d(hm.f fVar, um.c cVar, float f11, n0<T> n0Var) throws IOException {
        Interpolator interpolatorB;
        T t11;
        cVar.g();
        PointF pointFE = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fA = 0.0f;
        boolean z11 = false;
        PointF pointFE4 = null;
        while (cVar.u()) {
            switch (cVar.h0(f73950c)) {
                case 0:
                    fA = (float) cVar.A();
                    break;
                case 1:
                    tA2 = n0Var.a(cVar, f11);
                    break;
                case 2:
                    tA = n0Var.a(cVar, f11);
                    break;
                case 3:
                    pointFE = s.e(cVar, 1.0f);
                    break;
                case 4:
                    pointFE4 = s.e(cVar, 1.0f);
                    break;
                case 5:
                    z11 = cVar.E() == 1;
                    break;
                case 6:
                    pointFE2 = s.e(cVar, f11);
                    break;
                case 7:
                    pointFE3 = s.e(cVar, f11);
                    break;
                default:
                    cVar.n0();
                    break;
            }
        }
        cVar.s();
        if (z11) {
            interpolatorB = f73948a;
            t11 = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? f73948a : b(pointFE, pointFE4);
            t11 = tA;
        }
        wm.a<T> aVar = new wm.a<>(fVar, tA2, t11, interpolatorB, fA, null);
        aVar.f84332o = pointFE2;
        aVar.f84333p = pointFE3;
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> wm.a<T> e(hm.f r21, um.c r22, float r23, tm.n0<T> r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm.t.e(hm.f, um.c, float, tm.n0):wm.a");
    }

    private static <T> wm.a<T> f(um.c cVar, float f11, n0<T> n0Var) throws IOException {
        return new wm.a<>(n0Var.a(cVar, f11));
    }

    private static m1<WeakReference<Interpolator>> g() {
        if (f73949b == null) {
            f73949b = new m1<>();
        }
        return f73949b;
    }

    private static void h(int i11, WeakReference<Interpolator> weakReference) {
        synchronized (t.class) {
            f73949b.n(i11, weakReference);
        }
    }
}
