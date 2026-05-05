package y40;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o0;
import o50.c;
import q50.b;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static final z40.a A;
    private static final z40.a B;
    private static final z40.a C;
    private static final z40.a D;
    private static final z40.a E;
    private static final z40.a F;
    private static final z40.b G;
    private static final z40.b H;
    private static final z40.b I;
    private static final z40.a J;
    private static final z40.a K;
    private static final z40.a L;
    private static final z40.a M;
    private static final z40.a N;
    private static final z40.a O;
    private static final z40.a P;
    private static final z40.b Q;
    private static final z40.b R;
    private static final z40.a S;
    private static final z40.a T;
    private static final z40.a U;
    private static final z40.a V;
    private static final z40.a W;
    private static final z40.a X;
    private static final z40.a Y;
    private static final z40.b Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f89734a = {o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1)), o0.f(new kotlin.jvm.internal.z(a.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1))};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final z40.a f89735a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z40.a f89736b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final z40.a f89737b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z40.a f89738c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final z40.a f89739c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z40.a f89740d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final z40.a f89741d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z40.a f89742e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final z40.a f89743e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final z40.a f89744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final z40.a f89745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final z40.a f89746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final z40.b f89747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final z40.b f89748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final z40.b f89749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final z40.a f89750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final z40.a f89751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final z40.a f89752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final z40.a f89753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final z40.a f89754p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final z40.a f89755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final z40.a f89756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final z40.b f89757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final z40.a f89758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final z40.a f89759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final z40.b f89760v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final z40.b f89761w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final z40.b f89762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final z40.a f89763y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final z40.a f89764z;

    static {
        b.C0970b HAS_ANNOTATIONS = q50.b.f62474c;
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89736b = z40.c.a(new z40.d(HAS_ANNOTATIONS));
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89738c = z40.c.b(new z40.d(HAS_ANNOTATIONS));
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89740d = z40.c.c(new z40.d(HAS_ANNOTATIONS));
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89742e = z40.c.g(new z40.d(HAS_ANNOTATIONS));
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89744f = z40.c.f(new z40.d(HAS_ANNOTATIONS));
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89745g = z40.c.j(new z40.d(HAS_ANNOTATIONS));
        kotlin.jvm.internal.s.h(HAS_ANNOTATIONS, "HAS_ANNOTATIONS");
        f89746h = z40.c.h(new z40.d(HAS_ANNOTATIONS));
        f89747i = z40.c.e(new kotlin.jvm.internal.z() { // from class: y40.a.i
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.f) obj).i());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.f) obj).s(((Number) obj2).intValue());
            }
        });
        f89748j = z40.c.k(new kotlin.jvm.internal.z() { // from class: y40.a.o
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.f) obj).i());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.f) obj).s(((Number) obj2).intValue());
            }
        });
        e eVar = new kotlin.jvm.internal.z() { // from class: y40.a.e
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.f) obj).i());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.f) obj).s(((Number) obj2).intValue());
            }
        };
        b.d<c.EnumC0877c> CLASS_KIND = q50.b.f62477f;
        kotlin.jvm.internal.s.h(CLASS_KIND, "CLASS_KIND");
        r30.a<y40.b> aVarB = y40.b.b();
        r30.a<y40.b> aVarB2 = y40.b.b();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(aVarB2, 10));
        Iterator<y40.b> it = aVarB2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        f89749k = new z40.b(eVar, CLASS_KIND, aVarB, arrayList);
        b.C0970b IS_INNER = q50.b.f62478g;
        kotlin.jvm.internal.s.h(IS_INNER, "IS_INNER");
        f89750l = z40.c.a(new z40.d(IS_INNER));
        b.C0970b IS_DATA = q50.b.f62479h;
        kotlin.jvm.internal.s.h(IS_DATA, "IS_DATA");
        f89751m = z40.c.a(new z40.d(IS_DATA));
        b.C0970b IS_EXTERNAL_CLASS = q50.b.f62480i;
        kotlin.jvm.internal.s.h(IS_EXTERNAL_CLASS, "IS_EXTERNAL_CLASS");
        f89752n = z40.c.a(new z40.d(IS_EXTERNAL_CLASS));
        b.C0970b IS_EXPECT_CLASS = q50.b.f62481j;
        kotlin.jvm.internal.s.h(IS_EXPECT_CLASS, "IS_EXPECT_CLASS");
        f89753o = z40.c.a(new z40.d(IS_EXPECT_CLASS));
        b.C0970b IS_VALUE_CLASS = q50.b.f62482k;
        kotlin.jvm.internal.s.h(IS_VALUE_CLASS, "IS_VALUE_CLASS");
        f89754p = z40.c.a(new z40.d(IS_VALUE_CLASS));
        b.C0970b IS_FUN_INTERFACE = q50.b.f62483l;
        kotlin.jvm.internal.s.h(IS_FUN_INTERFACE, "IS_FUN_INTERFACE");
        f89755q = z40.c.a(new z40.d(IS_FUN_INTERFACE));
        b.C0970b HAS_ENUM_ENTRIES = q50.b.f62484m;
        kotlin.jvm.internal.s.h(HAS_ENUM_ENTRIES, "HAS_ENUM_ENTRIES");
        f89756r = z40.c.a(new z40.d(HAS_ENUM_ENTRIES));
        f89757s = z40.c.k(new kotlin.jvm.internal.z() { // from class: y40.a.p
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.i) obj).c());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.i) obj).f(((Number) obj2).intValue());
            }
        });
        b.C0970b IS_SECONDARY = q50.b.f62485n;
        kotlin.jvm.internal.s.h(IS_SECONDARY, "IS_SECONDARY");
        f89758t = z40.c.b(new z40.d(IS_SECONDARY));
        b.C0970b IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = q50.b.f62486o;
        kotlin.jvm.internal.s.h(IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES, "IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES");
        f89759u = z40.c.b(new z40.d(IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES));
        f89760v = z40.c.d(new kotlin.jvm.internal.z() { // from class: y40.a.f
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((r) obj).e());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((r) obj).j(((Number) obj2).intValue());
            }
        });
        f89761w = z40.c.k(new kotlin.jvm.internal.z() { // from class: y40.a.k
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((r) obj).e());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((r) obj).j(((Number) obj2).intValue());
            }
        });
        f89762x = z40.c.e(new kotlin.jvm.internal.z() { // from class: y40.a.j
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((r) obj).e());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((r) obj).j(((Number) obj2).intValue());
            }
        });
        b.C0970b IS_OPERATOR = q50.b.f62489r;
        kotlin.jvm.internal.s.h(IS_OPERATOR, "IS_OPERATOR");
        f89763y = z40.c.c(new z40.d(IS_OPERATOR));
        b.C0970b IS_INFIX = q50.b.f62490s;
        kotlin.jvm.internal.s.h(IS_INFIX, "IS_INFIX");
        f89764z = z40.c.c(new z40.d(IS_INFIX));
        b.C0970b IS_INLINE = q50.b.f62491t;
        kotlin.jvm.internal.s.h(IS_INLINE, "IS_INLINE");
        A = z40.c.c(new z40.d(IS_INLINE));
        b.C0970b IS_TAILREC = q50.b.f62492u;
        kotlin.jvm.internal.s.h(IS_TAILREC, "IS_TAILREC");
        B = z40.c.c(new z40.d(IS_TAILREC));
        b.C0970b IS_EXTERNAL_FUNCTION = q50.b.f62493v;
        kotlin.jvm.internal.s.h(IS_EXTERNAL_FUNCTION, "IS_EXTERNAL_FUNCTION");
        C = z40.c.c(new z40.d(IS_EXTERNAL_FUNCTION));
        b.C0970b IS_SUSPEND = q50.b.f62494w;
        kotlin.jvm.internal.s.h(IS_SUSPEND, "IS_SUSPEND");
        D = z40.c.c(new z40.d(IS_SUSPEND));
        b.C0970b IS_EXPECT_FUNCTION = q50.b.f62495x;
        kotlin.jvm.internal.s.h(IS_EXPECT_FUNCTION, "IS_EXPECT_FUNCTION");
        E = z40.c.c(new z40.d(IS_EXPECT_FUNCTION));
        b.C0970b IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = q50.b.f62496y;
        kotlin.jvm.internal.s.h(IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES, "IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES");
        F = z40.c.c(new z40.d(IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES));
        G = z40.c.k(new kotlin.jvm.internal.z() { // from class: y40.a.l
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).g());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((s) obj).m(((Number) obj2).intValue());
            }
        });
        H = z40.c.e(new kotlin.jvm.internal.z() { // from class: y40.a.g
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).g());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((s) obj).m(((Number) obj2).intValue());
            }
        });
        I = z40.c.d(new kotlin.jvm.internal.z() { // from class: y40.a.d
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).g());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((s) obj).m(((Number) obj2).intValue());
            }
        });
        b.C0970b IS_VAR = q50.b.A;
        kotlin.jvm.internal.s.h(IS_VAR, "IS_VAR");
        J = z40.c.g(new z40.d(IS_VAR));
        b.C0970b IS_CONST = q50.b.D;
        kotlin.jvm.internal.s.h(IS_CONST, "IS_CONST");
        K = z40.c.g(new z40.d(IS_CONST));
        b.C0970b IS_LATEINIT = q50.b.E;
        kotlin.jvm.internal.s.h(IS_LATEINIT, "IS_LATEINIT");
        L = z40.c.g(new z40.d(IS_LATEINIT));
        b.C0970b HAS_CONSTANT = q50.b.F;
        kotlin.jvm.internal.s.h(HAS_CONSTANT, "HAS_CONSTANT");
        M = z40.c.g(new z40.d(HAS_CONSTANT));
        b.C0970b IS_EXTERNAL_PROPERTY = q50.b.G;
        kotlin.jvm.internal.s.h(IS_EXTERNAL_PROPERTY, "IS_EXTERNAL_PROPERTY");
        N = z40.c.g(new z40.d(IS_EXTERNAL_PROPERTY));
        b.C0970b IS_DELEGATED = q50.b.H;
        kotlin.jvm.internal.s.h(IS_DELEGATED, "IS_DELEGATED");
        O = z40.c.g(new z40.d(IS_DELEGATED));
        b.C0970b IS_EXPECT_PROPERTY = q50.b.I;
        kotlin.jvm.internal.s.h(IS_EXPECT_PROPERTY, "IS_EXPECT_PROPERTY");
        P = z40.c.g(new z40.d(IS_EXPECT_PROPERTY));
        Q = z40.c.k(new kotlin.jvm.internal.z() { // from class: y40.a.m
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((t) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((t) obj).c(((Number) obj2).intValue());
            }
        });
        R = z40.c.e(new kotlin.jvm.internal.z() { // from class: y40.a.h
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((t) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((t) obj).c(((Number) obj2).intValue());
            }
        });
        b.C0970b IS_NOT_DEFAULT = q50.b.N;
        kotlin.jvm.internal.s.h(IS_NOT_DEFAULT, "IS_NOT_DEFAULT");
        S = z40.c.f(new z40.d(IS_NOT_DEFAULT));
        b.C0970b IS_EXTERNAL_ACCESSOR = q50.b.O;
        kotlin.jvm.internal.s.h(IS_EXTERNAL_ACCESSOR, "IS_EXTERNAL_ACCESSOR");
        T = z40.c.f(new z40.d(IS_EXTERNAL_ACCESSOR));
        b.C0970b IS_INLINE_ACCESSOR = q50.b.P;
        kotlin.jvm.internal.s.h(IS_INLINE_ACCESSOR, "IS_INLINE_ACCESSOR");
        U = z40.c.f(new z40.d(IS_INLINE_ACCESSOR));
        V = z40.c.i(new z40.d(0, 1, 1));
        b.C0970b c0970b = q50.b.f62472a;
        W = z40.c.i(new z40.d(c0970b.f62499a + 1, c0970b.f62500b, 1));
        b.C0970b c0970b2 = q50.b.f62473b;
        X = z40.c.i(new z40.d(c0970b2.f62499a + 1, c0970b2.f62500b, 1));
        Y = new z40.a(new kotlin.jvm.internal.z() { // from class: y40.a.c
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((w) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((w) obj).d(((Number) obj2).intValue());
            }
        }, new z40.d(0, 1, 1));
        Z = z40.c.k(new kotlin.jvm.internal.z() { // from class: y40.a.n
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((v) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((v) obj).f(((Number) obj2).intValue());
            }
        });
        b.C0970b DECLARES_DEFAULT_VALUE = q50.b.K;
        kotlin.jvm.internal.s.h(DECLARES_DEFAULT_VALUE, "DECLARES_DEFAULT_VALUE");
        f89735a0 = z40.c.j(new z40.d(DECLARES_DEFAULT_VALUE));
        b.C0970b IS_CROSSINLINE = q50.b.L;
        kotlin.jvm.internal.s.h(IS_CROSSINLINE, "IS_CROSSINLINE");
        f89737b0 = z40.c.j(new z40.d(IS_CROSSINLINE));
        b.C0970b IS_NOINLINE = q50.b.M;
        kotlin.jvm.internal.s.h(IS_NOINLINE, "IS_NOINLINE");
        f89739c0 = z40.c.j(new z40.d(IS_NOINLINE));
        C1312a c1312a = new kotlin.jvm.internal.z() { // from class: y40.a.a
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.m) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.m) obj).e(((Number) obj2).intValue());
            }
        };
        b.C0970b IS_NEGATED = q50.b.Q;
        kotlin.jvm.internal.s.h(IS_NEGATED, "IS_NEGATED");
        f89741d0 = new z40.a(c1312a, new z40.d(IS_NEGATED));
        b bVar = new kotlin.jvm.internal.z() { // from class: y40.a.b
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.m) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.m) obj).e(((Number) obj2).intValue());
            }
        };
        b.C0970b IS_NULL_CHECK_PREDICATE = q50.b.R;
        kotlin.jvm.internal.s.h(IS_NULL_CHECK_PREDICATE, "IS_NULL_CHECK_PREDICATE");
        f89743e0 = new z40.a(bVar, new z40.d(IS_NULL_CHECK_PREDICATE));
    }

    public static final y40.b a(y40.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        return (y40.b) f89749k.a(fVar, f89734a[9]);
    }

    public static final boolean b(y40.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        return f89754p.a(fVar, f89734a[14]);
    }
}
