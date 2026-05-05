package h50;

import d50.u;
import d50.u0;
import e50.o;
import h50.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.k2;
import k60.l2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l50.m1;
import p40.f1;
import p40.l1;
import p40.s1;
import p40.z;
import u60.k;
import w50.o;

/* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends t0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p40.e f34621n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k50.g f34622o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f34623p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j60.i<List<p40.d>> f34624q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final j60.i<Set<t50.f>> f34625r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j60.i<Set<t50.f>> f34626s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j60.i<Map<t50.f, k50.n>> f34627t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final j60.h<t50.f, p40.e> f34628u;

    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<t50.f, Collection<? extends f1>> {
        a(Object obj) {
            super(1, obj, z.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Collection<f1> invoke(t50.f p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return ((z) this.receiver).q1(p02);
        }
    }

    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<t50.f, Collection<? extends f1>> {
        b(Object obj) {
            super(1, obj, z.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Collection<f1> invoke(t50.f p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return ((z) this.receiver).r1(p02);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(g50.k c11, p40.e ownerDescriptor, k50.g jClass, boolean z11, z zVar) {
        super(c11, zVar);
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(ownerDescriptor, "ownerDescriptor");
        kotlin.jvm.internal.s.i(jClass, "jClass");
        this.f34621n = ownerDescriptor;
        this.f34622o = jClass;
        this.f34623p = z11;
        this.f34624q = c11.e().f(new p(this, c11));
        this.f34625r = c11.e().f(new q(this));
        this.f34626s = c11.e().f(new r(c11, this));
        this.f34627t = c11.e().f(new s(this));
        this.f34628u = c11.e().i(new t(this, c11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection A0(z zVar, t50.f it) {
        kotlin.jvm.internal.s.i(it, "it");
        return zVar.q1(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection B0(z zVar, t50.f it) {
        kotlin.jvm.internal.s.i(it, "it");
        return zVar.r1(it);
    }

    private final Collection<k60.t0> C0() {
        if (!this.f34623p) {
            return L().a().k().d().g(R());
        }
        Collection<k60.t0> collectionM = R().j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        return collectionM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D0(z zVar, g50.k kVar) {
        Collection<k50.k> collectionL = zVar.f34622o.l();
        ArrayList arrayList = new ArrayList(collectionL.size());
        Iterator<k50.k> it = collectionL.iterator();
        while (it.hasNext()) {
            arrayList.add(zVar.o1(it.next()));
        }
        if (zVar.f34622o.q()) {
            p40.d dVarG0 = zVar.G0();
            String strC = m50.c0.c(dVarG0, false, false, 2, null);
            if (arrayList.isEmpty()) {
                arrayList.add(dVarG0);
                kVar.a().h().e(zVar.f34622o, dVarG0);
            } else {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (kotlin.jvm.internal.s.e(m50.c0.c((p40.d) it2.next(), false, false, 2, null), strC)) {
                        break;
                    }
                }
                arrayList.add(dVarG0);
                kVar.a().h().e(zVar.f34622o, dVarG0);
            }
        }
        kVar.a().w().h(zVar.R(), arrayList, kVar);
        m1 m1VarR = kVar.a().r();
        boolean zIsEmpty = arrayList.isEmpty();
        List listR = arrayList;
        if (zIsEmpty) {
            listR = kotlin.collections.u.r(zVar.F0());
        }
        return kotlin.collections.u.k1(m1VarR.p(kVar, listR));
    }

    private final List<s1> E0(s40.i iVar) {
        s40.i iVar2;
        l30.s sVar;
        Collection<k50.r> collectionB = this.f34622o.B();
        ArrayList arrayList = new ArrayList(collectionB.size());
        i50.a aVarB = i50.b.b(k2.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionB) {
            if (kotlin.jvm.internal.s.e(((k50.r) obj).getName(), d50.j0.f23132c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        l30.s sVar2 = new l30.s(arrayList2, arrayList3);
        List list = (List) sVar2.a();
        List<k50.r> list2 = (List) sVar2.b();
        list.size();
        k50.r rVar = (k50.r) kotlin.collections.u.u0(list);
        if (rVar != null) {
            k50.x returnType = rVar.getReturnType();
            if (returnType instanceof k50.f) {
                k50.f fVar = (k50.f) returnType;
                sVar = new l30.s(L().g().l(fVar, aVarB, true), L().g().p(fVar.h(), aVarB));
            } else {
                sVar = new l30.s(L().g().p(returnType, aVarB), null);
            }
            k60.t0 t0Var = (k60.t0) sVar.a();
            k60.t0 t0Var2 = (k60.t0) sVar.b();
            iVar2 = iVar;
            s0(arrayList, iVar2, 0, rVar, t0Var, t0Var2);
        } else {
            iVar2 = iVar;
        }
        int i11 = 0;
        int i12 = rVar == null ? 0 : 1;
        for (k50.r rVar2 : list2) {
            s0(arrayList, iVar2, i11 + i12, rVar2, L().g().p(rVar2.getReturnType(), aVarB), null);
            i11++;
        }
        return arrayList;
    }

    private final p40.d F0() {
        boolean zP = this.f34622o.p();
        if ((this.f34622o.I() || !this.f34622o.r()) && !zP) {
            return null;
        }
        p40.e eVarR = R();
        f50.b bVarS1 = f50.b.s1(eVarR, q40.h.f62446x0.b(), true, L().a().t().a(this.f34622o));
        kotlin.jvm.internal.s.h(bVarS1, "createJavaConstructor(...)");
        List<s1> listE0 = zP ? E0(bVarS1) : Collections.EMPTY_LIST;
        bVarS1.Y0(false);
        bVarS1.p1(listE0, Z0(eVarR));
        bVarS1.X0(true);
        bVarS1.f1(eVarR.o());
        L().a().h().e(this.f34622o, bVarS1);
        return bVarS1;
    }

    private final p40.d G0() {
        p40.e eVarR = R();
        f50.b bVarS1 = f50.b.s1(eVarR, q40.h.f62446x0.b(), true, L().a().t().a(this.f34622o));
        kotlin.jvm.internal.s.h(bVarS1, "createJavaConstructor(...)");
        List<s1> listM0 = M0(bVarS1);
        bVarS1.Y0(false);
        bVarS1.p1(listM0, Z0(eVarR));
        bVarS1.X0(false);
        bVarS1.f1(eVarR.o());
        return bVarS1;
    }

    private final f1 H0(f1 f1Var, p40.a aVar, Collection<? extends f1> collection) {
        Collection<? extends f1> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return f1Var;
        }
        for (f1 f1Var2 : collection2) {
            if (!kotlin.jvm.internal.s.e(f1Var, f1Var2) && f1Var2.n0() == null && Q0(f1Var2, aVar)) {
                p40.z zVarBuild = f1Var.t().h().build();
                kotlin.jvm.internal.s.f(zVarBuild);
                return (f1) zVarBuild;
            }
        }
        return f1Var;
    }

    private final f1 I0(p40.z zVar, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        Object next;
        t50.f name = zVar.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        Iterator<T> it = lVar.invoke(name).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (e1((f1) next, zVar)) {
                break;
            }
        }
        f1 f1Var = (f1) next;
        if (f1Var == null) {
            return null;
        }
        z.a<? extends f1> aVarT = f1Var.t();
        List<s1> listI = zVar.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listI, 10));
        Iterator<T> it2 = listI.iterator();
        while (it2.hasNext()) {
            arrayList.add(((s1) it2.next()).getType());
        }
        List<s1> listI2 = f1Var.i();
        kotlin.jvm.internal.s.h(listI2, "getValueParameters(...)");
        aVarT.b(f50.h.a(arrayList, listI2, zVar));
        aVarT.t();
        aVarT.m();
        aVarT.d(f50.e.Z, Boolean.TRUE);
        return (f1) aVarT.build();
    }

    private final f50.f J0(p40.y0 y0Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        f1 f1VarX0;
        s40.m0 m0VarM = null;
        if (!P0(y0Var, lVar)) {
            return null;
        }
        f1 f1VarW0 = W0(y0Var, lVar);
        kotlin.jvm.internal.s.f(f1VarW0);
        if (y0Var.K()) {
            f1VarX0 = X0(y0Var, lVar);
            kotlin.jvm.internal.s.f(f1VarX0);
        } else {
            f1VarX0 = null;
        }
        if (f1VarX0 != null) {
            f1VarX0.q();
            f1VarW0.q();
        }
        f50.d dVar = new f50.d(R(), f1VarW0, f1VarX0, y0Var);
        k60.t0 returnType = f1VarW0.getReturnType();
        kotlin.jvm.internal.s.f(returnType);
        dVar.a1(returnType, kotlin.collections.u.n(), O(), null, kotlin.collections.u.n());
        s40.l0 l0VarK = w50.h.k(dVar, f1VarW0.getAnnotations(), false, false, false, f1VarW0.g());
        l0VarK.M0(f1VarW0);
        l0VarK.P0(dVar.getType());
        kotlin.jvm.internal.s.h(l0VarK, "apply(...)");
        if (f1VarX0 != null) {
            List<s1> listI = f1VarX0.i();
            kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
            s1 s1Var = (s1) kotlin.collections.u.u0(listI);
            if (s1Var == null) {
                throw new AssertionError("No parameter found for " + f1VarX0);
            }
            m0VarM = w50.h.m(dVar, f1VarX0.getAnnotations(), s1Var.getAnnotations(), false, false, false, f1VarX0.getVisibility(), f1VarX0.g());
            m0VarM.M0(f1VarX0);
        }
        dVar.T0(l0VarK, m0VarM);
        return dVar;
    }

    private final f50.f K0(k50.r rVar, k60.t0 t0Var, p40.e0 e0Var) {
        f50.f fVar;
        z zVar;
        k60.t0 t0VarA;
        f50.f fVarE1 = f50.f.e1(R(), g50.h.a(L(), rVar), e0Var, d50.v0.d(rVar.getVisibility()), false, rVar.getName(), L().a().t().a(rVar), false);
        kotlin.jvm.internal.s.h(fVarE1, "create(...)");
        s40.l0 l0VarD = w50.h.d(fVarE1, q40.h.f62446x0.b());
        kotlin.jvm.internal.s.h(l0VarD, "createDefaultGetter(...)");
        fVarE1.T0(l0VarD, null);
        if (t0Var == null) {
            g50.k kVarI = g50.c.i(L(), fVarE1, rVar, 0, 4, null);
            fVar = fVarE1;
            zVar = this;
            t0VarA = zVar.A(rVar, kVarI);
        } else {
            fVar = fVarE1;
            zVar = this;
            t0VarA = t0Var;
        }
        fVar.a1(t0VarA, kotlin.collections.u.n(), zVar.O(), null, kotlin.collections.u.n());
        l0VarD.P0(t0VarA);
        return fVar;
    }

    static /* synthetic */ f50.f L0(z zVar, k50.r rVar, k60.t0 t0Var, p40.e0 e0Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            t0Var = null;
        }
        return zVar.K0(rVar, t0Var, e0Var);
    }

    private final List<s1> M0(s40.i iVar) {
        Collection<k50.w> collectionO = this.f34622o.o();
        ArrayList arrayList = new ArrayList(collectionO.size());
        i50.a aVarB = i50.b.b(k2.COMMON, false, false, null, 6, null);
        Iterator<T> it = collectionO.iterator();
        int i11 = 0;
        while (true) {
            int i12 = i11;
            if (!it.hasNext()) {
                return arrayList;
            }
            i11 = i12 + 1;
            k50.w wVar = (k50.w) it.next();
            k60.t0 t0VarP = L().g().p(wVar.getType(), aVarB);
            arrayList.add(new s40.u0(iVar, null, i12, q40.h.f62446x0.b(), wVar.getName(), t0VarP, false, false, false, wVar.b() ? L().a().m().f().k(t0VarP) : null, L().a().t().a(wVar)));
        }
    }

    private final f1 N0(f1 f1Var, t50.f fVar) {
        z.a<? extends f1> aVarT = f1Var.t();
        aVarT.i(fVar);
        aVarT.t();
        aVarT.m();
        p40.z zVarBuild = aVarT.build();
        kotlin.jvm.internal.s.f(zVarBuild);
        return (f1) zVarBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p40.f1 O0(p40.f1 r6) {
        /*
            r5 = this;
            java.util.List r0 = r6.i()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.s.h(r0, r1)
            java.lang.Object r0 = kotlin.collections.u.G0(r0)
            p40.s1 r0 = (p40.s1) r0
            r2 = 0
            if (r0 == 0) goto L7d
            k60.t0 r3 = r0.getType()
            k60.x1 r3 = r3.M0()
            p40.h r3 = r3.h()
            if (r3 == 0) goto L35
            t50.d r3 = a60.e.p(r3)
            if (r3 == 0) goto L35
            boolean r4 = r3.f()
            if (r4 == 0) goto L2d
            goto L2e
        L2d:
            r3 = r2
        L2e:
            if (r3 == 0) goto L35
            t50.c r3 = r3.m()
            goto L36
        L35:
            r3 = r2
        L36:
            t50.c r4 = m40.p.f49255w
            boolean r3 = kotlin.jvm.internal.s.e(r3, r4)
            if (r3 == 0) goto L3f
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 != 0) goto L43
            goto L7d
        L43:
            p40.z$a r2 = r6.t()
            java.util.List r6 = r6.i()
            kotlin.jvm.internal.s.h(r6, r1)
            r1 = 1
            java.util.List r6 = kotlin.collections.u.k0(r6, r1)
            p40.z$a r6 = r2.b(r6)
            k60.t0 r0 = r0.getType()
            java.util.List r0 = r0.K0()
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            k60.d2 r0 = (k60.d2) r0
            k60.t0 r0 = r0.getType()
            p40.z$a r6 = r6.k(r0)
            p40.z r6 = r6.build()
            p40.f1 r6 = (p40.f1) r6
            r0 = r6
            s40.o0 r0 = (s40.o0) r0
            if (r0 == 0) goto L7c
            r0.g1(r1)
        L7c:
            return r6
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: h50.z.O0(p40.f1):p40.f1");
    }

    private final boolean P0(p40.y0 y0Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        if (d.a(y0Var)) {
            return false;
        }
        f1 f1VarW0 = W0(y0Var, lVar);
        f1 f1VarX0 = X0(y0Var, lVar);
        if (f1VarW0 == null) {
            return false;
        }
        if (y0Var.K()) {
            return f1VarX0 != null && f1VarX0.q() == f1VarW0.q();
        }
        return true;
    }

    private final boolean Q0(p40.a aVar, p40.a aVar2) {
        o.i.a aVarC = w50.o.f83018f.F(aVar2, aVar, true).c();
        kotlin.jvm.internal.s.h(aVarC, "getResult(...)");
        return aVarC == o.i.a.OVERRIDABLE && !d50.z.f23232a.a(aVar2, aVar);
    }

    private final boolean R0(f1 f1Var) {
        u0.a aVar = d50.u0.f23199a;
        t50.f name = f1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        t50.f fVarB = aVar.b(name);
        if (fVarB == null) {
            return false;
        }
        Set<f1> setB1 = b1(fVarB);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            if (d50.t0.d((f1) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        f1 f1VarN0 = N0(f1Var, fVarB);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (S0((f1) it.next(), f1VarN0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean S0(f1 f1Var, p40.z zVar) {
        if (d50.f.f23108o.m(f1Var)) {
            zVar = zVar.J0();
        }
        kotlin.jvm.internal.s.f(zVar);
        return Q0(zVar, f1Var);
    }

    private final boolean T0(f1 f1Var) {
        f1 f1VarO0 = O0(f1Var);
        if (f1VarO0 == null) {
            return false;
        }
        t50.f name = f1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        Set<f1> setB1 = b1(name);
        if ((setB1 instanceof Collection) && setB1.isEmpty()) {
            return false;
        }
        for (f1 f1Var2 : setB1) {
            if (f1Var2.isSuspend() && Q0(f1VarO0, f1Var2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map U0(z zVar) {
        Collection<k50.n> fields = zVar.f34622o.getFields();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fields) {
            if (((k50.n) obj).H()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((k50.n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    private final f1 V0(p40.y0 y0Var, String str, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        f1 f1Var;
        t50.f fVarI = t50.f.i(str);
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        Iterator<T> it = lVar.invoke(fVarI).iterator();
        do {
            f1Var = null;
            if (!it.hasNext()) {
                break;
            }
            f1 f1Var2 = (f1) it.next();
            if (f1Var2.i().size() == 0) {
                l60.e eVar = l60.e.f46344a;
                k60.t0 returnType = f1Var2.getReturnType();
                if (returnType == null ? false : eVar.c(returnType, y0Var.getType())) {
                    f1Var = f1Var2;
                }
            }
        } while (f1Var == null);
        return f1Var;
    }

    private final f1 W0(p40.y0 y0Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        p40.z0 getter = y0Var.getGetter();
        p40.z0 z0Var = getter != null ? (p40.z0) d50.t0.g(getter) : null;
        String strB = z0Var != null ? d50.m.f23182a.b(z0Var) : null;
        if (strB != null && !d50.t0.l(R(), z0Var)) {
            return V0(y0Var, strB, lVar);
        }
        String strB2 = y0Var.getName().b();
        kotlin.jvm.internal.s.h(strB2, "asString(...)");
        return V0(y0Var, d50.i0.b(strB2), lVar);
    }

    private final f1 X0(p40.y0 y0Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        f1 f1Var;
        k60.t0 returnType;
        String strB = y0Var.getName().b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        t50.f fVarI = t50.f.i(d50.i0.e(strB));
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        Iterator<T> it = lVar.invoke(fVarI).iterator();
        do {
            f1Var = null;
            if (!it.hasNext()) {
                break;
            }
            f1 f1Var2 = (f1) it.next();
            if (f1Var2.i().size() == 1 && (returnType = f1Var2.getReturnType()) != null && m40.j.D0(returnType)) {
                l60.e eVar = l60.e.f46344a;
                List<s1> listI = f1Var2.i();
                kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
                if (eVar.b(((s1) kotlin.collections.u.T0(listI)).getType(), y0Var.getType())) {
                    f1Var = f1Var2;
                }
            }
        } while (f1Var == null);
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set Y0(g50.k kVar, z zVar) {
        return kotlin.collections.u.p1(kVar.a().w().c(zVar.R(), kVar));
    }

    private final p40.u Z0(p40.e eVar) {
        p40.u visibility = eVar.getVisibility();
        kotlin.jvm.internal.s.h(visibility, "getVisibility(...)");
        if (!kotlin.jvm.internal.s.e(visibility, d50.y.f23229b)) {
            return visibility;
        }
        p40.u PROTECTED_AND_PACKAGE = d50.y.f23230c;
        kotlin.jvm.internal.s.h(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    private final Set<f1> b1(t50.f fVar) {
        Collection<k60.t0> collectionC0 = C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionC0.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(linkedHashSet, ((k60.t0) it.next()).m().b(fVar, x40.d.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    private final Set<p40.y0> d1(t50.f fVar) {
        Collection<k60.t0> collectionC0 = C0();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionC0.iterator();
        while (it.hasNext()) {
            Collection<? extends p40.y0> collectionC = ((k60.t0) it.next()).m().c(fVar, x40.d.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(collectionC, 10));
            Iterator<T> it2 = collectionC.iterator();
            while (it2.hasNext()) {
                arrayList2.add((p40.y0) it2.next());
            }
            kotlin.collections.u.D(arrayList, arrayList2);
        }
        return kotlin.collections.u.p1(arrayList);
    }

    private final boolean e1(f1 f1Var, p40.z zVar) {
        String strC = m50.c0.c(f1Var, false, false, 2, null);
        p40.z zVarJ0 = zVar.J0();
        kotlin.jvm.internal.s.h(zVarJ0, "getOriginal(...)");
        return kotlin.jvm.internal.s.e(strC, m50.c0.c(zVarJ0, false, false, 2, null)) && !Q0(f1Var, zVar);
    }

    private final boolean f1(f1 f1Var) {
        t50.f name = f1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        List<t50.f> listA = d50.o0.a(name);
        if (listA == null || !listA.isEmpty()) {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                Set<p40.y0> setD1 = d1((t50.f) it.next());
                if (!(setD1 instanceof Collection) || !setD1.isEmpty()) {
                    for (p40.y0 y0Var : setD1) {
                        if (P0(y0Var, new v(f1Var, this))) {
                            if (!y0Var.K()) {
                                String strB = f1Var.getName().b();
                                kotlin.jvm.internal.s.h(strB, "asString(...)");
                                if (!d50.i0.d(strB)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (R0(f1Var) || s1(f1Var) || T0(f1Var)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection g1(f1 f1Var, z zVar, t50.f accessorName) {
        kotlin.jvm.internal.s.i(accessorName, "accessorName");
        return kotlin.jvm.internal.s.e(f1Var.getName(), accessorName) ? kotlin.collections.u.e(f1Var) : kotlin.collections.u.P0(zVar.q1(accessorName), zVar.r1(accessorName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set h1(z zVar) {
        return kotlin.collections.u.p1(zVar.f34622o.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.e i1(z zVar, g50.k kVar, t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        if (zVar.f34625r.invoke().contains(name)) {
            d50.u uVarD = kVar.a().d();
            t50.b bVarN = a60.e.n(zVar.R());
            kotlin.jvm.internal.s.f(bVarN);
            k50.g gVarB = uVarD.b(new u.a(bVarN.d(name), null, zVar.f34622o, 2, null));
            if (gVarB == null) {
                return null;
            }
            n nVar = new n(kVar, zVar.R(), gVarB, null, 8, null);
            kVar.a().e().a(nVar);
            return nVar;
        }
        if (!zVar.f34626s.invoke().contains(name)) {
            k50.n nVar2 = zVar.f34627t.invoke().get(name);
            if (nVar2 == null) {
                return null;
            }
            return s40.q.K0(kVar.e(), zVar.R(), name, kVar.e().f(new y(zVar)), g50.h.a(kVar, nVar2), kVar.a().t().a(nVar2));
        }
        List<p40.e> listC = kotlin.collections.u.c();
        kVar.a().w().a(zVar.R(), name, listC, kVar);
        List listA = kotlin.collections.u.a(listC);
        int size = listA.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (p40.e) kotlin.collections.u.T0(listA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set j1(z zVar) {
        return kotlin.collections.a1.l(zVar.a(), zVar.d());
    }

    private final f1 k1(f1 f1Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar, Collection<? extends f1> collection) {
        f1 f1VarI0;
        p40.z zVarL = d50.i.l(f1Var);
        if (zVarL != null && (f1VarI0 = I0(zVarL, lVar)) != null) {
            if (!f1(f1VarI0)) {
                f1VarI0 = null;
            }
            if (f1VarI0 != null) {
                return H0(f1VarI0, zVarL, collection);
            }
        }
        return null;
    }

    private final f1 l1(f1 f1Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar, t50.f fVar, Collection<? extends f1> collection) {
        f1 f1Var2 = (f1) d50.t0.g(f1Var);
        if (f1Var2 == null) {
            return null;
        }
        String strE = d50.t0.e(f1Var2);
        kotlin.jvm.internal.s.f(strE);
        t50.f fVarI = t50.f.i(strE);
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        Iterator<? extends f1> it = lVar.invoke(fVarI).iterator();
        while (it.hasNext()) {
            f1 f1VarN0 = N0(it.next(), fVar);
            if (S0(f1Var2, f1VarN0)) {
                return H0(f1VarN0, f1Var2, collection);
            }
        }
        return null;
    }

    private final f1 m1(f1 f1Var, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        if (!f1Var.isSuspend()) {
            return null;
        }
        t50.f name = f1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        Iterator<T> it = lVar.invoke(name).iterator();
        while (it.hasNext()) {
            f1 f1VarO0 = O0((f1) it.next());
            if (f1VarO0 == null || !Q0(f1VarO0, f1Var)) {
                f1VarO0 = null;
            }
            if (f1VarO0 != null) {
                return f1VarO0;
            }
        }
        return null;
    }

    private final f50.b o1(k50.k kVar) {
        p40.e eVarR = R();
        f50.b bVarS1 = f50.b.s1(eVarR, g50.h.a(L(), kVar), false, L().a().t().a(kVar));
        kotlin.jvm.internal.s.h(bVarS1, "createJavaConstructor(...)");
        g50.k kVarH = g50.c.h(L(), bVarS1, kVar, eVarR.p().size());
        t0.b bVarD0 = d0(kVarH, bVarS1, kVar.i());
        List<l1> listP = eVarR.p();
        kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
        List<k50.y> typeParameters = kVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            l1 l1VarA = kVarH.f().a((k50.y) it.next());
            kotlin.jvm.internal.s.f(l1VarA);
            arrayList.add(l1VarA);
        }
        bVarS1.q1(bVarD0.a(), d50.v0.d(kVar.getVisibility()), kotlin.collections.u.P0(listP, arrayList));
        bVarS1.X0(false);
        bVarS1.Y0(bVarD0.b());
        bVarS1.f1(eVarR.o());
        kVarH.a().h().e(kVar, bVarS1);
        return bVarS1;
    }

    private final f50.e p1(k50.w wVar) {
        f50.e eVarO1 = f50.e.o1(R(), g50.h.a(L(), wVar), wVar.getName(), L().a().t().a(wVar), true);
        kotlin.jvm.internal.s.h(eVarO1, "createJavaMethod(...)");
        eVarO1.n1(null, O(), kotlin.collections.u.n(), kotlin.collections.u.n(), kotlin.collections.u.n(), L().g().p(wVar.getType(), i50.b.b(k2.COMMON, false, false, null, 6, null)), p40.e0.Companion.a(false, false, true), p40.t.f60943e, null);
        eVarO1.r1(false, false);
        L().a().h().b(wVar, eVarO1);
        return eVarO1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<f1> q1(t50.f fVar) {
        Collection<k50.r> collectionB = N().invoke().b(fVar);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionB, 10));
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            arrayList.add(Z((k50.r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<f1> r1(t50.f fVar) {
        Set<f1> setB1 = b1(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            f1 f1Var = (f1) obj;
            if (!d50.t0.d(f1Var) && d50.i.l(f1Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void s0(List<s1> list, p40.l lVar, int i11, k50.r rVar, k60.t0 t0Var, k60.t0 t0Var2) {
        q40.h hVarB = q40.h.f62446x0.b();
        t50.f name = rVar.getName();
        k60.t0 t0VarN = l2.n(t0Var);
        kotlin.jvm.internal.s.h(t0VarN, "makeNotNullable(...)");
        list.add(new s40.u0(lVar, null, i11, hVarB, name, t0VarN, rVar.L(), false, false, t0Var2 != null ? l2.n(t0Var2) : null, L().a().t().a(rVar)));
    }

    private final boolean s1(f1 f1Var) {
        d50.i iVar = d50.i.f23118o;
        t50.f name = f1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        if (!iVar.n(name)) {
            return false;
        }
        t50.f name2 = f1Var.getName();
        kotlin.jvm.internal.s.h(name2, "getName(...)");
        Set<f1> setB1 = b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setB1.iterator();
        while (it.hasNext()) {
            p40.z zVarL = d50.i.l((f1) it.next());
            if (zVarL != null) {
                arrayList.add(zVarL);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (e1(f1Var, (p40.z) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final void t0(Collection<f1> collection, t50.f fVar, Collection<? extends f1> collection2, boolean z11) {
        Collection<? extends f1> collectionD = e50.a.d(fVar, collection2, collection, R(), L().a().c(), L().a().k().a());
        kotlin.jvm.internal.s.h(collectionD, "resolveOverridesForNonStaticMembers(...)");
        if (!z11) {
            collection.addAll(collectionD);
            return;
        }
        Collection<? extends f1> collection3 = collectionD;
        List listP0 = kotlin.collections.u.P0(collection, collection3);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection3, 10));
        for (f1 f1VarH0 : collection3) {
            f1 f1Var = (f1) d50.t0.j(f1VarH0);
            if (f1Var == null) {
                kotlin.jvm.internal.s.f(f1VarH0);
            } else {
                kotlin.jvm.internal.s.f(f1VarH0);
                f1VarH0 = H0(f1VarH0, f1Var, listP0);
            }
            arrayList.add(f1VarH0);
        }
        collection.addAll(arrayList);
    }

    private final void u0(t50.f fVar, Collection<? extends f1> collection, Collection<? extends f1> collection2, Collection<f1> collection3, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        for (f1 f1Var : collection2) {
            u60.a.a(collection3, l1(f1Var, lVar, fVar, collection));
            u60.a.a(collection3, k1(f1Var, lVar, collection));
            u60.a.a(collection3, m1(f1Var, lVar));
        }
    }

    private final void v0(Set<? extends p40.y0> set, Collection<p40.y0> collection, Set<p40.y0> set2, z30.l<? super t50.f, ? extends Collection<? extends f1>> lVar) {
        for (p40.y0 y0Var : set) {
            f50.f fVarJ0 = J0(y0Var, lVar);
            if (fVarJ0 != null) {
                collection.add(fVarJ0);
                if (set2 != null) {
                    set2.add(y0Var);
                    return;
                }
                return;
            }
        }
    }

    private final void w0(t50.f fVar, Collection<p40.y0> collection) {
        k50.r rVar = (k50.r) kotlin.collections.u.U0(N().invoke().b(fVar));
        if (rVar == null) {
            return;
        }
        collection.add(L0(this, rVar, null, p40.e0.FINAL, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(k50.q it) {
        kotlin.jvm.internal.s.i(it, "it");
        return !it.g();
    }

    @Override // h50.t0
    protected void B(Collection<f1> result, t50.f name) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(name, "name");
        Set<f1> setB1 = b1(name);
        if (!d50.u0.f23199a.k(name) && !d50.i.f23118o.n(name)) {
            Set<f1> set = setB1;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (((p40.z) it.next()).isSuspend()) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (f1((f1) obj)) {
                    arrayList.add(obj);
                }
            }
            t0(result, name, arrayList, false);
            return;
        }
        u60.k kVarA = u60.k.f75322c.a();
        Collection<? extends f1> collectionD = e50.a.d(name, setB1, kotlin.collections.u.n(), R(), g60.w.f31448a, L().a().k().a());
        kotlin.jvm.internal.s.h(collectionD, "resolveOverridesForNonStaticMembers(...)");
        u0(name, result, collectionD, result, new a(this));
        u0(name, result, collectionD, kVarA, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setB1) {
            if (f1((f1) obj2)) {
                arrayList2.add(obj2);
            }
        }
        t0(result, name, kotlin.collections.u.P0(arrayList2, kVarA), true);
    }

    @Override // h50.t0
    protected void C(t50.f name, Collection<p40.y0> result) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(result, "result");
        if (this.f34622o.p()) {
            w0(name, result);
        }
        Set<p40.y0> setD1 = d1(name);
        if (setD1.isEmpty()) {
            return;
        }
        k.b bVar = u60.k.f75322c;
        u60.k kVarA = bVar.a();
        u60.k kVarA2 = bVar.a();
        v0(setD1, result, kVarA, new w(this));
        v0(kotlin.collections.a1.j(setD1, kVarA), kVarA2, null, new x(this));
        Collection<? extends p40.y0> collectionD = e50.a.d(name, kotlin.collections.a1.l(setD1, kVarA2), result, R(), L().a().c(), L().a().k().a());
        kotlin.jvm.internal.s.h(collectionD, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionD);
    }

    @Override // h50.t0
    protected Set<t50.f> D(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        if (this.f34622o.p()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(N().invoke().e());
        Collection<k60.t0> collectionM = R().j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        Iterator<T> it = collectionM.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(linkedHashSet, ((k60.t0) it.next()).m().d());
        }
        return linkedHashSet;
    }

    @Override // h50.t0
    protected p40.b1 O() {
        return w50.i.l(R());
    }

    @Override // h50.t0
    protected boolean V(f50.e eVar) {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        if (this.f34622o.p()) {
            return false;
        }
        return f1(eVar);
    }

    @Override // h50.t0
    protected t0.a Y(k50.r method, List<? extends l1> methodTypeParameters, k60.t0 returnType, List<? extends s1> valueParameters) {
        kotlin.jvm.internal.s.i(method, "method");
        kotlin.jvm.internal.s.i(methodTypeParameters, "methodTypeParameters");
        kotlin.jvm.internal.s.i(returnType, "returnType");
        kotlin.jvm.internal.s.i(valueParameters, "valueParameters");
        o.b bVarA = L().a().s().a(method, R(), returnType, null, valueParameters, methodTypeParameters);
        kotlin.jvm.internal.s.h(bVarA, "resolvePropagatedSignature(...)");
        k60.t0 t0VarD = bVarA.d();
        kotlin.jvm.internal.s.h(t0VarD, "getReturnType(...)");
        k60.t0 t0VarC = bVarA.c();
        List<s1> listF = bVarA.f();
        kotlin.jvm.internal.s.h(listF, "getValueParameters(...)");
        List<l1> listE = bVarA.e();
        kotlin.jvm.internal.s.h(listE, "getTypeParameters(...)");
        boolean zG = bVarA.g();
        List<String> listB = bVarA.b();
        kotlin.jvm.internal.s.h(listB, "getErrors(...)");
        return new t0.a(t0VarD, t0VarC, listF, listE, zG, listB);
    }

    public final j60.i<List<p40.d>> a1() {
        return this.f34624q;
    }

    @Override // h50.t0, d60.l, d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        n1(name, location);
        return super.b(name, location);
    }

    @Override // h50.t0, d60.l, d60.k
    public Collection<p40.y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        n1(name, location);
        return super.c(name, location);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h50.t0
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public p40.e R() {
        return this.f34621n;
    }

    @Override // d60.l, d60.n
    public p40.h g(t50.f name, x40.b location) {
        j60.h<t50.f, p40.e> hVar;
        p40.e eVarInvoke;
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        n1(name, location);
        z zVar = (z) Q();
        return (zVar == null || (hVar = zVar.f34628u) == null || (eVarInvoke = hVar.invoke(name)) == null) ? this.f34628u.invoke(name) : eVarInvoke;
    }

    public void n1(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        w40.a.a(L().a().l(), location, R(), name);
    }

    @Override // h50.t0
    public String toString() {
        return "Lazy Java member scope for " + this.f34622o.e();
    }

    @Override // h50.t0
    protected Set<t50.f> v(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        return kotlin.collections.a1.l(this.f34625r.invoke(), this.f34627t.invoke().keySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h50.t0
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<t50.f> x(d60.d kindFilter, z30.l<? super t50.f, Boolean> lVar) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        Collection<k60.t0> collectionM = R().j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        LinkedHashSet<t50.f> linkedHashSet = new LinkedHashSet<>();
        Iterator<T> it = collectionM.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(linkedHashSet, ((k60.t0) it.next()).m().a());
        }
        linkedHashSet.addAll(N().invoke().a());
        linkedHashSet.addAll(N().invoke().d());
        linkedHashSet.addAll(v(kindFilter, lVar));
        linkedHashSet.addAll(L().a().w().f(R(), L()));
        return linkedHashSet;
    }

    @Override // h50.t0
    protected void y(Collection<f1> result, t50.f name) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(name, "name");
        if (this.f34622o.q() && N().invoke().c(name) != null) {
            Collection<f1> collection = result;
            if (collection.isEmpty()) {
                k50.w wVarC = N().invoke().c(name);
                kotlin.jvm.internal.s.f(wVarC);
                result.add(p1(wVarC));
            } else {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (((f1) it.next()).i().isEmpty()) {
                        break;
                    }
                }
                k50.w wVarC2 = N().invoke().c(name);
                kotlin.jvm.internal.s.f(wVarC2);
                result.add(p1(wVarC2));
            }
        }
        L().a().w().e(R(), name, result, L());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h50.t0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public h50.b z() {
        return new h50.b(this.f34622o, u.f34610a);
    }

    public /* synthetic */ z(g50.k kVar, p40.e eVar, k50.g gVar, boolean z11, z zVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, eVar, gVar, z11, (i11 & 16) != 0 ? null : zVar);
    }
}
