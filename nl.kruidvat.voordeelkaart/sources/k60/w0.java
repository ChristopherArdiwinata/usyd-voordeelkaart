package k60;

import java.util.List;
import k60.q1;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f43277a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z30.l<l60.g, e1> f43278b = a.f43279a;

    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    static final class a implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f43279a = new a();

        a() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(l60.g gVar) {
            kotlin.jvm.internal.s.i(gVar, "<unused var>");
            return null;
        }
    }

    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e1 f43280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x1 f43281b;

        public b(e1 e1Var, x1 x1Var) {
            this.f43280a = e1Var;
            this.f43281b = x1Var;
        }

        public final e1 a() {
            return this.f43280a;
        }

        public final x1 b() {
            return this.f43281b;
        }
    }

    private w0() {
    }

    public static final e1 c(p40.k1 k1Var, List<? extends d2> arguments) {
        kotlin.jvm.internal.s.i(k1Var, "<this>");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        return new o1(q1.a.f43252a, false).i(p1.f43239e.a(null, k1Var, arguments), t1.f43260b.k());
    }

    private final d60.k d(x1 x1Var, List<? extends d2> list, l60.g gVar) {
        p40.h hVarH = x1Var.h();
        if (hVarH instanceof p40.l1) {
            return ((p40.l1) hVarH).o().m();
        }
        if (hVarH instanceof p40.e) {
            if (gVar == null) {
                gVar = a60.e.r(a60.e.s(hVarH));
            }
            return list.isEmpty() ? s40.a0.b((p40.e) hVarH, gVar) : s40.a0.a((p40.e) hVarH, y1.f43300c.b(x1Var, list), gVar);
        }
        if (hVarH instanceof p40.k1) {
            m60.h hVar = m60.h.SCOPE_FOR_ABBREVIATION_TYPE;
            String string = ((p40.k1) hVarH).getName().toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            return m60.l.a(hVar, true, string);
        }
        if (x1Var instanceof s0) {
            return ((s0) x1Var).e();
        }
        throw new IllegalStateException("Unsupported classifier: " + hVarH + " for constructor: " + x1Var);
    }

    public static final o2 e(e1 lowerBound, e1 upperBound) {
        kotlin.jvm.internal.s.i(lowerBound, "lowerBound");
        kotlin.jvm.internal.s.i(upperBound, "upperBound");
        return kotlin.jvm.internal.s.e(lowerBound, upperBound) ? lowerBound : new l0(lowerBound, upperBound);
    }

    public static final e1 f(t1 attributes, y50.q constructor, boolean z11) {
        kotlin.jvm.internal.s.i(attributes, "attributes");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        return m(attributes, constructor, kotlin.collections.u.n(), z11, m60.l.a(m60.h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    private final b g(x1 x1Var, l60.g gVar, List<? extends d2> list) {
        p40.h hVarF;
        p40.h hVarH = x1Var.h();
        if (hVarH == null || (hVarF = gVar.f(hVarH)) == null) {
            return null;
        }
        if (hVarF instanceof p40.k1) {
            return new b(c((p40.k1) hVarF, list), null);
        }
        x1 x1VarG = hVarF.j().g(gVar);
        kotlin.jvm.internal.s.h(x1VarG, "refine(...)");
        return new b(null, x1VarG);
    }

    public static final e1 h(t1 attributes, p40.e descriptor, List<? extends d2> arguments) {
        kotlin.jvm.internal.s.i(attributes, "attributes");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        x1 x1VarJ = descriptor.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        return k(attributes, x1VarJ, arguments, false, null, 16, null);
    }

    public static final e1 i(t1 attributes, x1 constructor, List<? extends d2> arguments, boolean z11) {
        kotlin.jvm.internal.s.i(attributes, "attributes");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        return k(attributes, constructor, arguments, z11, null, 16, null);
    }

    public static final e1 j(t1 attributes, x1 constructor, List<? extends d2> arguments, boolean z11, l60.g gVar) {
        kotlin.jvm.internal.s.i(attributes, "attributes");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z11 || constructor.h() == null) {
            return n(attributes, constructor, arguments, z11, f43277a.d(constructor, arguments, gVar), new u0(constructor, arguments, attributes, z11));
        }
        p40.h hVarH = constructor.h();
        kotlin.jvm.internal.s.f(hVarH);
        e1 e1VarO = hVarH.o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        return e1VarO;
    }

    public static /* synthetic */ e1 k(t1 t1Var, x1 x1Var, List list, boolean z11, l60.g gVar, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            gVar = null;
        }
        return j(t1Var, x1Var, list, z11, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 l(x1 x1Var, List list, t1 t1Var, boolean z11, l60.g refiner) {
        kotlin.jvm.internal.s.i(refiner, "refiner");
        b bVarG = f43277a.g(x1Var, refiner, list);
        if (bVarG == null) {
            return null;
        }
        e1 e1VarA = bVarG.a();
        if (e1VarA != null) {
            return e1VarA;
        }
        x1 x1VarB = bVarG.b();
        kotlin.jvm.internal.s.f(x1VarB);
        return j(t1Var, x1VarB, list, z11, refiner);
    }

    public static final e1 m(t1 attributes, x1 constructor, List<? extends d2> arguments, boolean z11, d60.k memberScope) {
        kotlin.jvm.internal.s.i(attributes, "attributes");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        kotlin.jvm.internal.s.i(memberScope, "memberScope");
        f1 f1Var = new f1(constructor, arguments, z11, memberScope, new v0(constructor, arguments, attributes, z11, memberScope));
        return attributes.isEmpty() ? f1Var : new g1(f1Var, attributes);
    }

    public static final e1 n(t1 attributes, x1 constructor, List<? extends d2> arguments, boolean z11, d60.k memberScope, z30.l<? super l60.g, ? extends e1> refinedTypeFactory) {
        kotlin.jvm.internal.s.i(attributes, "attributes");
        kotlin.jvm.internal.s.i(constructor, "constructor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        kotlin.jvm.internal.s.i(memberScope, "memberScope");
        kotlin.jvm.internal.s.i(refinedTypeFactory, "refinedTypeFactory");
        f1 f1Var = new f1(constructor, arguments, z11, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? f1Var : new g1(f1Var, attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 o(x1 x1Var, List list, t1 t1Var, boolean z11, d60.k kVar, l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        b bVarG = f43277a.g(x1Var, kotlinTypeRefiner, list);
        if (bVarG == null) {
            return null;
        }
        e1 e1VarA = bVarG.a();
        if (e1VarA != null) {
            return e1VarA;
        }
        x1 x1VarB = bVarG.b();
        kotlin.jvm.internal.s.f(x1VarB);
        return m(t1Var, x1VarB, list, z11, kVar);
    }
}
