package d50;

import d50.c0;

/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t50.c f23089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t50.c f23090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t50.c f23091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t50.c f23092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f23093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t50.c[] f23094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l0<c0> f23095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c0 f23096h;

    static {
        t50.c cVar = new t50.c("org.jspecify.nullness");
        f23089a = cVar;
        t50.c cVar2 = new t50.c("org.jspecify.annotations");
        f23090b = cVar2;
        t50.c cVar3 = new t50.c("io.reactivex.rxjava3.annotations");
        f23091c = cVar3;
        t50.c cVar4 = new t50.c("org.checkerframework.checker.nullness.compatqual");
        f23092d = cVar4;
        String strA = cVar3.a();
        f23093e = strA;
        f23094f = new t50.c[]{new t50.c(strA + ".Nullable"), new t50.c(strA + ".NonNull")};
        t50.c cVar5 = new t50.c("org.jetbrains.annotations");
        c0.a aVar = c0.f23097d;
        l30.s sVarA = l30.z.a(cVar5, aVar.a());
        l30.s sVarA2 = l30.z.a(new t50.c("androidx.annotation"), aVar.a());
        l30.s sVarA3 = l30.z.a(new t50.c("android.support.annotation"), aVar.a());
        l30.s sVarA4 = l30.z.a(new t50.c("android.annotation"), aVar.a());
        l30.s sVarA5 = l30.z.a(new t50.c("com.android.annotations"), aVar.a());
        l30.s sVarA6 = l30.z.a(new t50.c("org.eclipse.jdt.annotation"), aVar.a());
        l30.s sVarA7 = l30.z.a(new t50.c("org.checkerframework.checker.nullness.qual"), aVar.a());
        l30.s sVarA8 = l30.z.a(cVar4, aVar.a());
        l30.s sVarA9 = l30.z.a(new t50.c("javax.annotation"), aVar.a());
        l30.s sVarA10 = l30.z.a(new t50.c("edu.umd.cs.findbugs.annotations"), aVar.a());
        l30.s sVarA11 = l30.z.a(new t50.c("io.reactivex.annotations"), aVar.a());
        t50.c cVar6 = new t50.c("androidx.annotation.RecentlyNullable");
        p0 p0Var = p0.WARN;
        l30.s sVarA12 = l30.z.a(cVar6, new c0(p0Var, null, null, 4, null));
        l30.s sVarA13 = l30.z.a(new t50.c("androidx.annotation.RecentlyNonNull"), new c0(p0Var, null, null, 4, null));
        l30.s sVarA14 = l30.z.a(new t50.c("lombok"), aVar.a());
        l30.k kVar = new l30.k(2, 1);
        p0 p0Var2 = p0.STRICT;
        f23095g = new n0(kotlin.collections.r0.l(sVarA, sVarA2, sVarA3, sVarA4, sVarA5, sVarA6, sVarA7, sVarA8, sVarA9, sVarA10, sVarA11, sVarA12, sVarA13, sVarA14, l30.z.a(cVar, new c0(p0Var, kVar, p0Var2)), l30.z.a(cVar2, new c0(p0Var, new l30.k(2, 1), p0Var2)), l30.z.a(cVar3, new c0(p0Var, new l30.k(1, 8), p0Var2)), l30.z.a(new t50.c("jakarta.annotation"), new c0(p0Var, new l30.k(2, 4), p0Var2))));
        f23096h = new c0(p0Var, null, null, 4, null);
    }

    public static final h0 a(l30.k configuredKotlinVersion) {
        kotlin.jvm.internal.s.i(configuredKotlinVersion, "configuredKotlinVersion");
        c0 c0Var = f23096h;
        p0 p0VarC = (c0Var.d() == null || c0Var.d().compareTo(configuredKotlinVersion) > 0) ? c0Var.c() : c0Var.b();
        return new h0(p0VarC, b(p0VarC), null, 4, null);
    }

    public static final p0 b(p0 globalReportLevel) {
        kotlin.jvm.internal.s.i(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == p0.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    public static final p0 c(t50.c annotationFqName, l30.k configuredKotlinVersion) {
        kotlin.jvm.internal.s.i(annotationFqName, "annotationFqName");
        kotlin.jvm.internal.s.i(configuredKotlinVersion, "configuredKotlinVersion");
        return f(annotationFqName, l0.f23179a.a(), configuredKotlinVersion);
    }

    public static final t50.c d() {
        return f23090b;
    }

    public static final t50.c[] e() {
        return f23094f;
    }

    public static final p0 f(t50.c annotation, l0<? extends p0> configuredReportLevels, l30.k configuredKotlinVersion) {
        kotlin.jvm.internal.s.i(annotation, "annotation");
        kotlin.jvm.internal.s.i(configuredReportLevels, "configuredReportLevels");
        kotlin.jvm.internal.s.i(configuredKotlinVersion, "configuredKotlinVersion");
        p0 p0VarA = configuredReportLevels.a(annotation);
        if (p0VarA != null) {
            return p0VarA;
        }
        c0 c0VarA = f23095g.a(annotation);
        return c0VarA == null ? p0.IGNORE : (c0VarA.d() == null || c0VarA.d().compareTo(configuredKotlinVersion) > 0) ? c0VarA.c() : c0VarA.b();
    }
}
