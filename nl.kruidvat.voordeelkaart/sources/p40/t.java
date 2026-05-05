package p40;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import p40.v1;
import r60.l;

/* JADX INFO: compiled from: DescriptorVisibilities.java */
/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f60939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f60940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f60941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f60942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f60943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f60944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f60945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f60946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f60947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<u> f60948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<u, Integer> f60949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f60950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final e60.g f60951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e60.g f60952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Deprecated
    public static final e60.g f60953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final r60.l f60954p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map<w1, u> f60955q;

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class a implements e60.g {
        a() {
        }

        @Override // e60.g
        public k60.t0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class b implements e60.g {
        b() {
        }

        @Override // e60.g
        public k60.t0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class c implements e60.g {
        c() {
        }

        @Override // e60.g
        public k60.t0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class d extends r {
        d(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "what";
            } else if (i11 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(m mVar) {
            if (mVar == null) {
                g(0);
            }
            return w50.i.j(mVar) != h1.f60916a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == 0) {
                g(1);
            }
            if (mVar == null) {
                g(2);
            }
            if (w50.i.J(qVar) && h(mVar)) {
                return t.f(qVar, mVar);
            }
            if (qVar instanceof p40.l) {
                p40.i iVarB = ((p40.l) qVar).b();
                if (z11 && w50.i.G(iVarB) && w50.i.J(iVarB) && (mVar instanceof p40.l) && w50.i.J(mVar.b()) && t.f(qVar, mVar)) {
                    return true;
                }
            }
            while (qVar != 0) {
                qVar = qVar.b();
                if (((qVar instanceof p40.e) && !w50.i.x(qVar)) || (qVar instanceof n0)) {
                    break;
                }
            }
            if (qVar == 0) {
                return false;
            }
            while (mVar != null) {
                if (qVar == mVar) {
                    return true;
                }
                if (mVar instanceof n0) {
                    return (qVar instanceof n0) && ((n0) qVar).e().equals(((n0) mVar).e()) && w50.i.b(mVar, qVar);
                }
                mVar = mVar.b();
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class e extends r {
        e(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            m mVarQ;
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            if (t.f60939a.e(gVar, qVar, mVar, z11)) {
                if (gVar == t.f60952n) {
                    return true;
                }
                if (gVar != t.f60951m && (mVarQ = w50.i.q(qVar, p40.e.class)) != null && (gVar instanceof e60.i)) {
                    return ((e60.i) gVar).s().a().equals(mVarQ.a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class f extends r {
        f(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "from";
            } else if (i11 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i11 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i11 == 2 || i11 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(e60.g gVar, q qVar, p40.e eVar) {
            if (qVar == null) {
                g(2);
            }
            if (eVar == null) {
                g(3);
            }
            if (gVar == t.f60953o) {
                return false;
            }
            if (!(qVar instanceof p40.b) || (qVar instanceof p40.l) || gVar == t.f60952n) {
                return true;
            }
            if (gVar == t.f60951m || gVar == null) {
                return false;
            }
            k60.t0 t0VarB = gVar instanceof e60.h ? ((e60.h) gVar).b() : gVar.getType();
            return w50.i.I(t0VarB, eVar) || k60.g0.a(t0VarB);
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            p40.e eVar;
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            p40.e eVar2 = (p40.e) w50.i.q(qVar, p40.e.class);
            p40.e eVar3 = (p40.e) w50.i.r(mVar, p40.e.class, false);
            if (eVar3 == null) {
                return false;
            }
            if (eVar2 != null && w50.i.x(eVar2) && (eVar = (p40.e) w50.i.q(eVar2, p40.e.class)) != null && w50.i.H(eVar3, eVar)) {
                return true;
            }
            q qVarM = w50.i.M(qVar);
            p40.e eVar4 = (p40.e) w50.i.q(qVarM, p40.e.class);
            if (eVar4 == null) {
                return false;
            }
            if (w50.i.H(eVar3, eVar4) && h(gVar, qVarM, eVar3)) {
                return true;
            }
            return e(gVar, qVar, eVar3.b(), z11);
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class g extends r {
        g(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            if (w50.i.g(mVar).v0(w50.i.g(qVar))) {
                return t.f60954p.a(qVar, mVar);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class h extends r {
        h(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class i extends r {
        i(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class j extends r {
        j(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class k extends r {
        k(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class l extends r {
        l(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, q qVar, m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(v1.e.f60964c);
        f60939a = dVar;
        e eVar = new e(v1.f.f60965c);
        f60940b = eVar;
        f fVar = new f(v1.g.f60966c);
        f60941c = fVar;
        g gVar = new g(v1.b.f60961c);
        f60942d = gVar;
        h hVar = new h(v1.h.f60967c);
        f60943e = hVar;
        i iVar = new i(v1.d.f60963c);
        f60944f = iVar;
        j jVar = new j(v1.a.f60960c);
        f60945g = jVar;
        k kVar = new k(v1.c.f60962c);
        f60946h = kVar;
        l lVar = new l(v1.i.f60968c);
        f60947i = lVar;
        f60948j = Collections.unmodifiableSet(kotlin.collections.a1.i(dVar, eVar, gVar, iVar));
        HashMap mapE = u60.a.e(4);
        mapE.put(eVar, 0);
        mapE.put(dVar, 0);
        mapE.put(gVar, 1);
        mapE.put(fVar, 1);
        mapE.put(hVar, 2);
        f60949k = Collections.unmodifiableMap(mapE);
        f60950l = hVar;
        f60951m = new a();
        f60952n = new b();
        f60953o = new c();
        Iterator it = ServiceLoader.load(r60.l.class, r60.l.class.getClassLoader()).iterator();
        f60954p = it.hasNext() ? (r60.l) it.next() : l.a.f64756a;
        f60955q = new HashMap();
        i(dVar);
        i(eVar);
        i(fVar);
        i(gVar);
        i(hVar);
        i(iVar);
        i(jVar);
        i(kVar);
        i(lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p40.t.a(int):void");
    }

    public static Integer d(u uVar, u uVar2) {
        if (uVar == null) {
            a(12);
        }
        if (uVar2 == null) {
            a(13);
        }
        Integer numA = uVar.a(uVar2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = uVar2.a(uVar);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static q e(e60.g gVar, q qVar, m mVar, boolean z11) {
        q qVarE;
        if (qVar == null) {
            a(8);
        }
        if (mVar == null) {
            a(9);
        }
        for (q qVar2 = (q) qVar.a(); qVar2 != null && qVar2.getVisibility() != f60944f; qVar2 = (q) w50.i.q(qVar2, q.class)) {
            if (!qVar2.getVisibility().e(gVar, qVar2, mVar, z11)) {
                return qVar2;
            }
        }
        if (!(qVar instanceof s40.q0) || (qVarE = e(gVar, ((s40.q0) qVar).P(), mVar, z11)) == null) {
            return null;
        }
        return qVarE;
    }

    public static boolean f(m mVar, m mVar2) {
        if (mVar == null) {
            a(6);
        }
        if (mVar2 == null) {
            a(7);
        }
        h1 h1VarJ = w50.i.j(mVar2);
        if (h1VarJ != h1.f60916a) {
            return h1VarJ.equals(w50.i.j(mVar));
        }
        return false;
    }

    public static boolean g(u uVar) {
        if (uVar == null) {
            a(14);
        }
        return uVar == f60939a || uVar == f60940b;
    }

    public static boolean h(q qVar, m mVar, boolean z11) {
        if (qVar == null) {
            a(2);
        }
        if (mVar == null) {
            a(3);
        }
        return e(f60952n, qVar, mVar, z11) == null;
    }

    private static void i(u uVar) {
        f60955q.put(uVar.b(), uVar);
    }

    public static u j(w1 w1Var) {
        if (w1Var == null) {
            a(15);
        }
        u uVar = f60955q.get(w1Var);
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + w1Var);
    }
}
