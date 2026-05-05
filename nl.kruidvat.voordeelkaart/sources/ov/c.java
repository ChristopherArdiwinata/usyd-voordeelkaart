package ov;

import com.google.protobuf.s1;
import cx.q;
import cx.x;
import java.util.Iterator;
import java.util.Map;
import pv.t;
import pv.w;

/* JADX INFO: compiled from: FirestoreIndexValueWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f59034a = new c();

    /* JADX INFO: compiled from: FirestoreIndexValueWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59035a;

        static {
            int[] iArr = new int[x.c.values().length];
            f59035a = iArr;
            try {
                iArr[x.c.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59035a[x.c.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59035a[x.c.DOUBLE_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59035a[x.c.INTEGER_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59035a[x.c.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59035a[x.c.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59035a[x.c.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f59035a[x.c.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f59035a[x.c.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f59035a[x.c.MAP_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f59035a[x.c.ARRAY_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private c() {
    }

    private void a(cx.a aVar, b bVar) {
        j(bVar, 50);
        Iterator<x> it = aVar.getValuesList().iterator();
        while (it.hasNext()) {
            f(it.next(), bVar);
        }
    }

    private void b(String str, b bVar) {
        j(bVar, 37);
        t tVarW = t.w(str);
        int iP = tVarW.p();
        for (int i11 = 5; i11 < iP; i11++) {
            String strM = tVarW.m(i11);
            j(bVar, 60);
            i(strM, bVar);
        }
    }

    private void c(q qVar, b bVar) {
        j(bVar, 55);
        for (Map.Entry<String, x> entry : qVar.d0().entrySet()) {
            String key = entry.getKey();
            x value = entry.getValue();
            d(key, bVar);
            f(value, bVar);
        }
    }

    private void d(String str, b bVar) {
        j(bVar, 25);
        i(str, bVar);
    }

    private void f(x xVar, b bVar) {
        switch (a.f59035a[xVar.A0().ordinal()]) {
            case 1:
                j(bVar, 5);
                return;
            case 2:
                j(bVar, 10);
                bVar.d(xVar.o0() ? 1L : 0L);
                return;
            case 3:
                double dR0 = xVar.r0();
                if (Double.isNaN(dR0)) {
                    j(bVar, 13);
                    return;
                }
                j(bVar, 15);
                if (dR0 == -0.0d) {
                    bVar.b(0.0d);
                    return;
                } else {
                    bVar.b(dR0);
                    return;
                }
            case 4:
                j(bVar, 15);
                bVar.b(xVar.v0());
                return;
            case 5:
                s1 s1VarZ0 = xVar.z0();
                j(bVar, 20);
                bVar.d(s1VarZ0.e0());
                bVar.d(s1VarZ0.d0());
                return;
            case 6:
                d(xVar.y0(), bVar);
                h(bVar);
                return;
            case 7:
                j(bVar, 30);
                bVar.a(xVar.p0());
                h(bVar);
                return;
            case 8:
                b(xVar.x0(), bVar);
                return;
            case 9:
                cy.a aVarU0 = xVar.u0();
                j(bVar, 45);
                bVar.b(aVarU0.d0());
                bVar.b(aVarU0.e0());
                return;
            case 10:
                if (w.S(xVar)) {
                    j(bVar, Integer.MAX_VALUE);
                    return;
                } else if (w.X(xVar)) {
                    g(xVar.w0(), bVar);
                    return;
                } else {
                    c(xVar.w0(), bVar);
                    h(bVar);
                    return;
                }
            case 11:
                a(xVar.n0(), bVar);
                h(bVar);
                return;
            default:
                throw new IllegalArgumentException("unknown index value type " + xVar.A0());
        }
    }

    private void g(q qVar, b bVar) {
        Map<String, x> mapD0 = qVar.d0();
        j(bVar, 53);
        int iI0 = mapD0.get("value").n0().i0();
        j(bVar, 15);
        bVar.d(iI0);
        d("value", bVar);
        f(mapD0.get("value"), bVar);
    }

    private void h(b bVar) {
        bVar.d(2L);
    }

    private void i(String str, b bVar) {
        bVar.e(str);
    }

    private void j(b bVar, int i11) {
        bVar.d(i11);
    }

    public void e(x xVar, b bVar) {
        f(xVar, bVar);
        bVar.c();
    }
}
