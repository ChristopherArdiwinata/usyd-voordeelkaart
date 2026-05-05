package o40;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import m40.p;
import n40.f;
import t50.b;

/* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f56150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f56151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f56152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f56153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f56154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t50.b f56155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final t50.c f56156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final t50.b f56157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final t50.b f56158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final t50.b f56159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashMap<t50.d, t50.b> f56160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap<t50.d, t50.b> f56161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HashMap<t50.d, t50.c> f56162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HashMap<t50.d, t50.c> f56163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap<t50.b, t50.b> f56164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashMap<t50.b, t50.b> f56165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final List<a> f56166q;

    /* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t50.b f56167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t50.b f56168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t50.b f56169c;

        public a(t50.b javaClass, t50.b kotlinReadOnly, t50.b kotlinMutable) {
            kotlin.jvm.internal.s.i(javaClass, "javaClass");
            kotlin.jvm.internal.s.i(kotlinReadOnly, "kotlinReadOnly");
            kotlin.jvm.internal.s.i(kotlinMutable, "kotlinMutable");
            this.f56167a = javaClass;
            this.f56168b = kotlinReadOnly;
            this.f56169c = kotlinMutable;
        }

        public final t50.b a() {
            return this.f56167a;
        }

        public final t50.b b() {
            return this.f56168b;
        }

        public final t50.b c() {
            return this.f56169c;
        }

        public final t50.b d() {
            return this.f56167a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.s.e(this.f56167a, aVar.f56167a) && kotlin.jvm.internal.s.e(this.f56168b, aVar.f56168b) && kotlin.jvm.internal.s.e(this.f56169c, aVar.f56169c);
        }

        public int hashCode() {
            return (((this.f56167a.hashCode() * 31) + this.f56168b.hashCode()) * 31) + this.f56169c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f56167a + ", kotlinReadOnly=" + this.f56168b + ", kotlinMutable=" + this.f56169c + ')';
        }
    }

    static {
        c cVar = new c();
        f56150a = cVar;
        StringBuilder sb2 = new StringBuilder();
        f.a aVar = f.a.f51085f;
        sb2.append(aVar.b());
        sb2.append(com.modiface.mfecommon.utils.h.f20778d);
        sb2.append(aVar.a());
        f56151b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        f.b bVar = f.b.f51086f;
        sb3.append(bVar.b());
        sb3.append(com.modiface.mfecommon.utils.h.f20778d);
        sb3.append(bVar.a());
        f56152c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        f.d dVar = f.d.f51088f;
        sb4.append(dVar.b());
        sb4.append(com.modiface.mfecommon.utils.h.f20778d);
        sb4.append(dVar.a());
        f56153d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        f.c cVar2 = f.c.f51087f;
        sb5.append(cVar2.b());
        sb5.append(com.modiface.mfecommon.utils.h.f20778d);
        sb5.append(cVar2.a());
        f56154e = sb5.toString();
        b.a aVar2 = t50.b.f71088d;
        t50.b bVarC = aVar2.c(new t50.c("kotlin.jvm.functions.FunctionN"));
        f56155f = bVarC;
        f56156g = bVarC.a();
        t50.i iVar = t50.i.f71128a;
        f56157h = iVar.l();
        f56158i = iVar.k();
        f56159j = cVar.g(Class.class);
        f56160k = new HashMap<>();
        f56161l = new HashMap<>();
        f56162m = new HashMap<>();
        f56163n = new HashMap<>();
        f56164o = new HashMap<>();
        f56165p = new HashMap<>();
        t50.b bVarC2 = aVar2.c(p.a.W);
        a aVar3 = new a(cVar.g(Iterable.class), bVarC2, new t50.b(bVarC2.f(), t50.e.g(p.a.f49268e0, bVarC2.f()), false));
        t50.b bVarC3 = aVar2.c(p.a.V);
        a aVar4 = new a(cVar.g(Iterator.class), bVarC3, new t50.b(bVarC3.f(), t50.e.g(p.a.f49266d0, bVarC3.f()), false));
        t50.b bVarC4 = aVar2.c(p.a.X);
        a aVar5 = new a(cVar.g(Collection.class), bVarC4, new t50.b(bVarC4.f(), t50.e.g(p.a.f49270f0, bVarC4.f()), false));
        t50.b bVarC5 = aVar2.c(p.a.Y);
        a aVar6 = new a(cVar.g(List.class), bVarC5, new t50.b(bVarC5.f(), t50.e.g(p.a.f49272g0, bVarC5.f()), false));
        t50.b bVarC6 = aVar2.c(p.a.f49260a0);
        a aVar7 = new a(cVar.g(Set.class), bVarC6, new t50.b(bVarC6.f(), t50.e.g(p.a.f49276i0, bVarC6.f()), false));
        t50.b bVarC7 = aVar2.c(p.a.Z);
        a aVar8 = new a(cVar.g(ListIterator.class), bVarC7, new t50.b(bVarC7.f(), t50.e.g(p.a.f49274h0, bVarC7.f()), false));
        t50.c cVar3 = p.a.f49262b0;
        t50.b bVarC8 = aVar2.c(cVar3);
        a aVar9 = new a(cVar.g(Map.class), bVarC8, new t50.b(bVarC8.f(), t50.e.g(p.a.f49278j0, bVarC8.f()), false));
        t50.b bVarD = aVar2.c(cVar3).d(p.a.f49264c0.f());
        List<a> listQ = kotlin.collections.u.q(aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(cVar.g(Map.Entry.class), bVarD, new t50.b(bVarD.f(), t50.e.g(p.a.f49280k0, bVarD.f()), false)));
        f56166q = listQ;
        cVar.f(Object.class, p.a.f49261b);
        cVar.f(String.class, p.a.f49273h);
        cVar.f(CharSequence.class, p.a.f49271g);
        cVar.e(Throwable.class, p.a.f49299u);
        cVar.f(Cloneable.class, p.a.f49265d);
        cVar.f(Number.class, p.a.f49293r);
        cVar.e(Comparable.class, p.a.f49301v);
        cVar.f(Enum.class, p.a.f49295s);
        cVar.e(Annotation.class, p.a.G);
        Iterator<a> it = listQ.iterator();
        while (it.hasNext()) {
            f56150a.d(it.next());
        }
        for (b60.e eVar : b60.e.values()) {
            c cVar4 = f56150a;
            b.a aVar10 = t50.b.f71088d;
            t50.c cVarJ = eVar.j();
            kotlin.jvm.internal.s.h(cVarJ, "getWrapperFqName(...)");
            t50.b bVarC9 = aVar10.c(cVarJ);
            m40.m mVarI = eVar.i();
            kotlin.jvm.internal.s.h(mVarI, "getPrimitiveType(...)");
            cVar4.a(bVarC9, aVar10.c(m40.p.c(mVarI)));
        }
        for (t50.b bVar2 : m40.d.f49197a.a()) {
            f56150a.a(t50.b.f71088d.c(new t50.c("kotlin.jvm.internal." + bVar2.h().b() + "CompanionObject")), bVar2.d(t50.h.f71112d));
        }
        for (int i11 = 0; i11 < 23; i11++) {
            c cVar5 = f56150a;
            cVar5.a(t50.b.f71088d.c(new t50.c("kotlin.jvm.functions.Function" + i11)), m40.p.a(i11));
            cVar5.c(new t50.c(f56152c + i11), f56157h);
        }
        for (int i12 = 0; i12 < 22; i12++) {
            f.c cVar6 = f.c.f51087f;
            f56150a.c(new t50.c((cVar6.b() + com.modiface.mfecommon.utils.h.f20778d + cVar6.a()) + i12), f56157h);
        }
        c cVar7 = f56150a;
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicInt"), cVar7.g(AtomicInteger.class));
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicLong"), cVar7.g(AtomicLong.class));
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicBoolean"), cVar7.g(AtomicBoolean.class));
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicReference"), cVar7.g(AtomicReference.class));
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicIntArray"), cVar7.g(AtomicIntegerArray.class));
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicLongArray"), cVar7.g(AtomicLongArray.class));
        cVar7.c(new t50.c("kotlin.concurrent.atomics.AtomicArray"), cVar7.g(AtomicReferenceArray.class));
        cVar7.c(p.a.f49263c.m(), cVar7.g(Void.class));
    }

    private c() {
    }

    private final void a(t50.b bVar, t50.b bVar2) {
        b(bVar, bVar2);
        c(bVar2.a(), bVar);
    }

    private final void b(t50.b bVar, t50.b bVar2) {
        f56160k.put(bVar.a().i(), bVar2);
    }

    private final void c(t50.c cVar, t50.b bVar) {
        f56161l.put(cVar.i(), bVar);
    }

    private final void d(a aVar) {
        t50.b bVarA = aVar.a();
        t50.b bVarB = aVar.b();
        t50.b bVarC = aVar.c();
        a(bVarA, bVarB);
        c(bVarC.a(), bVarA);
        f56164o.put(bVarC, bVarB);
        f56165p.put(bVarB, bVarC);
        t50.c cVarA = bVarB.a();
        t50.c cVarA2 = bVarC.a();
        f56162m.put(bVarC.a().i(), cVarA);
        f56163n.put(cVarA.i(), cVarA2);
    }

    private final void e(Class<?> cls, t50.c cVar) {
        a(g(cls), t50.b.f71088d.c(cVar));
    }

    private final void f(Class<?> cls, t50.d dVar) {
        e(cls, dVar.m());
    }

    private final t50.b g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            b.a aVar = t50.b.f71088d;
            String canonicalName = cls.getCanonicalName();
            kotlin.jvm.internal.s.h(canonicalName, "getCanonicalName(...)");
            return aVar.c(new t50.c(canonicalName));
        }
        t50.b bVarG = g(declaringClass);
        t50.f fVarI = t50.f.i(cls.getSimpleName());
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        return bVarG.d(fVarI);
    }

    private final boolean j(t50.d dVar, String str) {
        Integer numV;
        String strA = dVar.a();
        if (!x60.r.V(strA, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strA.substring(str.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return (x60.r.S0(strSubstring, '0', false, 2, null) || (numV = x60.r.v(strSubstring)) == null || numV.intValue() < 23) ? false : true;
    }

    public final t50.c h() {
        return f56156g;
    }

    public final List<a> i() {
        return f56166q;
    }

    public final boolean k(t50.d dVar) {
        return f56162m.containsKey(dVar);
    }

    public final boolean l(t50.d dVar) {
        return f56163n.containsKey(dVar);
    }

    public final t50.b m(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return f56160k.get(fqName.i());
    }

    public final t50.b n(t50.d kotlinFqName) {
        kotlin.jvm.internal.s.i(kotlinFqName, "kotlinFqName");
        return j(kotlinFqName, f56151b) ? f56155f : j(kotlinFqName, f56153d) ? f56155f : j(kotlinFqName, f56152c) ? f56157h : j(kotlinFqName, f56154e) ? f56157h : f56161l.get(kotlinFqName);
    }

    public final t50.c o(t50.d dVar) {
        return f56162m.get(dVar);
    }

    public final t50.c p(t50.d dVar) {
        return f56163n.get(dVar);
    }
}
