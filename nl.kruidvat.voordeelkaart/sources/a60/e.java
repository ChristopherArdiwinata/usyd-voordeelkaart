package a60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import k60.e1;
import k60.t0;
import kotlin.collections.u;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l60.c0;
import l60.g;
import l60.t;
import m40.j;
import p40.a0;
import p40.h0;
import p40.i;
import p40.i0;
import p40.m;
import p40.q1;
import p40.s1;
import p40.x0;
import p40.y0;
import t50.f;
import u60.b;
import w60.h;
import w60.k;
import z30.l;

/* JADX INFO: compiled from: DescriptorUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f903a;

    /* JADX INFO: compiled from: DescriptorUtils.kt */
    static final /* synthetic */ class a extends p implements l<s1, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f904b = new a();

        a() {
            super(1, s1.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(s1 p02) {
            s.i(p02, "p0");
            return Boolean.valueOf(p02.y0());
        }
    }

    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public static final class b extends b.AbstractC1126b<p40.b, p40.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0<p40.b> f905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<p40.b, Boolean> f906b;

        /* JADX WARN: Multi-variable type inference failed */
        b(n0<p40.b> n0Var, l<? super p40.b, Boolean> lVar) {
            this.f905a = n0Var;
            this.f906b = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // u60.b.AbstractC1126b, u60.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(p40.b current) {
            s.i(current, "current");
            if (this.f905a.f45123a == null && this.f906b.invoke(current).booleanValue()) {
                this.f905a.f45123a = current;
            }
        }

        @Override // u60.b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean c(p40.b current) {
            s.i(current, "current");
            return this.f905a.f45123a == null;
        }

        @Override // u60.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public p40.b a() {
            return this.f905a.f45123a;
        }
    }

    static {
        f fVarI = f.i("value");
        s.h(fVarI, "identifier(...)");
        f903a = fVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h A(boolean z11, p40.b bVar) {
        s.f(bVar);
        return z(bVar, z11);
    }

    public static final p40.e B(h0 h0Var, t50.c topLevelClassFqName, x40.b location) {
        s.i(h0Var, "<this>");
        s.i(topLevelClassFqName, "topLevelClassFqName");
        s.i(location, "location");
        topLevelClassFqName.c();
        p40.h hVarG = h0Var.p0(topLevelClassFqName.d()).m().g(topLevelClassFqName.f(), location);
        if (hVarG instanceof p40.e) {
            return (p40.e) hVarG;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m a(m it) {
        s.i(it, "it");
        return it.b();
    }

    public static final boolean f(s1 s1Var) {
        s.i(s1Var, "<this>");
        Boolean boolE = u60.b.e(u.e(s1Var), a60.a.f899a, a.f904b);
        s.h(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable g(s1 s1Var) {
        Collection<s1> collectionD = s1Var.d();
        ArrayList arrayList = new ArrayList(u.y(collectionD, 10));
        Iterator<T> it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) it.next()).a());
        }
        return arrayList;
    }

    public static final p40.b h(p40.b bVar, boolean z11, l<? super p40.b, Boolean> predicate) {
        s.i(bVar, "<this>");
        s.i(predicate, "predicate");
        return (p40.b) u60.b.b(u.e(bVar), new c(z11), new b(new n0(), predicate));
    }

    public static /* synthetic */ p40.b i(p40.b bVar, boolean z11, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return h(bVar, z11, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable j(boolean z11, p40.b bVar) {
        Collection<? extends p40.b> collectionD;
        if (z11) {
            bVar = bVar != null ? bVar.a() : null;
        }
        return (bVar == null || (collectionD = bVar.d()) == null) ? u.n() : collectionD;
    }

    public static final t50.c k(m mVar) {
        s.i(mVar, "<this>");
        t50.d dVarP = p(mVar);
        if (!dVarP.f()) {
            dVarP = null;
        }
        if (dVarP != null) {
            return dVarP.m();
        }
        return null;
    }

    public static final p40.e l(q40.c cVar) {
        s.i(cVar, "<this>");
        p40.h hVarH = cVar.getType().M0().h();
        if (hVarH instanceof p40.e) {
            return (p40.e) hVarH;
        }
        return null;
    }

    public static final j m(m mVar) {
        s.i(mVar, "<this>");
        return s(mVar).f();
    }

    public static final t50.b n(p40.h hVar) {
        m mVarB;
        t50.b bVarN;
        if (hVar != null && (mVarB = hVar.b()) != null) {
            if (mVarB instanceof p40.n0) {
                t50.c cVarE = ((p40.n0) mVarB).e();
                f name = hVar.getName();
                s.h(name, "getName(...)");
                return new t50.b(cVarE, name);
            }
            if ((mVarB instanceof i) && (bVarN = n((p40.h) mVarB)) != null) {
                f name2 = hVar.getName();
                s.h(name2, "getName(...)");
                return bVarN.d(name2);
            }
        }
        return null;
    }

    public static final t50.c o(m mVar) {
        s.i(mVar, "<this>");
        t50.c cVarN = w50.i.n(mVar);
        s.h(cVarN, "getFqNameSafe(...)");
        return cVarN;
    }

    public static final t50.d p(m mVar) {
        s.i(mVar, "<this>");
        t50.d dVarM = w50.i.m(mVar);
        s.h(dVarM, "getFqName(...)");
        return dVarM;
    }

    public static final a0<e1> q(p40.e eVar) {
        q1<e1> q1VarS = eVar != null ? eVar.S() : null;
        if (q1VarS instanceof a0) {
            return (a0) q1VarS;
        }
        return null;
    }

    public static final g r(h0 h0Var) {
        s.i(h0Var, "<this>");
        t tVar = (t) h0Var.E(l60.h.a());
        c0 c0Var = tVar != null ? (c0) tVar.a() : null;
        return c0Var instanceof c0.a ? ((c0.a) c0Var).b() : g.a.f46346a;
    }

    public static final h0 s(m mVar) {
        s.i(mVar, "<this>");
        h0 h0VarG = w50.i.g(mVar);
        s.h(h0VarG, "getContainingModule(...)");
        return h0VarG;
    }

    public static final i0<e1> t(p40.e eVar) {
        q1<e1> q1VarS = eVar != null ? eVar.S() : null;
        if (q1VarS instanceof i0) {
            return (i0) q1VarS;
        }
        return null;
    }

    public static final h<m> u(m mVar) {
        s.i(mVar, "<this>");
        return k.C(v(mVar), 1);
    }

    public static final h<m> v(m mVar) {
        s.i(mVar, "<this>");
        return k.n(mVar, a60.b.f900a);
    }

    public static final p40.b w(p40.b bVar) {
        s.i(bVar, "<this>");
        if (!(bVar instanceof x0)) {
            return bVar;
        }
        y0 y0VarT = ((x0) bVar).T();
        s.h(y0VarT, "getCorrespondingProperty(...)");
        return y0VarT;
    }

    public static final p40.e x(p40.e eVar) {
        s.i(eVar, "<this>");
        for (t0 t0Var : eVar.o().M0().m()) {
            if (!j.c0(t0Var)) {
                p40.h hVarH = t0Var.M0().h();
                if (w50.i.w(hVarH)) {
                    s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (p40.e) hVarH;
                }
            }
        }
        return null;
    }

    public static final boolean y(h0 h0Var) {
        c0 c0Var;
        s.i(h0Var, "<this>");
        t tVar = (t) h0Var.E(l60.h.a());
        return (tVar == null || (c0Var = (c0) tVar.a()) == null || !c0Var.a()) ? false : true;
    }

    public static final h<p40.b> z(p40.b bVar, boolean z11) {
        s.i(bVar, "<this>");
        if (z11) {
            bVar = bVar.a();
        }
        h hVarT = k.t(bVar);
        Collection<? extends p40.b> collectionD = bVar.d();
        s.h(collectionD, "getOverriddenDescriptors(...)");
        return k.W(hVarT, k.L(u.e0(collectionD), new d(z11)));
    }
}
