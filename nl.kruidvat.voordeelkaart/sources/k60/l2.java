package k60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TypeUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f43218a = m60.l.d(m60.k.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e1 f43219b = m60.l.d(m60.k.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e1 f43220c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e1 f43221d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: compiled from: TypeUtils.java */
    public static class a extends b0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f43222b;

        public a(String str) {
            this.f43222b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static /* synthetic */ void Y0(int r9) {
            /*
                r0 = 4
                r1 = 1
                if (r9 == r1) goto L9
                if (r9 == r0) goto L9
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto Lb
            L9:
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
            Lb:
                r3 = 3
                r4 = 2
                if (r9 == r1) goto L13
                if (r9 == r0) goto L13
                r5 = r3
                goto L14
            L13:
                r5 = r4
            L14:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
                r7 = 0
                if (r9 == r1) goto L30
                if (r9 == r4) goto L2b
                if (r9 == r3) goto L26
                if (r9 == r0) goto L30
                java.lang.String r8 = "newAttributes"
                r5[r7] = r8
                goto L32
            L26:
                java.lang.String r8 = "kotlinTypeRefiner"
                r5[r7] = r8
                goto L32
            L2b:
                java.lang.String r8 = "delegate"
                r5[r7] = r8
                goto L32
            L30:
                r5[r7] = r6
            L32:
                java.lang.String r7 = "refine"
                if (r9 == r1) goto L3e
                if (r9 == r0) goto L3b
                r5[r1] = r6
                goto L42
            L3b:
                r5[r1] = r7
                goto L42
            L3e:
                java.lang.String r6 = "toString"
                r5[r1] = r6
            L42:
                if (r9 == r1) goto L56
                if (r9 == r4) goto L52
                if (r9 == r3) goto L4f
                if (r9 == r0) goto L56
                java.lang.String r3 = "replaceAttributes"
                r5[r4] = r3
                goto L56
            L4f:
                r5[r4] = r7
                goto L56
            L52:
                java.lang.String r3 = "replaceDelegate"
                r5[r4] = r3
            L56:
                java.lang.String r2 = java.lang.String.format(r2, r5)
                if (r9 == r1) goto L64
                if (r9 == r0) goto L64
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                r9.<init>(r2)
                goto L69
            L64:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>(r2)
            L69:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: k60.l2.a.Y0(int):void");
        }

        @Override // k60.o2
        /* JADX INFO: renamed from: T0 */
        public e1 Q0(boolean z11) {
            throw new IllegalStateException(this.f43222b);
        }

        @Override // k60.o2
        /* JADX INFO: renamed from: U0 */
        public e1 S0(t1 t1Var) {
            if (t1Var == null) {
                Y0(0);
            }
            throw new IllegalStateException(this.f43222b);
        }

        @Override // k60.b0
        protected e1 V0() {
            throw new IllegalStateException(this.f43222b);
        }

        @Override // k60.b0
        public b0 X0(e1 e1Var) {
            if (e1Var == null) {
                Y0(2);
            }
            throw new IllegalStateException(this.f43222b);
        }

        @Override // k60.b0
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a W0(l60.g gVar) {
            if (gVar == null) {
                Y0(3);
            }
            return this;
        }

        @Override // k60.e1
        public String toString() {
            String str = this.f43222b;
            if (str == null) {
                Y0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r24) {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k60.l2.a(int):void");
    }

    public static boolean b(t0 t0Var) {
        if (t0Var == null) {
            a(28);
        }
        if (t0Var.N0()) {
            return true;
        }
        return n0.b(t0Var) && b(n0.a(t0Var).V0());
    }

    public static boolean c(t0 t0Var, z30.l<o2, Boolean> lVar) {
        if (lVar == null) {
            a(43);
        }
        return d(t0Var, lVar, null);
    }

    private static boolean d(t0 t0Var, z30.l<o2, Boolean> lVar, u60.k<t0> kVar) {
        if (lVar == null) {
            a(44);
        }
        if (t0Var == null) {
            return false;
        }
        o2 o2VarP0 = t0Var.P0();
        if (w(t0Var)) {
            return lVar.invoke(o2VarP0).booleanValue();
        }
        if (kVar != null && kVar.contains(t0Var)) {
            return false;
        }
        if (lVar.invoke(o2VarP0).booleanValue()) {
            return true;
        }
        if (kVar == null) {
            kVar = u60.k.c();
        }
        kVar.add(t0Var);
        k0 k0Var = o2VarP0 instanceof k0 ? (k0) o2VarP0 : null;
        if (k0Var != null && (d(k0Var.U0(), lVar, kVar) || d(k0Var.V0(), lVar, kVar))) {
            return true;
        }
        if ((o2VarP0 instanceof z) && d(((z) o2VarP0).Y0(), lVar, kVar)) {
            return true;
        }
        x1 x1VarM0 = t0Var.M0();
        if (x1VarM0 instanceof s0) {
            Iterator<t0> it = ((s0) x1VarM0).m().iterator();
            while (it.hasNext()) {
                if (d(it.next(), lVar, kVar)) {
                    return true;
                }
            }
            return false;
        }
        for (d2 d2Var : t0Var.K0()) {
            if (!d2Var.a() && d(d2Var.getType(), lVar, kVar)) {
                return true;
            }
        }
        return false;
    }

    public static t0 e(t0 t0Var, t0 t0Var2, i2 i2Var) {
        if (t0Var == null) {
            a(20);
        }
        if (t0Var2 == null) {
            a(21);
        }
        if (i2Var == null) {
            a(22);
        }
        t0 t0VarQ = i2Var.q(t0Var2, p2.INVARIANT);
        if (t0VarQ != null) {
            return q(t0VarQ, t0Var.N0());
        }
        return null;
    }

    public static p40.e f(t0 t0Var) {
        if (t0Var == null) {
            a(30);
        }
        p40.h hVarH = t0Var.M0().h();
        if (hVarH instanceof p40.e) {
            return (p40.e) hVarH;
        }
        return null;
    }

    public static List<d2> g(List<p40.l1> list) {
        if (list == null) {
            a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<p40.l1> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new f2(it.next().o()));
        }
        List<d2> listK1 = kotlin.collections.u.k1(arrayList);
        if (listK1 == null) {
            a(17);
        }
        return listK1;
    }

    public static List<t0> h(t0 t0Var) {
        if (t0Var == null) {
            a(18);
        }
        i2 i2VarG = i2.g(t0Var);
        Collection<t0> collectionM = t0Var.M0().m();
        ArrayList arrayList = new ArrayList(collectionM.size());
        Iterator<t0> it = collectionM.iterator();
        while (it.hasNext()) {
            t0 t0VarE = e(t0Var, it.next(), i2VarG);
            if (t0VarE != null) {
                arrayList.add(t0VarE);
            }
        }
        return arrayList;
    }

    public static p40.l1 i(t0 t0Var) {
        if (t0Var == null) {
            a(63);
        }
        if (t0Var.M0().h() instanceof p40.l1) {
            return (p40.l1) t0Var.M0().h();
        }
        return null;
    }

    public static boolean j(t0 t0Var) {
        if (t0Var == null) {
            a(29);
        }
        if (t0Var.M0().h() instanceof p40.e) {
            return false;
        }
        Iterator<t0> it = h(t0Var).iterator();
        while (it.hasNext()) {
            if (l(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(t0 t0Var) {
        return t0Var != null && t0Var.M0() == f43218a.M0();
    }

    public static boolean l(t0 t0Var) {
        if (t0Var == null) {
            a(27);
        }
        if (t0Var.N0()) {
            return true;
        }
        if (n0.b(t0Var) && l(n0.a(t0Var).V0())) {
            return true;
        }
        if (i1.c(t0Var)) {
            return false;
        }
        if (m(t0Var)) {
            return j(t0Var);
        }
        if (t0Var instanceof e) {
            p40.l1 l1VarA = ((e) t0Var).V0().a();
            return l1VarA == null || j(l1VarA.o());
        }
        x1 x1VarM0 = t0Var.M0();
        if (x1VarM0 instanceof s0) {
            Iterator<t0> it = x1VarM0.m().iterator();
            while (it.hasNext()) {
                if (l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(t0 t0Var) {
        if (t0Var == null) {
            a(60);
        }
        return i(t0Var) != null || (t0Var.M0() instanceof l60.r);
    }

    public static t0 n(t0 t0Var) {
        if (t0Var == null) {
            a(2);
        }
        return p(t0Var, false);
    }

    public static t0 o(t0 t0Var) {
        if (t0Var == null) {
            a(1);
        }
        return p(t0Var, true);
    }

    public static t0 p(t0 t0Var, boolean z11) {
        if (t0Var == null) {
            a(3);
        }
        o2 o2VarQ0 = t0Var.P0().Q0(z11);
        if (o2VarQ0 == null) {
            a(4);
        }
        return o2VarQ0;
    }

    public static t0 q(t0 t0Var, boolean z11) {
        if (t0Var == null) {
            a(8);
        }
        if (z11) {
            return o(t0Var);
        }
        if (t0Var == null) {
            a(9);
        }
        return t0Var;
    }

    public static e1 r(e1 e1Var, boolean z11) {
        if (e1Var == null) {
            a(5);
        }
        if (!z11) {
            if (e1Var == null) {
                a(7);
            }
            return e1Var;
        }
        e1 e1VarQ0 = e1Var.Q0(true);
        if (e1VarQ0 == null) {
            a(6);
        }
        return e1VarQ0;
    }

    public static d2 s(p40.l1 l1Var) {
        if (l1Var == null) {
            a(45);
        }
        return new l1(l1Var);
    }

    public static d2 t(p40.l1 l1Var, i0 i0Var) {
        if (l1Var == null) {
            a(46);
        }
        return i0Var.b() == k2.SUPERTYPE ? new f2(m1.b(l1Var)) : new l1(l1Var);
    }

    public static e1 u(x1 x1Var, d60.k kVar, z30.l<l60.g, e1> lVar) {
        if (x1Var == null) {
            a(12);
        }
        if (kVar == null) {
            a(13);
        }
        if (lVar == null) {
            a(14);
        }
        e1 e1VarN = w0.n(t1.f43260b.k(), x1Var, g(x1Var.getParameters()), false, kVar, lVar);
        if (e1VarN == null) {
            a(15);
        }
        return e1VarN;
    }

    public static e1 v(p40.h hVar, d60.k kVar, z30.l<l60.g, e1> lVar) {
        if (!m60.l.m(hVar)) {
            return u(hVar.j(), kVar, lVar);
        }
        m60.i iVarD = m60.l.d(m60.k.UNABLE_TO_SUBSTITUTE_TYPE, hVar.toString());
        if (iVarD == null) {
            a(11);
        }
        return iVarD;
    }

    public static boolean w(t0 t0Var) {
        if (t0Var == null) {
            a(0);
        }
        return t0Var == f43220c || t0Var == f43221d;
    }
}
