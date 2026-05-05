package com.google.firebase.firestore.local;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.local.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LocalStore.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f19094o = TimeUnit.MINUTES.toSeconds(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f19095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f19096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f19097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v0 f19098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.firebase.firestore.local.b f19099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e1 f19100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o f19101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a1 f19102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d1 f19103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t3 f19104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.firebase.firestore.local.a f19105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SparseArray<u3> f19106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<nv.j0, Integer> f19107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final nv.i0 f19108n;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocalStore.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<pv.k, pv.r> f19109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<pv.k> f19110b;

        private b(Map<pv.k, pv.r> map, Set<pv.k> set) {
            this.f19109a = map;
            this.f19110b = set;
        }
    }

    public a0(y0 y0Var, a1 a1Var, lv.j jVar) {
        vv.b.c(y0Var.j(), "LocalStore was passed an unstarted persistence implementation", new Object[0]);
        this.f19095a = y0Var;
        this.f19102h = a1Var;
        this.f19096b = y0Var.c();
        t3 t3VarI = y0Var.i();
        this.f19104j = t3VarI;
        this.f19105k = y0Var.a();
        this.f19108n = nv.i0.b(t3VarI.c());
        this.f19100f = y0Var.h();
        d1 d1Var = new d1();
        this.f19103i = d1Var;
        this.f19106l = new SparseArray<>();
        this.f19107m = new HashMap();
        y0Var.g().p(d1Var);
        v(jVar);
    }

    private static boolean B(u3 u3Var, u3 u3Var2, uv.q qVar) {
        if (u3Var.d().isEmpty()) {
            return true;
        }
        long seconds = u3Var2.f().b().getSeconds() - u3Var.f().b().getSeconds();
        long j11 = f19094o;
        if (seconds < j11 && u3Var2.b().b().getSeconds() - u3Var.b().b().getSeconds() < j11) {
            return qVar != null && (qVar.a().size() + qVar.b().size()) + qVar.c().size() > 0;
        }
        return true;
    }

    private void D() {
        this.f19095a.l("Start IndexManager", new Runnable() { // from class: com.google.firebase.firestore.local.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f19283a.f19097c.start();
            }
        });
    }

    private void E() {
        this.f19095a.l("Start MutationQueue", new Runnable() { // from class: com.google.firebase.firestore.local.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f19298a.f19098d.start();
            }
        });
    }

    public static /* synthetic */ cv.c a(a0 a0Var, int i11) {
        qv.g gVarE = a0Var.f19098d.e(i11);
        vv.b.c(gVarE != null, "Attempt to reject nonexistent batch!", new Object[0]);
        a0Var.f19098d.c(gVarE);
        a0Var.f19098d.a();
        a0Var.f19099e.a(i11);
        a0Var.f19101g.i(gVarE.f());
        return a0Var.f19101g.c(gVarE.f());
    }

    public static /* synthetic */ void b(a0 a0Var, int i11) {
        u3 u3Var = a0Var.f19106l.get(i11);
        vv.b.c(u3Var != null, "Tried to release nonexistent target: %s", Integer.valueOf(i11));
        Iterator<pv.k> it = a0Var.f19103i.h(i11).iterator();
        while (it.hasNext()) {
            a0Var.f19095a.g().h(it.next());
        }
        a0Var.f19095a.g().n(u3Var);
        a0Var.f19106l.remove(i11);
        a0Var.f19107m.remove(u3Var.g());
    }

    public static /* synthetic */ void c(a0 a0Var, List list) {
        a0Var.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            int iC = b0Var.c();
            a0Var.f19103i.b(b0Var.a(), iC);
            cv.e<pv.k> eVarB = b0Var.b();
            Iterator<pv.k> it2 = eVarB.iterator();
            while (it2.hasNext()) {
                a0Var.f19095a.g().h(it2.next());
            }
            a0Var.f19103i.g(eVarB, iC);
            if (!b0Var.d()) {
                u3 u3Var = a0Var.f19106l.get(iC);
                vv.b.c(u3Var != null, "Can't set limbo-free snapshot version for unknown target: %s", Integer.valueOf(iC));
                u3 u3VarJ = u3Var.j(u3Var.f());
                a0Var.f19106l.put(iC, u3VarJ);
                if (B(u3Var, u3VarJ, null)) {
                    a0Var.f19104j.a(u3VarJ);
                }
            }
        }
    }

    public static /* synthetic */ n d(a0 a0Var, Set set, List list, Timestamp timestamp) {
        Map<pv.k, pv.r> mapC = a0Var.f19100f.c(set);
        HashSet hashSet = new HashSet();
        for (Map.Entry<pv.k, pv.r> entry : mapC.entrySet()) {
            if (!entry.getValue().o()) {
                hashSet.add(entry.getKey());
            }
        }
        Map<pv.k, x0> mapF = a0Var.f19101g.f(mapC);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qv.f fVar = (qv.f) it.next();
            pv.s sVarD = fVar.d(mapF.get(fVar.g()).a());
            if (sVarD != null) {
                arrayList.add(new qv.l(fVar.g(), sVarD, sVarD.l(), qv.m.a(true)));
            }
        }
        qv.g gVarH = a0Var.f19098d.h(timestamp, arrayList, list);
        a0Var.f19099e.b(gVarH.e(), gVarH.a(mapF, hashSet));
        return n.a(gVarH.e(), mapF);
    }

    public static /* synthetic */ cv.c f(a0 a0Var, uv.l lVar, pv.v vVar) {
        a0Var.getClass();
        Map<Integer, uv.q> mapD = lVar.d();
        long jD = a0Var.f19095a.g().d();
        for (Map.Entry<Integer, uv.q> entry : mapD.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            uv.q value = entry.getValue();
            u3 u3Var = a0Var.f19106l.get(iIntValue);
            if (u3Var != null) {
                a0Var.f19104j.f(value.c(), iIntValue);
                a0Var.f19104j.b(value.a(), iIntValue);
                u3 u3VarL = u3Var.l(jD);
                if (lVar.e().containsKey(key)) {
                    com.google.protobuf.i iVar = com.google.protobuf.i.f20331b;
                    pv.v vVar2 = pv.v.f61980b;
                    u3VarL = u3VarL.k(iVar, vVar2).j(vVar2);
                } else if (!value.d().isEmpty()) {
                    u3VarL = u3VarL.k(value.d(), lVar.c());
                }
                a0Var.f19106l.put(iIntValue, u3VarL);
                if (B(u3Var, u3VarL, value)) {
                    a0Var.f19104j.a(u3VarL);
                }
            }
        }
        Map<pv.k, pv.r> mapA = lVar.a();
        Set<pv.k> setB = lVar.b();
        for (pv.k kVar : mapA.keySet()) {
            if (setB.contains(kVar)) {
                a0Var.f19095a.g().e(kVar);
            }
        }
        b bVarX = a0Var.x(mapA);
        Map<pv.k, pv.r> map = bVarX.f19109a;
        pv.v vVarD = a0Var.f19104j.d();
        if (!vVar.equals(pv.v.f61980b)) {
            vv.b.c(vVar.compareTo(vVarD) >= 0, "Watch stream reverted to previous snapshot?? (%s < %s)", vVar, vVarD);
            a0Var.f19104j.e(vVar);
        }
        return a0Var.f19101g.d(map, bVarX.f19110b);
    }

    public static /* synthetic */ cv.c g(a0 a0Var, qv.h hVar) {
        a0Var.getClass();
        qv.g gVarB = hVar.b();
        a0Var.f19098d.g(gVarB, hVar.f());
        a0Var.m(hVar);
        a0Var.f19098d.a();
        a0Var.f19099e.a(hVar.b().e());
        a0Var.f19101g.i(a0Var.p(hVar));
        return a0Var.f19101g.c(gVarB.f());
    }

    private void m(qv.h hVar) {
        qv.g gVarB = hVar.b();
        for (pv.k kVar : gVarB.f()) {
            pv.r rVarD = this.f19100f.d(kVar);
            pv.v vVarB = hVar.d().b(kVar);
            vv.b.c(vVarB != null, "docVersions should contain every doc in the write.", new Object[0]);
            if (rVarD.getVersion().compareTo(vVarB) < 0) {
                gVarB.c(rVarD, hVar);
                if (rVarD.o()) {
                    this.f19100f.a(rVarD, hVar.c());
                }
            }
        }
        this.f19098d.c(gVarB);
    }

    @NonNull
    private Set<pv.k> p(qv.h hVar) {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < hVar.e().size(); i11++) {
            if (!hVar.e().get(i11).a().isEmpty()) {
                hashSet.add(hVar.b().h().get(i11).g());
            }
        }
        return hashSet;
    }

    private void v(lv.j jVar) {
        m mVarD = this.f19095a.d(jVar);
        this.f19097c = mVarD;
        this.f19098d = this.f19095a.e(jVar, mVarD);
        com.google.firebase.firestore.local.b bVarB = this.f19095a.b(jVar);
        this.f19099e = bVarB;
        this.f19101g = new o(this.f19100f, this.f19098d, bVarB, this.f19097c);
        this.f19100f.e(this.f19097c);
        this.f19102h.a(this.f19101g, this.f19097c);
    }

    private b x(Map<pv.k, pv.r> map) {
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Map<pv.k, pv.r> mapC = this.f19100f.c(map.keySet());
        for (Map.Entry<pv.k, pv.r> entry : map.entrySet()) {
            pv.k key = entry.getKey();
            pv.r value = entry.getValue();
            pv.r rVar = mapC.get(key);
            if (value.g() != rVar.g()) {
                hashSet.add(key);
            }
            if (value.e() && value.getVersion().equals(pv.v.f61980b)) {
                arrayList.add(value.getKey());
                map2.put(key, value);
            } else if (!rVar.o() || value.getVersion().compareTo(rVar.getVersion()) > 0 || (value.getVersion().compareTo(rVar.getVersion()) == 0 && rVar.n())) {
                vv.b.c(!pv.v.f61980b.equals(value.h()), "Cannot add a document when the remote version is zero", new Object[0]);
                this.f19100f.a(value, value.h());
                map2.put(key, value);
            } else {
                vv.r.a("LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", key, rVar.getVersion(), value.getVersion());
            }
        }
        this.f19100f.removeAll(arrayList);
        return new b(map2, hashSet);
    }

    public void A(final com.google.protobuf.i iVar) {
        this.f19095a.l("Set stream token", new Runnable() { // from class: com.google.firebase.firestore.local.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f19384a.f19098d.i(iVar);
            }
        });
    }

    public void C() {
        this.f19095a.f().run();
        D();
        E();
    }

    public n F(final List<qv.f> list) {
        final Timestamp timestampS = Timestamp.s();
        final HashSet hashSet = new HashSet();
        Iterator<qv.f> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().g());
        }
        return (n) this.f19095a.k("Locally write mutations", new vv.t() { // from class: com.google.firebase.firestore.local.t
            @Override // vv.t
            public final Object get() {
                return a0.d(this.f19331a, hashSet, list, timestampS);
            }
        });
    }

    public cv.c<pv.k, pv.h> k(final qv.h hVar) {
        return (cv.c) this.f19095a.k("Acknowledge batch", new vv.t() { // from class: com.google.firebase.firestore.local.z
            @Override // vv.t
            public final Object get() {
                return a0.g(this.f19408a, hVar);
            }
        });
    }

    public cv.c<pv.k, pv.h> l(final uv.l lVar) {
        final pv.v vVarC = lVar.c();
        return (cv.c) this.f19095a.k("Apply remote event", new vv.t() { // from class: com.google.firebase.firestore.local.x
            @Override // vv.t
            public final Object get() {
                return a0.f(this.f19391a, lVar, vVarC);
            }
        });
    }

    public g0.c n(final g0 g0Var) {
        return (g0.c) this.f19095a.k("Collect garbage", new vv.t() { // from class: com.google.firebase.firestore.local.u
            @Override // vv.t
            public final Object get() {
                return g0Var.f(this.f19363a.f19106l);
            }
        });
    }

    public m o() {
        return this.f19097c;
    }

    public pv.v q() {
        return this.f19104j.d();
    }

    public com.google.protobuf.i r() {
        return this.f19098d.f();
    }

    public o s() {
        return this.f19101g;
    }

    public qv.g t(int i11) {
        return this.f19098d.d(i11);
    }

    public cv.c<pv.k, pv.h> u(lv.j jVar) {
        List<qv.g> listJ = this.f19098d.j();
        v(jVar);
        D();
        E();
        List<qv.g> listJ2 = this.f19098d.j();
        cv.e<pv.k> eVarD = pv.k.d();
        Iterator it = Arrays.asList(listJ, listJ2).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                Iterator<qv.f> it3 = ((qv.g) it2.next()).h().iterator();
                while (it3.hasNext()) {
                    eVarD = eVarD.a(it3.next().g());
                }
            }
        }
        return this.f19101g.c(eVarD);
    }

    public void w(final List<b0> list) {
        this.f19095a.l("notifyLocalViewChanges", new Runnable() { // from class: com.google.firebase.firestore.local.s
            @Override // java.lang.Runnable
            public final void run() {
                a0.c(this.f19314a, list);
            }
        });
    }

    public cv.c<pv.k, pv.h> y(final int i11) {
        return (cv.c) this.f19095a.k("Reject batch", new vv.t() { // from class: com.google.firebase.firestore.local.w
            @Override // vv.t
            public final Object get() {
                return a0.a(this.f19387a, i11);
            }
        });
    }

    public void z(final int i11) {
        this.f19095a.l("Release target", new Runnable() { // from class: com.google.firebase.firestore.local.y
            @Override // java.lang.Runnable
            public final void run() {
                a0.b(this.f19402a, i11);
            }
        });
    }
}
