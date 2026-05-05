package wo;

import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import ro.m;

/* JADX INFO: compiled from: JsonNodeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class g<T extends ro.m> extends c0<T> implements uo.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Boolean f84388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f84389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final boolean f84390g;

    /* JADX INFO: compiled from: JsonNodeDeserializer.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private dp.f[] f84391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f84393c;

        public dp.f a() {
            int i11 = this.f84392b;
            if (i11 == 0) {
                return null;
            }
            dp.f[] fVarArr = this.f84391a;
            int i12 = i11 - 1;
            this.f84392b = i12;
            return fVarArr[i12];
        }

        public void b(dp.f fVar) {
            int i11 = this.f84392b;
            int i12 = this.f84393c;
            if (i11 < i12) {
                dp.f[] fVarArr = this.f84391a;
                this.f84392b = i11 + 1;
                fVarArr[i11] = fVar;
                return;
            }
            if (this.f84391a == null) {
                this.f84393c = 10;
                this.f84391a = new dp.f[10];
            } else {
                int iMin = i12 + Math.min(4000, Math.max(20, i12 >> 1));
                this.f84393c = iMin;
                this.f84391a = (dp.f[]) Arrays.copyOf(this.f84391a, iMin);
            }
            dp.f[] fVarArr2 = this.f84391a;
            int i13 = this.f84392b;
            this.f84392b = i13 + 1;
            fVarArr2[i13] = fVar;
        }
    }

    public g(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this.f84388e = bool;
        this.f84389f = true;
        this.f84390g = true;
    }

    private static boolean e1(Boolean bool, Boolean bool2) {
        if (bool != null) {
            return bool.booleanValue();
        }
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return true;
    }

    protected abstract ro.l<?> T0(boolean z11, boolean z12);

    protected final ro.m U0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        dp.l lVarX = gVar2.X();
        int iA = gVar.A();
        if (iA == 2) {
            return lVarX.k();
        }
        switch (iA) {
            case 6:
                return lVarX.n(gVar.R1());
            case 7:
                return c1(gVar, gVar2, lVarX);
            case 8:
                return a1(gVar, gVar2, lVarX);
            case 9:
                return lVarX.c(true);
            case 10:
                return lVarX.c(false);
            case 11:
                return lVarX.d();
            case 12:
                return Z0(gVar, gVar2);
            default:
                return (ro.m) gVar2.g0(o(), gVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final dp.f<?> V0(com.fasterxml.jackson.core.g r14, ro.g r15, dp.l r16, wo.g.a r17, dp.f<?> r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.g.V0(com.fasterxml.jackson.core.g, ro.g, dp.l, wo.g$a, dp.f):dp.f");
    }

    protected final dp.q W0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, dp.l lVar, a aVar) throws IOException {
        dp.q qVarK = lVar.k();
        String strU = gVar.u();
        while (strU != null) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == null) {
                iVarP2 = com.fasterxml.jackson.core.i.NOT_AVAILABLE;
            }
            int iC = iVarP2.c();
            ro.m mVarU0 = iC != 1 ? iC != 3 ? U0(gVar, gVar2) : V0(gVar, gVar2, lVar, aVar, lVar.a()) : V0(gVar, gVar2, lVar, aVar, lVar.k());
            ro.m mVarN = qVarK.n(strU, mVarU0);
            if (mVarN != null) {
                d1(gVar, gVar2, lVar, strU, qVarK, mVarN, mVarU0);
            }
            strU = gVar.n2();
        }
        return qVarK;
    }

    protected final ro.m X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        int iA = gVar.A();
        return iA != 2 ? iA != 8 ? iA != 12 ? (ro.m) gVar2.g0(o(), gVar) : Z0(gVar, gVar2) : a1(gVar, gVar2, gVar2.X()) : gVar2.X().k();
    }

    protected final ro.m Y0(ro.g gVar, dp.l lVar, BigDecimal bigDecimal) {
        to.l lVarT = gVar.T();
        to.p pVar = to.p.STRIP_TRAILING_BIGDECIMAL_ZEROES;
        if (lVarT.c(pVar) ? lVarT.b(pVar) : lVar.o()) {
            try {
                bigDecimal = f.a(bigDecimal);
            } catch (ArithmeticException unused) {
            }
        }
        return lVar.i(bigDecimal);
    }

    protected final ro.m Z0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        dp.l lVarX = gVar2.X();
        Object objV0 = gVar.v0();
        return objV0 == null ? lVarX.d() : objV0.getClass() == byte[].class ? lVarX.b((byte[]) objV0) : objV0 instanceof ip.x ? lVarX.m((ip.x) objV0) : objV0 instanceof ro.m ? (ro.m) objV0 : lVarX.l(objV0);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        Boolean boolP = fVarK.P(dp.a.class);
        Boolean boolP2 = fVarK.P(dp.q.class);
        Boolean boolP3 = fVarK.P(ro.m.class);
        boolean zE1 = e1(boolP, boolP3);
        boolean zE12 = e1(boolP2, boolP3);
        return (zE1 == this.f84389f && zE12 == this.f84390g) ? this : T0(zE1, zE12);
    }

    protected final ro.m a1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, dp.l lVar) throws IOException {
        g.b bVarP0 = gVar.P0();
        return bVarP0 == g.b.BIG_DECIMAL ? Y0(gVar2, lVar, gVar.p0()) : gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.m2() ? lVar.e(gVar.r0()) : Y0(gVar2, lVar, gVar.p0()) : bVarP0 == g.b.FLOAT ? lVar.f(gVar.A0()) : lVar.e(gVar.r0());
    }

    protected final ro.m b1(com.fasterxml.jackson.core.g gVar, int i11, dp.l lVar) throws IOException {
        if (i11 != 0) {
            return ro.h.USE_BIG_INTEGER_FOR_INTS.c(i11) ? lVar.j(gVar.E()) : lVar.h(gVar.D0());
        }
        g.b bVarP0 = gVar.P0();
        return bVarP0 == g.b.INT ? lVar.g(gVar.C0()) : bVarP0 == g.b.LONG ? lVar.h(gVar.D0()) : lVar.j(gVar.E());
    }

    protected final ro.m c1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, dp.l lVar) throws IOException {
        int iV = gVar2.V();
        g.b bVarP0 = (c0.f84368c & iV) != 0 ? ro.h.USE_BIG_INTEGER_FOR_INTS.c(iV) ? g.b.BIG_INTEGER : ro.h.USE_LONG_FOR_INTS.c(iV) ? g.b.LONG : gVar.P0() : gVar.P0();
        return bVarP0 == g.b.INT ? lVar.g(gVar.C0()) : bVarP0 == g.b.LONG ? lVar.h(gVar.D0()) : lVar.j(gVar.E());
    }

    protected void d1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, dp.l lVar, String str, dp.q qVar, ro.m mVar, ro.m mVar2) throws IOException {
        if (gVar2.t0(ro.h.FAIL_ON_READING_DUP_TREE_KEY)) {
            gVar2.F0(ro.m.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", str);
        }
        if (gVar2.s0(com.fasterxml.jackson.core.m.DUPLICATE_PROPERTIES)) {
            if (mVar.h()) {
                ((dp.a) mVar).m(mVar2);
                qVar.n(str, mVar);
            } else {
                dp.a aVarA = lVar.a();
                aVarA.m(mVar);
                aVarA.m(mVar2);
                qVar.n(str, aVarA);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final ro.m f1(com.fasterxml.jackson.core.g r8, ro.g r9, dp.q r10, wo.g.a r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.g.f1(com.fasterxml.jackson.core.g, ro.g, dp.q, wo.g$a):ro.m");
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.c(gVar, gVar2);
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Untyped;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return this.f84388e;
    }

    protected g(g<?> gVar, boolean z11, boolean z12) {
        super(gVar);
        this.f84388e = gVar.f84388e;
        this.f84389f = z11;
        this.f84390g = z12;
    }
}
