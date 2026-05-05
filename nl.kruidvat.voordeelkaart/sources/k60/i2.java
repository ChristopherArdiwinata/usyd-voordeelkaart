package k60;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m40.p;

/* JADX INFO: compiled from: TypeSubstitutor.java */
/* JADX INFO: loaded from: classes5.dex */
public class i2 implements o60.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i2 f43202b = h(g2.f43190b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2 f43203a;

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    static class a implements z30.l<t50.c, Boolean> {
        a() {
        }

        private static /* synthetic */ void a(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // z30.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(t50.c cVar) {
            if (cVar == null) {
                a(0);
            }
            return Boolean.valueOf(!cVar.equals(p.a.Q));
        }
    }

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43204a;

        static {
            int[] iArr = new int[d.values().length];
            f43204a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43204a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43204a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    private static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: TypeSubstitutor.java */
    private enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected i2(g2 g2Var) {
        if (g2Var == null) {
            a(7);
        }
        this.f43203a = g2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instruction units count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k60.i2.a(int):void");
    }

    private static void b(int i11, d2 d2Var, g2 g2Var) {
        if (i11 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + p(d2Var) + "; substitution: " + p(g2Var));
    }

    public static p2 c(p2 p2Var, d2 d2Var) {
        if (p2Var == null) {
            a(35);
        }
        if (d2Var == null) {
            a(36);
        }
        if (!d2Var.a()) {
            return d(p2Var, d2Var.b());
        }
        p2 p2Var2 = p2.OUT_VARIANCE;
        if (p2Var2 == null) {
            a(37);
        }
        return p2Var2;
    }

    public static p2 d(p2 p2Var, p2 p2Var2) {
        if (p2Var == null) {
            a(38);
        }
        if (p2Var2 == null) {
            a(39);
        }
        p2 p2Var3 = p2.INVARIANT;
        if (p2Var == p2Var3) {
            if (p2Var2 == null) {
                a(40);
            }
            return p2Var2;
        }
        if (p2Var2 == p2Var3) {
            if (p2Var == null) {
                a(41);
            }
            return p2Var;
        }
        if (p2Var == p2Var2) {
            if (p2Var2 == null) {
                a(42);
            }
            return p2Var2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + p2Var + "' and projection kind '" + p2Var2 + "' cannot be combined");
    }

    private static d e(p2 p2Var, p2 p2Var2) {
        p2 p2Var3 = p2.IN_VARIANCE;
        return (p2Var == p2Var3 && p2Var2 == p2.OUT_VARIANCE) ? d.OUT_IN_IN_POSITION : (p2Var == p2.OUT_VARIANCE && p2Var2 == p2Var3) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    public static i2 f(Map<x1, d2> map) {
        if (map == null) {
            a(5);
        }
        return h(y1.j(map));
    }

    public static i2 g(t0 t0Var) {
        if (t0Var == null) {
            a(6);
        }
        return h(y1.i(t0Var.M0(), t0Var.K0()));
    }

    public static i2 h(g2 g2Var) {
        if (g2Var == null) {
            a(0);
        }
        return new i2(g2Var);
    }

    public static i2 i(g2 g2Var, g2 g2Var2) {
        if (g2Var == null) {
            a(3);
        }
        if (g2Var2 == null) {
            a(4);
        }
        return h(e0.i(g2Var, g2Var2));
    }

    private static q40.h j(q40.h hVar) {
        if (hVar == null) {
            a(33);
        }
        return !hVar.v0(p.a.Q) ? hVar : new q40.p(hVar, new a());
    }

    private static d2 m(t0 t0Var, d2 d2Var, p40.l1 l1Var, d2 d2Var2) {
        if (t0Var == null) {
            a(26);
        }
        if (d2Var == null) {
            a(27);
        }
        if (d2Var2 == null) {
            a(28);
        }
        if (!t0Var.getAnnotations().v0(p.a.Q)) {
            if (d2Var == null) {
                a(29);
            }
            return d2Var;
        }
        x1 x1VarM0 = d2Var.getType().M0();
        if (!(x1VarM0 instanceof l60.n)) {
            return d2Var;
        }
        d2 d2VarS = ((l60.n) x1VarM0).s();
        p2 p2VarB = d2VarS.b();
        d dVarE = e(d2Var2.b(), p2VarB);
        d dVar = d.OUT_IN_IN_POSITION;
        return dVarE == dVar ? new f2(d2VarS.getType()) : (l1Var != null && e(l1Var.k(), p2VarB) == dVar) ? new f2(d2VarS.getType()) : d2Var;
    }

    private static String p(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (u60.c.a(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    private d2 s(d2 d2Var, int i11) throws c {
        t0 type = d2Var.getType();
        p2 p2VarB = d2Var.b();
        if (type.M0().h() instanceof p40.l1) {
            return d2Var;
        }
        e1 e1VarB = i1.b(type);
        t0 t0VarQ = e1VarB != null ? n().q(e1VarB, p2.INVARIANT) : null;
        t0 t0VarB = h2.b(type, t(type.M0().getParameters(), type.K0(), i11), this.f43203a.d(type.getAnnotations()));
        if ((t0VarB instanceof e1) && (t0VarQ instanceof e1)) {
            t0VarB = i1.j((e1) t0VarB, (e1) t0VarQ);
        }
        return new f2(p2VarB, t0VarB);
    }

    private List<d2> t(List<p40.l1> list, List<d2> list2, int i11) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z11 = false;
        for (int i12 = 0; i12 < list.size(); i12++) {
            p40.l1 l1Var = list.get(i12);
            d2 d2Var = list2.get(i12);
            d2 d2VarV = v(d2Var, l1Var, i11 + 1);
            int i13 = b.f43204a[e(l1Var.k(), d2VarV.b()).ordinal()];
            if (i13 == 1 || i13 == 2) {
                d2VarV = l2.s(l1Var);
            } else if (i13 == 3) {
                p2 p2VarK = l1Var.k();
                p2 p2Var = p2.INVARIANT;
                if (p2VarK != p2Var && !d2VarV.a()) {
                    d2VarV = new f2(p2Var, d2VarV.getType());
                }
            }
            if (d2VarV != d2Var) {
                z11 = true;
            }
            arrayList.add(d2VarV);
        }
        return !z11 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private d2 v(d2 d2Var, p40.l1 l1Var, int i11) throws c {
        if (d2Var == null) {
            a(18);
        }
        b(i11, d2Var, this.f43203a);
        if (!d2Var.a()) {
            t0 type = d2Var.getType();
            if (type instanceof m2) {
                m2 m2Var = (m2) type;
                o2 o2VarF0 = m2Var.F0();
                t0 t0VarE0 = m2Var.e0();
                d2 d2VarV = v(new f2(d2Var.b(), o2VarF0), l1Var, i11 + 1);
                return d2VarV.a() ? d2VarV : new f2(d2VarV.b(), n2.d(d2VarV.getType().P0(), q(t0VarE0, d2Var.b())));
            }
            if (!g0.a(type) && !(type.P0() instanceof d1)) {
                d2 d2VarE = this.f43203a.e(type);
                d2 d2VarM = d2VarE != null ? m(type, d2VarE, l1Var, d2Var) : null;
                p2 p2VarB = d2Var.b();
                if (d2VarM == null && n0.b(type) && !v1.b(type)) {
                    k0 k0VarA = n0.a(type);
                    int i12 = i11 + 1;
                    d2 d2VarV2 = v(new f2(p2VarB, k0VarA.U0()), l1Var, i12);
                    d2 d2VarV3 = v(new f2(p2VarB, k0VarA.V0()), l1Var, i12);
                    p2 p2VarB2 = d2VarV2.b();
                    if (d2VarV2.getType() != k0VarA.U0() || d2VarV3.getType() != k0VarA.V0()) {
                        return new f2(p2VarB2, w0.e(h2.a(d2VarV2.getType()), h2.a(d2VarV3.getType())));
                    }
                } else if (!m40.j.o0(type) && !x0.a(type)) {
                    if (d2VarM != null) {
                        d dVarE = e(p2VarB, d2VarM.b());
                        if (!x50.e.f(type)) {
                            int i13 = b.f43204a[dVarE.ordinal()];
                            if (i13 == 1) {
                                throw new c("Out-projection in in-position");
                            }
                            if (i13 == 2) {
                                return new f2(p2.OUT_VARIANCE, type.M0().f().J());
                            }
                        }
                        x xVarA = v1.a(type);
                        if (d2VarM.a()) {
                            return d2VarM;
                        }
                        t0 t0VarZ0 = xVarA != null ? xVarA.z0(d2VarM.getType()) : l2.q(d2VarM.getType(), type.N0());
                        if (!type.getAnnotations().isEmpty()) {
                            t0VarZ0 = p60.d.C(t0VarZ0, new q40.o(t0VarZ0.getAnnotations(), j(this.f43203a.d(type.getAnnotations()))));
                        }
                        if (dVarE == d.NO_CONFLICT) {
                            p2VarB = d(p2VarB, d2VarM.b());
                        }
                        return new f2(p2VarB, t0VarZ0);
                    }
                    d2Var = s(d2Var, i11);
                    if (d2Var == null) {
                        a(25);
                    }
                }
            }
        }
        return d2Var;
    }

    public g2 k() {
        g2 g2Var = this.f43203a;
        if (g2Var == null) {
            a(8);
        }
        return g2Var;
    }

    public boolean l() {
        return this.f43203a.f();
    }

    public i2 n() {
        g2 g2Var = this.f43203a;
        return ((g2Var instanceof o0) && g2Var.b()) ? new i2(new o0(((o0) this.f43203a).j(), ((o0) this.f43203a).i(), false)) : this;
    }

    public t0 o(t0 t0Var, p2 p2Var) {
        if (t0Var == null) {
            a(9);
        }
        if (p2Var == null) {
            a(10);
        }
        if (l()) {
            if (t0Var == null) {
                a(11);
            }
            return t0Var;
        }
        try {
            t0 type = v(new f2(p2Var, t0Var), null, 0).getType();
            if (type == null) {
                a(12);
            }
            return type;
        } catch (c e11) {
            m60.i iVarD = m60.l.d(m60.k.UNABLE_TO_SUBSTITUTE_TYPE, e11.getMessage());
            if (iVarD == null) {
                a(13);
            }
            return iVarD;
        }
    }

    public t0 q(t0 t0Var, p2 p2Var) {
        if (t0Var == null) {
            a(14);
        }
        if (p2Var == null) {
            a(15);
        }
        d2 d2VarR = r(new f2(p2Var, k().g(t0Var, p2Var)));
        if (d2VarR == null) {
            return null;
        }
        return d2VarR.getType();
    }

    public d2 r(d2 d2Var) {
        if (d2Var == null) {
            a(16);
        }
        d2 d2VarU = u(d2Var);
        return (this.f43203a.a() || this.f43203a.b()) ? q60.c.d(d2VarU, this.f43203a.b()) : d2VarU;
    }

    public d2 u(d2 d2Var) {
        if (d2Var == null) {
            a(17);
        }
        if (l()) {
            return d2Var;
        }
        try {
            return v(d2Var, null, 0);
        } catch (c unused) {
            return null;
        }
    }
}
