package d50;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a1;
import m40.p;

/* JADX INFO: compiled from: JvmAnnotationNames.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t50.c f23153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t50.c f23154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t50.c f23155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t50.c f23156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final t50.c f23157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t50.c f23158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final t50.c f23159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final t50.c f23160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final t50.c f23161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final t50.c f23162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final t50.c f23163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final t50.c f23164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final t50.c f23165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final t50.c f23166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final t50.c f23167o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final t50.c f23168p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Set<t50.c> f23169q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set<t50.c> f23170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Set<t50.c> f23171s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set<t50.c> f23172t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Set<t50.c> f23173u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set<t50.c> f23174v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Set<t50.c> f23175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map<t50.c, t50.c> f23176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final t50.c f23177y;

    static {
        t50.c cVar = new t50.c("org.jspecify.nullness.Nullable");
        f23153a = cVar;
        t50.c cVar2 = new t50.c("org.jspecify.nullness.NullMarked");
        f23154b = cVar2;
        t50.c cVar3 = new t50.c("org.jspecify.nullness.NullnessUnspecified");
        f23155c = cVar3;
        t50.c cVar4 = new t50.c("org.jspecify.annotations.NonNull");
        f23156d = cVar4;
        t50.c cVar5 = new t50.c("org.jspecify.annotations.Nullable");
        f23157e = cVar5;
        t50.c cVar6 = new t50.c("org.jspecify.annotations.NullMarked");
        f23158f = cVar6;
        t50.c cVar7 = new t50.c("org.jspecify.annotations.NullnessUnspecified");
        f23159g = cVar7;
        t50.c cVar8 = new t50.c("org.jspecify.annotations.NullUnmarked");
        f23160h = cVar8;
        f23161i = new t50.c("javax.annotation.meta.TypeQualifier");
        f23162j = new t50.c("javax.annotation.meta.TypeQualifierNickname");
        f23163k = new t50.c("javax.annotation.meta.TypeQualifierDefault");
        t50.c cVar9 = new t50.c("javax.annotation.Nonnull");
        f23164l = cVar9;
        t50.c cVar10 = new t50.c("javax.annotation.Nullable");
        f23165m = cVar10;
        t50.c cVar11 = new t50.c("javax.annotation.CheckForNull");
        f23166n = cVar11;
        f23167o = new t50.c("javax.annotation.ParametersAreNonnullByDefault");
        f23168p = new t50.c("javax.annotation.ParametersAreNullableByDefault");
        f23169q = a1.i(cVar9, cVar11);
        t50.c JETBRAINS_NOT_NULL_ANNOTATION = j0.f23141l;
        kotlin.jvm.internal.s.h(JETBRAINS_NOT_NULL_ANNOTATION, "JETBRAINS_NOT_NULL_ANNOTATION");
        Set<t50.c> setI = a1.i(JETBRAINS_NOT_NULL_ANNOTATION, cVar4, new t50.c("android.annotation.NonNull"), new t50.c("androidx.annotation.NonNull"), new t50.c("androidx.annotation.RecentlyNonNull"), new t50.c("androidx.annotation.NonNull"), new t50.c("com.android.annotations.NonNull"), new t50.c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new t50.c("org.checkerframework.checker.nullness.qual.NonNull"), new t50.c("edu.umd.cs.findbugs.annotations.NonNull"), new t50.c("io.reactivex.annotations.NonNull"), new t50.c("io.reactivex.rxjava3.annotations.NonNull"), new t50.c("org.eclipse.jdt.annotation.NonNull"), new t50.c("lombok.NonNull"), new t50.c("jakarta.annotation.Nonnull"));
        f23170r = setI;
        t50.c JETBRAINS_NULLABLE_ANNOTATION = j0.f23142m;
        kotlin.jvm.internal.s.h(JETBRAINS_NULLABLE_ANNOTATION, "JETBRAINS_NULLABLE_ANNOTATION");
        Set<t50.c> setI2 = a1.i(JETBRAINS_NULLABLE_ANNOTATION, cVar, cVar5, cVar10, cVar11, new t50.c("android.annotation.Nullable"), new t50.c("androidx.annotation.Nullable"), new t50.c("androidx.annotation.RecentlyNullable"), new t50.c("androidx.annotation.Nullable"), new t50.c("com.android.annotations.Nullable"), new t50.c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new t50.c("org.checkerframework.checker.nullness.qual.Nullable"), new t50.c("edu.umd.cs.findbugs.annotations.Nullable"), new t50.c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new t50.c("edu.umd.cs.findbugs.annotations.CheckForNull"), new t50.c("io.reactivex.annotations.Nullable"), new t50.c("io.reactivex.rxjava3.annotations.Nullable"), new t50.c("org.eclipse.jdt.annotation.Nullable"), new t50.c("jakarta.annotation.Nullable"));
        f23171s = setI2;
        f23172t = a1.i(cVar3, cVar7);
        f23173u = a1.m(a1.m(a1.m(a1.m(a1.l(a1.l(new LinkedHashSet(), setI), setI2), cVar9), cVar2), cVar6), cVar8);
        f23174v = a1.i(j0.f23144o, j0.f23145p);
        f23175w = a1.i(j0.f23143n, j0.f23146q);
        f23176x = kotlin.collections.r0.l(l30.z.a(j0.f23133d, p.a.H), l30.z.a(j0.f23135f, p.a.L), l30.z.a(j0.f23137h, p.a.f49307y), l30.z.a(j0.f23138i, p.a.P));
        f23177y = new t50.c("kotlin.annotations.jvm.UnderMigration");
    }

    public static final Set<t50.c> a() {
        return f23169q;
    }

    public static final Set<t50.c> b() {
        return f23172t;
    }

    public static final t50.c c() {
        return f23164l;
    }

    public static final t50.c d() {
        return f23167o;
    }

    public static final t50.c e() {
        return f23168p;
    }

    public static final t50.c f() {
        return f23161i;
    }

    public static final t50.c g() {
        return f23163k;
    }

    public static final t50.c h() {
        return f23162j;
    }

    public static final t50.c i() {
        return f23158f;
    }

    public static final t50.c j() {
        return f23160h;
    }

    public static final t50.c k() {
        return f23154b;
    }

    public static final Set<t50.c> l() {
        return f23175w;
    }

    public static final Set<t50.c> m() {
        return f23170r;
    }

    public static final Set<t50.c> n() {
        return f23171s;
    }

    public static final Set<t50.c> o() {
        return f23174v;
    }

    public static final t50.c p() {
        return f23177y;
    }
}
