package tm;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import um.c;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f73946a = c.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f73947a;

        static {
            int[] iArr = new int[c.b.values().length];
            f73947a = iArr;
            try {
                iArr[c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73947a[c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f73947a[c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(um.c cVar, float f11) throws IOException {
        cVar.f();
        float fA = (float) cVar.A();
        float fA2 = (float) cVar.A();
        while (cVar.b0() != c.b.END_ARRAY) {
            cVar.n0();
        }
        cVar.k();
        return new PointF(fA * f11, fA2 * f11);
    }

    private static PointF b(um.c cVar, float f11) throws IOException {
        float fA = (float) cVar.A();
        float fA2 = (float) cVar.A();
        while (cVar.u()) {
            cVar.n0();
        }
        return new PointF(fA * f11, fA2 * f11);
    }

    private static PointF c(um.c cVar, float f11) throws IOException {
        cVar.g();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.u()) {
            int iH0 = cVar.h0(f73946a);
            if (iH0 == 0) {
                fG = g(cVar);
            } else if (iH0 != 1) {
                cVar.i0();
                cVar.n0();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.s();
        return new PointF(fG * f11, fG2 * f11);
    }

    static int d(um.c cVar) throws IOException {
        cVar.f();
        int iA = (int) (cVar.A() * 255.0d);
        int iA2 = (int) (cVar.A() * 255.0d);
        int iA3 = (int) (cVar.A() * 255.0d);
        while (cVar.u()) {
            cVar.n0();
        }
        cVar.k();
        return Color.argb(255, iA, iA2, iA3);
    }

    static PointF e(um.c cVar, float f11) throws IOException {
        int i11 = a.f73947a[cVar.b0().ordinal()];
        if (i11 == 1) {
            return b(cVar, f11);
        }
        if (i11 == 2) {
            return a(cVar, f11);
        }
        if (i11 == 3) {
            return c(cVar, f11);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.b0());
    }

    static List<PointF> f(um.c cVar, float f11) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.f();
        while (cVar.b0() == c.b.BEGIN_ARRAY) {
            cVar.f();
            arrayList.add(e(cVar, f11));
            cVar.k();
        }
        cVar.k();
        return arrayList;
    }

    static float g(um.c cVar) throws IOException {
        c.b bVarB0 = cVar.b0();
        int i11 = a.f73947a[bVarB0.ordinal()];
        if (i11 == 1) {
            return (float) cVar.A();
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarB0);
        }
        cVar.f();
        float fA = (float) cVar.A();
        while (cVar.u()) {
            cVar.n0();
        }
        cVar.k();
        return fA;
    }
}
