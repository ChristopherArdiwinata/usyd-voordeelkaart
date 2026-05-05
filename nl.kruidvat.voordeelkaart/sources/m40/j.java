package m40;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k60.e1;
import k60.f2;
import k60.l2;
import k60.p2;
import k60.t0;
import k60.u1;
import k60.w0;
import k60.x1;
import m40.p;
import p40.a1;
import p40.h0;
import p40.n0;
import p40.u0;
import p40.y;
import p40.y0;
import p40.z0;
import r40.a;
import r40.c;
import s40.f0;

/* JADX INFO: compiled from: KotlinBuiltIns.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t50.f f49202g = t50.f.l("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f49203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j60.i<f0> f49204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.i<e> f49205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i<Collection<u0>> f49206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.g<t50.f, p40.e> f49207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j60.n f49208f;

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class a implements z30.a<Collection<u0>> {
        a() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<u0> invoke() {
            return Arrays.asList(j.this.s().p0(p.B), j.this.s().p0(p.D), j.this.s().p0(p.E), j.this.s().p0(p.C));
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class b implements z30.a<e> {
        b() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(m.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (m mVar : m.values()) {
                e1 e1VarR = j.this.r(mVar.k().b());
                e1 e1VarR2 = j.this.r(mVar.i().b());
                enumMap.put(mVar, e1VarR2);
                map.put(e1VarR, e1VarR2);
                map2.put(e1VarR2, e1VarR);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class c implements z30.l<t50.f, p40.e> {
        c() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p40.e invoke(t50.f fVar) {
            p40.h hVarG = j.this.t().g(fVar, x40.d.FROM_BUILTINS);
            if (hVarG == null) {
                throw new AssertionError("Built-in class " + p.B.b(fVar) + " is not found");
            }
            if (hVarG instanceof p40.e) {
                return (p40.e) hVarG;
            }
            throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + hVarG);
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class d implements z30.a<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f49212a;

        d(f0 f0Var) {
            this.f49212a = f0Var;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (j.this.f49203a == null) {
                j.this.f49203a = this.f49212a;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + j.this.f49203a + " (attempting to reset to " + this.f49212a + ")");
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<m, e1> f49214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<t0, e1> f49215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<e1, e1> f49216c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        private static /* synthetic */ void a(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i11 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(Map<m, e1> map, Map<t0, e1> map2, Map<e1, e1> map3) {
            if (map == null) {
                a(0);
            }
            if (map2 == null) {
                a(1);
            }
            if (map3 == null) {
                a(2);
            }
            this.f49214a = map;
            this.f49215b = map2;
            this.f49216c = map3;
        }
    }

    protected j(j60.n nVar) {
        if (nVar == null) {
            a(0);
        }
        this.f49208f = nVar;
        this.f49206d = nVar.f(new a());
        this.f49205c = nVar.f(new b());
        this.f49207e = nVar.c(new c());
    }

    public static boolean A0(t0 t0Var) {
        if (t0Var == null) {
            a(131);
        }
        return j0(t0Var, p.a.K0.i());
    }

    private static t0 B(t0 t0Var, h0 h0Var) {
        t50.b bVarN;
        t50.b bVarA;
        p40.e eVarB;
        if (t0Var == null) {
            a(71);
        }
        if (h0Var == null) {
            a(72);
        }
        p40.h hVarH = t0Var.M0().h();
        if (hVarH == null) {
            return null;
        }
        t tVar = t.f49312a;
        if (!tVar.b(hVarH.getName()) || (bVarN = a60.e.n(hVarH)) == null || (bVarA = tVar.a(bVarN)) == null || (eVarB = y.b(h0Var, bVarA)) == null) {
            return null;
        }
        return eVarB.o();
    }

    public static boolean B0(t0 t0Var) {
        if (t0Var == null) {
            a(129);
        }
        return j0(t0Var, p.a.I0.i());
    }

    public static boolean C0(p40.m mVar) {
        if (mVar == null) {
            a(10);
        }
        while (mVar != null) {
            if (mVar instanceof n0) {
                return ((n0) mVar).e().h(p.A);
            }
            mVar = mVar.b();
        }
        return false;
    }

    public static boolean D0(t0 t0Var) {
        if (t0Var == null) {
            a(142);
        }
        return n0(t0Var, p.a.f49269f);
    }

    public static boolean E0(t0 t0Var) {
        if (t0Var == null) {
            a(132);
        }
        return y0(t0Var) || B0(t0Var) || z0(t0Var) || A0(t0Var);
    }

    public static m O(t0 t0Var) {
        if (t0Var == null) {
            a(92);
        }
        p40.h hVarH = t0Var.M0().h();
        if (hVarH == null) {
            return null;
        }
        return Q(hVarH);
    }

    public static m Q(p40.m mVar) {
        if (mVar == null) {
            a(77);
        }
        if (p.a.T0.contains(mVar.getName())) {
            return p.a.V0.get(w50.i.m(mVar));
        }
        return null;
    }

    private p40.e R(m mVar) {
        if (mVar == null) {
            a(16);
        }
        return q(mVar.k().b());
    }

    public static m T(p40.m mVar) {
        if (mVar == null) {
            a(76);
        }
        if (p.a.S0.contains(mVar.getName())) {
            return p.a.U0.get(w50.i.m(mVar));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r23) {
        /*
            Method dump skipped, instruction units count: 2222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m40.j.a(int):void");
    }

    public static boolean b0(p40.e eVar) {
        if (eVar == null) {
            a(108);
        }
        return e(eVar, p.a.f49261b);
    }

    public static boolean c0(t0 t0Var) {
        if (t0Var == null) {
            a(139);
        }
        return i0(t0Var, p.a.f49261b);
    }

    public static boolean d0(t0 t0Var) {
        if (t0Var == null) {
            a(88);
        }
        return i0(t0Var, p.a.f49275i);
    }

    private static boolean e(p40.h hVar, t50.d dVar) {
        if (hVar == null) {
            a(103);
        }
        if (dVar == null) {
            a(104);
        }
        return hVar.getName().equals(dVar.j()) && dVar.equals(w50.i.m(hVar));
    }

    public static boolean e0(t0 t0Var) {
        if (t0Var == null) {
            a(90);
        }
        return d0(t0Var) || r0(t0Var);
    }

    public static boolean f0(p40.e eVar) {
        if (eVar == null) {
            a(89);
        }
        return e(eVar, p.a.f49275i) || Q(eVar) != null;
    }

    public static boolean g0(t0 t0Var) {
        if (t0Var == null) {
            a(110);
        }
        return j0(t0Var, p.a.f49277j);
    }

    public static boolean h0(p40.m mVar) {
        if (mVar == null) {
            a(9);
        }
        return w50.i.r(mVar, m40.c.class, false) != null;
    }

    private static boolean i0(t0 t0Var, t50.d dVar) {
        if (t0Var == null) {
            a(97);
        }
        if (dVar == null) {
            a(98);
        }
        return x0(t0Var.M0(), dVar);
    }

    private static boolean j0(t0 t0Var, t50.d dVar) {
        if (t0Var == null) {
            a(134);
        }
        if (dVar == null) {
            a(135);
        }
        return i0(t0Var, dVar) && !t0Var.N0();
    }

    public static boolean k0(t0 t0Var) {
        if (t0Var == null) {
            a(141);
        }
        return q0(t0Var);
    }

    public static boolean l0(p40.m mVar) {
        if (mVar == null) {
            a(160);
        }
        if (mVar.J0().getAnnotations().v0(p.a.f49307y)) {
            return true;
        }
        if (mVar instanceof y0) {
            y0 y0Var = (y0) mVar;
            boolean zK = y0Var.K();
            z0 getter = y0Var.getGetter();
            a1 setter = y0Var.getSetter();
            if (getter != null && l0(getter) && (!zK || (setter != null && l0(setter)))) {
                return true;
            }
        }
        return false;
    }

    public static boolean m0(p40.e eVar) {
        if (eVar == null) {
            a(158);
        }
        return e(eVar, p.a.f49282l0);
    }

    private static boolean n0(t0 t0Var, t50.d dVar) {
        if (t0Var == null) {
            a(105);
        }
        if (dVar == null) {
            a(106);
        }
        return !t0Var.N0() && i0(t0Var, dVar);
    }

    public static boolean o0(t0 t0Var) {
        if (t0Var == null) {
            a(136);
        }
        return p0(t0Var) && !l2.l(t0Var);
    }

    public static boolean p0(t0 t0Var) {
        if (t0Var == null) {
            a(138);
        }
        return i0(t0Var, p.a.f49263c);
    }

    private p40.e q(String str) {
        if (str == null) {
            a(14);
        }
        p40.e eVarInvoke = this.f49207e.invoke(t50.f.i(str));
        if (eVarInvoke == null) {
            a(15);
        }
        return eVarInvoke;
    }

    public static boolean q0(t0 t0Var) {
        if (t0Var == null) {
            a(140);
        }
        return c0(t0Var) && t0Var.N0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e1 r(String str) {
        if (str == null) {
            a(47);
        }
        e1 e1VarO = q(str).o();
        if (e1VarO == null) {
            a(48);
        }
        return e1VarO;
    }

    public static boolean r0(t0 t0Var) {
        if (t0Var == null) {
            a(91);
        }
        p40.h hVarH = t0Var.M0().h();
        return (hVarH == null || Q(hVarH) == null) ? false : true;
    }

    public static boolean s0(p40.e eVar) {
        if (eVar == null) {
            a(96);
        }
        return T(eVar) != null;
    }

    public static boolean t0(t0 t0Var) {
        if (t0Var == null) {
            a(94);
        }
        return !t0Var.N0() && u0(t0Var);
    }

    public static boolean u0(t0 t0Var) {
        if (t0Var == null) {
            a(95);
        }
        p40.h hVarH = t0Var.M0().h();
        return (hVarH instanceof p40.e) && s0((p40.e) hVarH);
    }

    public static boolean v0(p40.e eVar) {
        if (eVar == null) {
            a(107);
        }
        return e(eVar, p.a.f49261b) || e(eVar, p.a.f49263c);
    }

    public static boolean w0(t0 t0Var) {
        return t0Var != null && n0(t0Var, p.a.f49273h);
    }

    public static boolean x0(x1 x1Var, t50.d dVar) {
        if (x1Var == null) {
            a(101);
        }
        if (dVar == null) {
            a(102);
        }
        p40.h hVarH = x1Var.h();
        return (hVarH instanceof p40.e) && e(hVarH, dVar);
    }

    public static boolean y0(t0 t0Var) {
        if (t0Var == null) {
            a(128);
        }
        return j0(t0Var, p.a.H0.i());
    }

    public static boolean z0(t0 t0Var) {
        if (t0Var == null) {
            a(130);
        }
        return j0(t0Var, p.a.J0.i());
    }

    public e1 A() {
        e1 e1VarS = S(m.DOUBLE);
        if (e1VarS == null) {
            a(62);
        }
        return e1VarS;
    }

    public e1 C() {
        e1 e1VarS = S(m.FLOAT);
        if (e1VarS == null) {
            a(61);
        }
        return e1VarS;
    }

    public p40.e D(int i11) {
        return q(p.b(i11));
    }

    public e1 E() {
        e1 e1VarS = S(m.INT);
        if (e1VarS == null) {
            a(59);
        }
        return e1VarS;
    }

    public p40.e F() {
        p40.e eVarP = p(p.a.f49282l0.m());
        if (eVarP == null) {
            a(21);
        }
        return eVarP;
    }

    public void F0(f0 f0Var) {
        if (f0Var == null) {
            a(1);
        }
        this.f49208f.e(new d(f0Var));
    }

    public e1 G() {
        e1 e1VarS = S(m.LONG);
        if (e1VarS == null) {
            a(60);
        }
        return e1VarS;
    }

    public p40.e H() {
        return q("Nothing");
    }

    public e1 I() {
        e1 e1VarO = H().o();
        if (e1VarO == null) {
            a(49);
        }
        return e1VarO;
    }

    public e1 J() {
        e1 e1VarT0 = i().Q0(true);
        if (e1VarT0 == null) {
            a(52);
        }
        return e1VarT0;
    }

    public e1 K() {
        e1 e1VarT0 = I().Q0(true);
        if (e1VarT0 == null) {
            a(50);
        }
        return e1VarT0;
    }

    public p40.e L() {
        return q("Number");
    }

    public e1 M() {
        e1 e1VarO = L().o();
        if (e1VarO == null) {
            a(56);
        }
        return e1VarO;
    }

    protected r40.c N() {
        c.b bVar = c.b.f64498a;
        if (bVar == null) {
            a(4);
        }
        return bVar;
    }

    public e1 P(m mVar) {
        if (mVar == null) {
            a(73);
        }
        e1 e1Var = this.f49205c.invoke().f49214a.get(mVar);
        if (e1Var == null) {
            a(74);
        }
        return e1Var;
    }

    public e1 S(m mVar) {
        if (mVar == null) {
            a(54);
        }
        e1 e1VarO = R(mVar).o();
        if (e1VarO == null) {
            a(55);
        }
        return e1VarO;
    }

    public e1 U() {
        e1 e1VarS = S(m.SHORT);
        if (e1VarS == null) {
            a(58);
        }
        return e1VarS;
    }

    protected j60.n V() {
        j60.n nVar = this.f49208f;
        if (nVar == null) {
            a(6);
        }
        return nVar;
    }

    public p40.e W() {
        return q("String");
    }

    public e1 X() {
        e1 e1VarO = W().o();
        if (e1VarO == null) {
            a(66);
        }
        return e1VarO;
    }

    public p40.e Y(int i11) {
        p40.e eVarP = p(p.f49251s.b(t50.f.i(p.d(i11))));
        if (eVarP == null) {
            a(18);
        }
        return eVarP;
    }

    public p40.e Z() {
        return q("Unit");
    }

    public e1 a0() {
        e1 e1VarO = Z().o();
        if (e1VarO == null) {
            a(65);
        }
        return e1VarO;
    }

    protected void f(boolean z11) {
        f0 f0Var = new f0(f49202g, this.f49208f, this, null);
        this.f49203a = f0Var;
        f0Var.N0(m40.b.f49194a.c().a(this.f49208f, this.f49203a, w(), N(), g(), z11));
        f0 f0Var2 = this.f49203a;
        f0Var2.V0(f0Var2);
    }

    protected r40.a g() {
        a.C1004a c1004a = a.C1004a.f64496a;
        if (c1004a == null) {
            a(3);
        }
        return c1004a;
    }

    public p40.e h() {
        return q("Any");
    }

    public e1 i() {
        e1 e1VarO = h().o();
        if (e1VarO == null) {
            a(51);
        }
        return e1VarO;
    }

    public p40.e j() {
        return q("Array");
    }

    public t0 k(t0 t0Var) {
        if (t0Var == null) {
            a(68);
        }
        t0 t0VarL = l(t0Var);
        if (t0VarL != null) {
            return t0VarL;
        }
        throw new IllegalStateException("not array: " + t0Var);
    }

    public t0 l(t0 t0Var) {
        t0 t0VarB;
        if (t0Var == null) {
            a(70);
        }
        if (d0(t0Var)) {
            if (t0Var.K0().size() != 1) {
                return null;
            }
            return t0Var.K0().get(0).getType();
        }
        t0 t0VarN = l2.n(t0Var);
        e1 e1Var = this.f49205c.invoke().f49216c.get(t0VarN);
        if (e1Var != null) {
            return e1Var;
        }
        h0 h0VarH = w50.i.h(t0VarN);
        if (h0VarH == null || (t0VarB = B(t0VarN, h0VarH)) == null) {
            return null;
        }
        return t0VarB;
    }

    public e1 m(p2 p2Var, t0 t0Var) {
        if (p2Var == null) {
            a(82);
        }
        if (t0Var == null) {
            a(83);
        }
        e1 e1VarN = n(p2Var, t0Var, q40.h.f62446x0.b());
        if (e1VarN == null) {
            a(84);
        }
        return e1VarN;
    }

    public e1 n(p2 p2Var, t0 t0Var, q40.h hVar) {
        if (p2Var == null) {
            a(78);
        }
        if (t0Var == null) {
            a(79);
        }
        if (hVar == null) {
            a(80);
        }
        e1 e1VarH = w0.h(u1.b(hVar), j(), Collections.singletonList(new f2(p2Var, t0Var)));
        if (e1VarH == null) {
            a(81);
        }
        return e1VarH;
    }

    public e1 o() {
        e1 e1VarS = S(m.BOOLEAN);
        if (e1VarS == null) {
            a(64);
        }
        return e1VarS;
    }

    public p40.e p(t50.c cVar) {
        if (cVar == null) {
            a(12);
        }
        p40.e eVarD = p40.s.d(s(), cVar, x40.d.FROM_BUILTINS);
        if (eVarD == null) {
            a(13);
        }
        return eVarD;
    }

    public f0 s() {
        if (this.f49203a == null) {
            this.f49203a = this.f49204b.invoke();
        }
        f0 f0Var = this.f49203a;
        if (f0Var == null) {
            a(7);
        }
        return f0Var;
    }

    public d60.k t() {
        d60.k kVarM = s().p0(p.B).m();
        if (kVarM == null) {
            a(11);
        }
        return kVarM;
    }

    public e1 u() {
        e1 e1VarS = S(m.BYTE);
        if (e1VarS == null) {
            a(57);
        }
        return e1VarS;
    }

    public e1 v() {
        e1 e1VarS = S(m.CHAR);
        if (e1VarS == null) {
            a(63);
        }
        return e1VarS;
    }

    protected Iterable<r40.b> w() {
        List listSingletonList = Collections.singletonList(new n40.a(this.f49208f, s()));
        if (listSingletonList == null) {
            a(5);
        }
        return listSingletonList;
    }

    public p40.e x() {
        p40.e eVarP = p(p.a.X);
        if (eVarP == null) {
            a(35);
        }
        return eVarP;
    }

    public p40.e y() {
        return q("Comparable");
    }

    public e1 z() {
        e1 e1VarJ = J();
        if (e1VarJ == null) {
            a(53);
        }
        return e1VarJ;
    }
}
