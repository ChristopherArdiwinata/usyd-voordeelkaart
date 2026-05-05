package o40;

import d60.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k60.e1;
import k60.i2;
import k60.t0;
import k60.z0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o0;
import l30.j0;
import m50.b0;
import m50.c0;
import o40.k;
import p40.b;
import p40.e0;
import p40.f1;
import p40.g1;
import p40.h0;
import p40.m0;
import p40.s1;
import p40.z;
import u60.b;
import u60.k;
import w50.o;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements r40.a, r40.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f56205i = {o0.h(new f0(u.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0)), o0.h(new f0(u.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), o0.h(new f0(u.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f56206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o40.d f56207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.i f56208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t0 f56209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.i f56210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j60.a<t50.c, p40.e> f56211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.i f56212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j60.g<l30.s<String, String>, q40.h> f56213h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    private static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a HIDDEN = new a("HIDDEN", 0);
        public static final a VISIBLE = new a("VISIBLE", 1);
        public static final a DEPRECATED_LIST_METHODS = new a("DEPRECATED_LIST_METHODS", 2);
        public static final a NOT_CONSIDERED = new a("NOT_CONSIDERED", 3);
        public static final a DROP = new a("DROP", 4);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{HIDDEN, VISIBLE, DEPRECATED_LIST_METHODS, NOT_CONSIDERED, DROP};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56214a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f56214a = iArr;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class c extends s40.h0 {
        c(h0 h0Var, t50.c cVar) {
            super(h0Var, cVar);
        }

        @Override // p40.n0
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public k.b m() {
            return k.b.f23280b;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class d extends b.AbstractC1126b<p40.e, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f56215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0<a> f56216b;

        d(String str, n0<a> n0Var) {
            this.f56215a = str;
            this.f56216b = n0Var;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, o40.u$a] */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, o40.u$a] */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, o40.u$a] */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, o40.u$a] */
        @Override // u60.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(p40.e javaClassDescriptor) {
            kotlin.jvm.internal.s.i(javaClassDescriptor, "javaClassDescriptor");
            String strA = b0.a(m50.f0.f49353a, javaClassDescriptor, this.f56215a);
            x xVar = x.f56220a;
            if (xVar.f().contains(strA)) {
                this.f56216b.f45123a = a.HIDDEN;
            } else if (xVar.i().contains(strA)) {
                this.f56216b.f45123a = a.VISIBLE;
            } else if (xVar.c().contains(strA)) {
                this.f56216b.f45123a = a.DEPRECATED_LIST_METHODS;
            } else if (xVar.d().contains(strA)) {
                this.f56216b.f45123a = a.DROP;
            }
            return this.f56216b.f45123a == null;
        }

        @Override // u60.b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a() {
            a aVar = this.f56216b.f45123a;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    public u(h0 moduleDescriptor, j60.n storageManager, z30.a<k.b> settingsComputation) {
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(settingsComputation, "settingsComputation");
        this.f56206a = moduleDescriptor;
        this.f56207b = o40.d.f56170a;
        this.f56208c = storageManager.f(settingsComputation);
        this.f56209d = q(storageManager);
        this.f56210e = storageManager.f(new l(this, storageManager));
        this.f56211f = storageManager.b();
        this.f56212g = storageManager.f(new m(this));
        this.f56213h = storageManager.c(new n(this));
    }

    private final a A(z zVar) {
        p40.m mVarB = zVar.b();
        kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objB = u60.b.b(kotlin.collections.u.e((p40.e) mVarB), new t(this), new d(c0.c(zVar, false, false, 3, null), new n0()));
        kotlin.jvm.internal.s.h(objB, "dfs(...)");
        return (a) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable B(u uVar, p40.e eVar) {
        Collection<t0> collectionM = eVar.j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM.iterator();
        while (it.hasNext()) {
            p40.h hVarH = ((t0) it.next()).M0().h();
            p40.e eVarZ = null;
            p40.h hVarA = hVarH != null ? hVarH.J0() : null;
            p40.e eVar2 = hVarA instanceof p40.e ? (p40.e) hVarA : null;
            if (eVar2 != null && (eVarZ = uVar.z(eVar2)) == null) {
                eVarZ = eVar2;
            }
            if (eVarZ != null) {
                arrayList.add(eVarZ);
            }
        }
        return arrayList;
    }

    private final q40.h C() {
        return (q40.h) j60.m.a(this.f56212g, this, f56205i[2]);
    }

    private final k.b D() {
        return (k.b) j60.m.a(this.f56208c, this, f56205i[0]);
    }

    private final boolean E(f1 f1Var, boolean z11) {
        p40.m mVarB = f1Var.b();
        kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strC = c0.c(f1Var, false, false, 3, null);
        if (z11 ^ x.f56220a.g().contains(b0.a(m50.f0.f49353a, (p40.e) mVarB, strC))) {
            return true;
        }
        Boolean boolE = u60.b.e(kotlin.collections.u.e(f1Var), r.f56202a, new s(this));
        kotlin.jvm.internal.s.h(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable F(p40.b bVar) {
        return bVar.J0().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Boolean G(o40.u r2, p40.b r3) {
        /*
            p40.b$a r0 = r3.getKind()
            p40.b$a r1 = p40.b.a.DECLARATION
            if (r0 != r1) goto L1d
            o40.d r2 = r2.f56207b
            p40.m r3 = r3.b()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.s.g(r3, r0)
            p40.e r3 = (p40.e) r3
            boolean r2 = r2.c(r3)
            if (r2 == 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o40.u.G(o40.u, p40.b):java.lang.Boolean");
    }

    private final boolean H(p40.l lVar, p40.e eVar) {
        if (lVar.i().size() != 1) {
            return false;
        }
        List<s1> listI = lVar.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        p40.h hVarH = ((s1) kotlin.collections.u.T0(listI)).getType().M0().h();
        return kotlin.jvm.internal.s.e(hVarH != null ? a60.e.p(hVarH) : null, a60.e.p(eVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q40.h I(u uVar) {
        return q40.h.f62446x0.a(kotlin.collections.u.e(q40.g.c(uVar.f56206a.f(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 o(u uVar, j60.n nVar) {
        return p40.y.d(uVar.D().a(), g.f56174d.a(), new m0(nVar, uVar.D().a())).o();
    }

    private final f1 p(i60.m mVar, f1 f1Var) {
        z.a<? extends f1> aVarT = f1Var.t();
        aVarT.l(mVar);
        aVarT.n(p40.t.f60943e);
        aVarT.k(mVar.o());
        aVarT.q(mVar.I0());
        z zVarBuild = aVarT.build();
        kotlin.jvm.internal.s.f(zVarBuild);
        return (f1) zVarBuild;
    }

    private final t0 q(j60.n nVar) {
        s40.k kVar = new s40.k(new c(this.f56206a, new t50.c("java.io")), t50.f.i("Serializable"), e0.ABSTRACT, p40.f.INTERFACE, kotlin.collections.u.e(new z0(nVar, new o(this))), g1.f60915a, false, nVar);
        kVar.J0(k.b.f23280b, a1.d(), null);
        e1 e1VarO = kVar.o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        return e1VarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 r(u uVar) {
        e1 e1VarI = uVar.f56206a.f().i();
        kotlin.jvm.internal.s.h(e1VarI, "getAnyType(...)");
        return e1VarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q40.h s(u uVar, l30.s sVar) {
        kotlin.jvm.internal.s.i(sVar, "<destruct>");
        String str = (String) sVar.a();
        String str2 = (String) sVar.b();
        return q40.h.f62446x0.a(kotlin.collections.u.e(q40.g.b(uVar.f56206a.f(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    private final Collection<f1> t(p40.e eVar, z30.l<? super d60.k, ? extends Collection<? extends f1>> lVar) {
        h50.n nVarZ = z(eVar);
        if (nVarZ == null) {
            return kotlin.collections.u.n();
        }
        Collection<p40.e> collectionG = this.f56207b.g(a60.e.o(nVarZ), o40.b.f56148h.a());
        p40.e eVar2 = (p40.e) kotlin.collections.u.F0(collectionG);
        if (eVar2 == null) {
            return kotlin.collections.u.n();
        }
        k.b bVar = u60.k.f75322c;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionG, 10));
        Iterator<T> it = collectionG.iterator();
        while (it.hasNext()) {
            arrayList.add(a60.e.o((p40.e) it.next()));
        }
        u60.k kVarB = bVar.b(arrayList);
        boolean zC = this.f56207b.c(eVar);
        d60.k kVarU = this.f56211f.a(a60.e.o(nVarZ), new q(nVarZ, eVar2)).U();
        kotlin.jvm.internal.s.h(kVarU, "getUnsubstitutedMemberScope(...)");
        Collection<? extends f1> collectionInvoke = lVar.invoke(kVarU);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionInvoke) {
            f1 f1Var = (f1) obj;
            if (f1Var.getKind() == b.a.DECLARATION && f1Var.getVisibility().d() && !m40.j.l0(f1Var)) {
                Collection<? extends z> collectionD = f1Var.d();
                kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
                Collection<? extends z> collection = collectionD;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it2 = collection.iterator();
                    while (it2.hasNext()) {
                        p40.m mVarB = ((z) it2.next()).b();
                        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
                        if (kVarB.contains(a60.e.o(mVarB))) {
                            break;
                        }
                    }
                }
                if (!E(f1Var, zC)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.e u(h50.n nVar, p40.e eVar) {
        e50.j EMPTY = e50.j.f24968a;
        kotlin.jvm.internal.s.h(EMPTY, "EMPTY");
        return nVar.O0(EMPTY, eVar);
    }

    private final e1 v() {
        return (e1) j60.m.a(this.f56210e, this, f56205i[1]);
    }

    private static final boolean w(p40.l lVar, i2 i2Var, p40.l lVar2) {
        return w50.o.x(lVar, lVar2.c(i2Var)) == o.i.a.OVERRIDABLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection x(t50.f fVar, d60.k it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.b(fVar, x40.d.FROM_BUILTINS);
    }

    private final h50.n z(p40.e eVar) {
        t50.b bVarN;
        t50.c cVarA;
        if (m40.j.b0(eVar) || !m40.j.C0(eVar)) {
            return null;
        }
        t50.d dVarP = a60.e.p(eVar);
        if (dVarP.f() && (bVarN = o40.c.f56150a.n(dVarP)) != null && (cVarA = bVarN.a()) != null) {
            p40.e eVarD = p40.s.d(D().a(), cVarA, x40.d.FROM_BUILTINS);
            if (eVarD instanceof h50.n) {
                return (h50.n) eVarD;
            }
        }
        return null;
    }

    @Override // r40.a
    public Collection<f1> a(t50.f name, p40.e classDescriptor) {
        q40.h hVarInvoke;
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        if (kotlin.jvm.internal.s.e(name, o40.a.f56146e.a()) && (classDescriptor instanceof i60.m) && m40.j.f0(classDescriptor)) {
            i60.m mVar = (i60.m) classDescriptor;
            List<o50.j> listG0 = mVar.d1().G0();
            kotlin.jvm.internal.s.h(listG0, "getFunctionList(...)");
            if (listG0 == null || !listG0.isEmpty()) {
                Iterator<T> it = listG0.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.s.e(g60.m0.b(mVar.c1().g(), ((o50.j) it.next()).s0()), o40.a.f56146e.a())) {
                        return kotlin.collections.u.n();
                    }
                }
            }
            return kotlin.collections.u.e(p(mVar, (f1) kotlin.collections.u.S0(v().m().b(name, x40.d.FROM_BUILTINS))));
        }
        if (!D().b()) {
            return kotlin.collections.u.n();
        }
        Collection<f1> collectionT = t(classDescriptor, new p(name));
        ArrayList arrayList = new ArrayList();
        for (f1 f1Var : collectionT) {
            p40.m mVarB = f1Var.b();
            kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            z zVarC = f1Var.c(y.a((p40.e) mVarB, classDescriptor).c());
            kotlin.jvm.internal.s.g(zVarC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            z.a<? extends f1> aVarT = ((f1) zVarC).t();
            aVarT.l(classDescriptor);
            aVarT.q(classDescriptor.I0());
            aVarT.m();
            int i11 = b.f56214a[A(f1Var).ordinal()];
            f1 f1Var2 = null;
            if (i11 != 1) {
                if (i11 == 2) {
                    t50.f name2 = f1Var.getName();
                    if (kotlin.jvm.internal.s.e(name2, v.f56217a)) {
                        hVarInvoke = this.f56213h.invoke(l30.z.a(f1Var.getName().b(), "first"));
                    } else {
                        if (!kotlin.jvm.internal.s.e(name2, v.f56218b)) {
                            throw new IllegalStateException(("Unexpected name: " + f1Var.getName()).toString());
                        }
                        hVarInvoke = this.f56213h.invoke(l30.z.a(f1Var.getName().b(), "last"));
                    }
                    aVarT.e(hVarInvoke);
                } else if (i11 == 3) {
                    aVarT.e(C());
                } else if (i11 != 4) {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j0 j0Var = j0.f45804a;
                }
                z zVarBuild = aVarT.build();
                kotlin.jvm.internal.s.f(zVarBuild);
                f1Var2 = (f1) zVarBuild;
            } else if (!p40.f0.a(classDescriptor)) {
                aVarT.g();
                z zVarBuild2 = aVarT.build();
                kotlin.jvm.internal.s.f(zVarBuild2);
                f1Var2 = (f1) zVarBuild2;
            }
            if (f1Var2 != null) {
                arrayList.add(f1Var2);
            }
        }
        return arrayList;
    }

    @Override // r40.a
    public Collection<t0> b(p40.e classDescriptor) {
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        t50.d dVarP = a60.e.p(classDescriptor);
        x xVar = x.f56220a;
        return xVar.j(dVarP) ? kotlin.collections.u.q(v(), this.f56209d) : xVar.k(dVarP) ? kotlin.collections.u.e(this.f56209d) : kotlin.collections.u.n();
    }

    @Override // r40.a
    public Collection<p40.d> c(p40.e classDescriptor) {
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        if (classDescriptor.getKind() != p40.f.CLASS || !D().b()) {
            return kotlin.collections.u.n();
        }
        h50.n nVarZ = z(classDescriptor);
        if (nVarZ == null) {
            return kotlin.collections.u.n();
        }
        p40.e eVarF = o40.d.f(this.f56207b, a60.e.o(nVarZ), o40.b.f56148h.a(), null, 4, null);
        if (eVarF == null) {
            return kotlin.collections.u.n();
        }
        i2 i2VarC = y.a(eVarF, nVarZ).c();
        List<p40.d> listQ0 = nVarZ.l();
        ArrayList<p40.d> arrayList = new ArrayList();
        for (Object obj : listQ0) {
            p40.d dVar = (p40.d) obj;
            if (dVar.getVisibility().d()) {
                Collection<p40.d> collectionL = eVarF.l();
                kotlin.jvm.internal.s.h(collectionL, "getConstructors(...)");
                Collection<p40.d> collection = collectionL;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (p40.d dVar2 : collection) {
                        kotlin.jvm.internal.s.f(dVar2);
                        if (w(dVar2, i2VarC, dVar)) {
                            break;
                        }
                    }
                }
                if (!H(dVar, classDescriptor) && !m40.j.l0(dVar) && !x.f56220a.e().contains(b0.a(m50.f0.f49353a, nVarZ, c0.c(dVar, false, false, 3, null)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        for (p40.d dVar3 : arrayList) {
            z.a<? extends z> aVarT = dVar3.t();
            aVarT.l(classDescriptor);
            aVarT.k(classDescriptor.o());
            aVarT.m();
            aVarT.f(i2VarC.k());
            if (!x.f56220a.h().contains(b0.a(m50.f0.f49353a, nVarZ, c0.c(dVar3, false, false, 3, null)))) {
                aVarT.e(C());
            }
            z zVarBuild = aVarT.build();
            kotlin.jvm.internal.s.g(zVarBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((p40.d) zVarBuild);
        }
        return arrayList2;
    }

    @Override // r40.c
    public boolean e(p40.e classDescriptor, f1 functionDescriptor) {
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        h50.n nVarZ = z(classDescriptor);
        if (nVarZ == null || !functionDescriptor.getAnnotations().v0(r40.d.a())) {
            return true;
        }
        if (!D().b()) {
            return false;
        }
        String strC = c0.c(functionDescriptor, false, false, 3, null);
        h50.z zVarT0 = nVarZ.U();
        t50.f name = functionDescriptor.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        Collection<f1> collectionB = zVarT0.b(name, x40.d.FROM_BUILTINS);
        if ((collectionB instanceof Collection) && collectionB.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.s.e(c0.c((f1) it.next(), false, false, 3, null), strC)) {
                return true;
            }
        }
        return false;
    }

    @Override // r40.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set<t50.f> d(p40.e classDescriptor) {
        h50.z zVarT0;
        Set<t50.f> setA;
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        if (!D().b()) {
            return a1.d();
        }
        h50.n nVarZ = z(classDescriptor);
        return (nVarZ == null || (zVarT0 = nVarZ.U()) == null || (setA = zVarT0.a()) == null) ? a1.d() : setA;
    }
}
