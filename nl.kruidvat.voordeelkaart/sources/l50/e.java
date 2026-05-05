package l50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AbstractSignatureParts.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e<TAnnotation> {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o60.i f46197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d50.f0 f46198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o60.q f46199c;

        public a(o60.i iVar, d50.f0 f0Var, o60.q qVar) {
            this.f46197a = iVar;
            this.f46198b = f0Var;
            this.f46199c = qVar;
        }

        public final d50.f0 a() {
            return this.f46198b;
        }

        public final o60.i b() {
            return this.f46197a;
        }

        public final o60.q c() {
            return this.f46199c;
        }
    }

    private final l B(o60.i iVar) {
        o60.s sVarE = E();
        if (sVarE.F0(sVarE.x0(iVar))) {
            return l.NULLABLE;
        }
        if (sVarE.F0(sVarE.X(iVar))) {
            return null;
        }
        return l.NOT_NULL;
    }

    private final m K(m mVar, m mVar2) {
        return mVar == null ? mVar2 : (mVar2 != null && ((mVar.d() && !mVar2.d()) || ((mVar.d() || !mVar2.d()) && (mVar.c().compareTo(mVar2.c()) < 0 || mVar.c().compareTo(mVar2.c()) <= 0)))) ? mVar2 : mVar;
    }

    private final List<a> L(o60.i iVar) {
        return m(new a(iVar, i(iVar, u()), null), new d(this, E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable M(e eVar, o60.s sVar, a it) {
        o60.i iVarB;
        o60.p pVarQ0;
        List<o60.q> listV0;
        o60.i iVarB2;
        kotlin.jvm.internal.s.i(it, "it");
        if ((eVar.D() && (iVarB2 = it.b()) != null && sVar.K(iVarB2)) || (iVarB = it.b()) == null || (pVarQ0 = sVar.Q0(iVarB)) == null || (listV0 = sVar.v0(pVarQ0)) == null) {
            return null;
        }
        List<o60.m> listO = sVar.o(it.b());
        Iterator<T> it2 = listV0.iterator();
        Iterator<T> it3 = listO.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.u.y(listV0, 10), kotlin.collections.u.y(listO, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            o60.q qVar = (o60.q) it2.next();
            o60.i iVarP = sVar.p((o60.m) it3.next());
            arrayList.add(iVarP == null ? new a(null, it.a(), qVar) : new a(iVarP, eVar.i(iVarP, it.a()), qVar));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a(List list, e eVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o60.i iVarY = eVar.y((o60.i) it.next());
            if (iVarY != null) {
                arrayList.add(iVarY);
            }
        }
        return arrayList;
    }

    private static final List<o60.i> b(l30.m<? extends List<? extends o60.i>> mVar) {
        return (List) mVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i h(r1 r1Var, i[] iVarArr, int i11) {
        Map<Integer, i> mapB;
        i iVar;
        return (r1Var == null || (mapB = r1Var.b()) == null || (iVar = mapB.get(Integer.valueOf(i11))) == null) ? (i11 < 0 || i11 >= iVarArr.length) ? i.f46226e.a() : iVarArr[i11] : iVar;
    }

    private final d50.f0 i(o60.i iVar, d50.f0 f0Var) {
        return p().d(f0Var, q(iVar));
    }

    private final i j(o60.i iVar) {
        l lVarB;
        l lVarB2 = B(iVar);
        j jVar = null;
        if (lVarB2 == null) {
            o60.i iVarY = y(iVar);
            lVarB = iVarY != null ? B(iVarY) : null;
        } else {
            lVarB = lVarB2;
        }
        o60.s sVarE = E();
        o40.c cVar = o40.c.f56150a;
        if (cVar.l(A(sVarE.x0(iVar)))) {
            jVar = j.READ_ONLY;
        } else if (cVar.k(A(sVarE.X(iVar)))) {
            jVar = j.MUTABLE;
        }
        return new i(lVarB, jVar, E().h0(iVar) || J(iVar), lVarB != lVarB2);
    }

    private final i k(a aVar) {
        Iterable<? extends TAnnotation> iterableN;
        m mVarR;
        o60.i iVarB;
        o60.p pVarQ0;
        if (aVar.b() == null) {
            o60.s sVarE = E();
            o60.q qVarC = aVar.c();
            if ((qVarC != null ? sVarE.b0(qVarC) : null) == o60.y.IN) {
                return i.f46226e.a();
            }
        }
        boolean z11 = false;
        boolean z12 = aVar.c() == null;
        o60.i iVarB2 = aVar.b();
        if (iVarB2 == null || (iterableN = q(iVarB2)) == null) {
            iterableN = kotlin.collections.u.n();
        }
        o60.s sVarE2 = E();
        o60.i iVarB3 = aVar.b();
        o60.q qVarT = (iVarB3 == null || (pVarQ0 = sVarE2.Q0(iVarB3)) == null) ? null : sVarE2.T(pVarQ0);
        boolean z13 = t() == d50.c.TYPE_PARAMETER_BOUNDS;
        if (z12) {
            if (z13 || !x() || (iVarB = aVar.b()) == null || !F(iVarB)) {
                iterableN = kotlin.collections.u.N0(s(), iterableN);
            } else {
                Iterable<TAnnotation> iterableS = s();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : iterableS) {
                    if (!p().p(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                iterableN = kotlin.collections.u.P0(arrayList, iterableN);
            }
        }
        j jVarG = p().g(iterableN);
        m mVarH = p().h(iterableN, new l50.a(this, aVar));
        if (mVarH != null) {
            l lVarC = mVarH.c();
            if (mVarH.c() == l.NOT_NULL && qVarT != null) {
                z11 = true;
            }
            return new i(lVarC, jVarG, z11, mVarH.d());
        }
        d50.c cVarT = (z12 || z13) ? t() : d50.c.TYPE_USE;
        d50.f0 f0VarA = aVar.a();
        d50.w wVarA = f0VarA != null ? f0VarA.a(cVarT) : null;
        m mVarR2 = qVarT != null ? r(qVarT) : null;
        m mVarW = w(mVarR2, wVarA);
        boolean z14 = (mVarR2 != null ? mVarR2.c() : null) == l.NOT_NULL || !(qVarT == null || wVarA == null || !wVarA.c());
        o60.q qVarC2 = aVar.c();
        if (qVarC2 == null || (mVarR = r(qVarC2)) == null) {
            mVarR = null;
        } else if (mVarR.c() == l.NULLABLE) {
            mVarR = m.b(mVarR, l.FORCE_FLEXIBILITY, false, 2, null);
        }
        m mVarK = K(mVarR, mVarW);
        l lVarC2 = mVarK != null ? mVarK.c() : null;
        if (mVarK != null && mVarK.d()) {
            z11 = true;
        }
        return new i(lVarC2, jVarG, z14, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(e eVar, a aVar, Object extractNullability) {
        kotlin.jvm.internal.s.i(extractNullability, "$this$extractNullability");
        return eVar.o(extractNullability, aVar.b());
    }

    private final <T> List<T> m(T t11, z30.l<? super T, ? extends Iterable<? extends T>> lVar) {
        ArrayList arrayList = new ArrayList(1);
        n(t11, arrayList, lVar);
        return arrayList;
    }

    private final <T> void n(T t11, List<T> list, z30.l<? super T, ? extends Iterable<? extends T>> lVar) {
        list.add(t11);
        Iterable<? extends T> iterableInvoke = lVar.invoke(t11);
        if (iterableInvoke != null) {
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                n(it.next(), list, lVar);
            }
        }
    }

    private final m r(o60.q qVar) {
        List<o60.i> listB;
        l lVar;
        o60.s sVarE = E();
        if (!I(qVar)) {
            return null;
        }
        List<o60.i> listK0 = sVarE.K0(qVar);
        if (listK0 == null || !listK0.isEmpty()) {
            Iterator<T> it = listK0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!sVarE.n((o60.i) it.next())) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listK0) {
                        if (B((o60.i) obj) != null) {
                            arrayList.add(obj);
                        }
                    }
                    l30.m mVarA = l30.n.a(l30.q.NONE, new b(listK0, this));
                    if (!arrayList.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                if (C((o60.i) it2.next())) {
                                    listB = listK0;
                                }
                            }
                        }
                        return new m(l.FORCE_FLEXIBILITY, false);
                    }
                    if (!b(mVarA).isEmpty()) {
                        List<o60.i> listB2 = b(mVarA);
                        if (listB2 == null || !listB2.isEmpty()) {
                            Iterator<T> it3 = listB2.iterator();
                            while (it3.hasNext()) {
                                if (C((o60.i) it3.next())) {
                                    listB = b(mVarA);
                                }
                            }
                        }
                        return new m(l.FORCE_FLEXIBILITY, true);
                    }
                    if (listB == null || !listB.isEmpty()) {
                        Iterator<T> it4 = listB.iterator();
                        while (it4.hasNext()) {
                            if (!sVarE.P((o60.i) it4.next())) {
                                lVar = l.NOT_NULL;
                                break;
                            }
                        }
                        lVar = l.NULLABLE;
                    } else {
                        lVar = l.NULLABLE;
                    }
                    return new m(lVar, listB != listK0);
                }
            }
        }
        return null;
    }

    public abstract t50.d A(o60.i iVar);

    public boolean C(o60.i iVar) {
        kotlin.jvm.internal.s.i(iVar, "<this>");
        return true;
    }

    public abstract boolean D();

    public abstract o60.s E();

    public abstract boolean F(o60.i iVar);

    public abstract boolean G();

    public abstract boolean H(o60.i iVar, o60.i iVar2);

    public abstract boolean I(o60.q qVar);

    public abstract boolean J(o60.i iVar);

    public final z30.l<Integer, i> g(o60.i iVar, Iterable<? extends o60.i> overrides, r1 r1Var, boolean z11) {
        int size;
        o60.i iVarB;
        kotlin.jvm.internal.s.i(iVar, "<this>");
        kotlin.jvm.internal.s.i(overrides, "overrides");
        List<a> listL = L(iVar);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(overrides, 10));
        Iterator<? extends o60.i> it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(L(it.next()));
        }
        if (z()) {
            size = 1;
            break;
        }
        if (G() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
            Iterator<? extends o60.i> it2 = overrides.iterator();
            while (it2.hasNext()) {
                if (!H(iVar, it2.next())) {
                    size = 1;
                    break;
                }
            }
        }
        size = listL.size();
        i[] iVarArr = new i[size];
        int i11 = 0;
        while (i11 < size) {
            i iVarK = k(listL.get(i11));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) kotlin.collections.u.v0((List) it3.next(), i11);
                i iVarJ = (aVar == null || (iVarB = aVar.b()) == null) ? null : j(iVarB);
                if (iVarJ != null) {
                    arrayList2.add(iVarJ);
                }
            }
            iVarArr[i11] = t1.a(iVarK, arrayList2, i11 == 0 && G(), i11 == 0 && v(), z11);
            i11++;
        }
        return new c(r1Var, iVarArr);
    }

    public abstract boolean o(TAnnotation tannotation, o60.i iVar);

    public abstract d50.b<TAnnotation> p();

    public abstract Iterable<TAnnotation> q(o60.i iVar);

    public abstract Iterable<TAnnotation> s();

    public abstract d50.c t();

    public abstract d50.f0 u();

    public abstract boolean v();

    protected abstract m w(m mVar, d50.w wVar);

    public abstract boolean x();

    public abstract o60.i y(o60.i iVar);

    public boolean z() {
        return false;
    }
}
