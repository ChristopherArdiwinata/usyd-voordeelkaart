package x6;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import w6.e;
import x6.b;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w6.f f86049a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w6.f f86052d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86050b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86051c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f86053e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f86054f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC1273b f86055g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f86056h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f86057i = new ArrayList<>();

    public e(w6.f fVar) {
        this.f86049a = fVar;
        this.f86052d = fVar;
    }

    private void a(f fVar, int i11, int i12, f fVar2, ArrayList<m> arrayList, m mVar) {
        int i13;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f86061d;
        if (pVar.f86103c == null) {
            w6.f fVar4 = this.f86049a;
            if (pVar == fVar4.f83083e || pVar == fVar4.f83085f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i12);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f86103c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f86108h.f86068k) {
                if (dVar instanceof f) {
                    i13 = i11;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    a((f) dVar, i13, 0, fVar3, arrayList2, mVar2);
                } else {
                    i13 = i11;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                i11 = i13;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            int i14 = i11;
            f fVar5 = fVar2;
            ArrayList<m> arrayList3 = arrayList;
            for (d dVar2 : pVar.f86109i.f86068k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i14, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i14 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f86084k.f86068k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i14, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f86108h.f86069l) {
                if (fVar6 == fVar5) {
                    mVar2.f86078b = true;
                }
                a(fVar6, i14, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f86109i.f86069l) {
                if (fVar7 == fVar5) {
                    mVar2.f86078b = true;
                }
                a(fVar7, i14, 1, fVar5, arrayList3, mVar2);
            }
            if (i14 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f86084k.f86069l.iterator();
                while (it.hasNext()) {
                    a(it.next(), i14, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(w6.f r20) {
        /*
            Method dump skipped, instruction units count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.e.b(w6.f):boolean");
    }

    private int e(w6.f fVar, int i11) {
        int size = this.f86057i.size();
        long jMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            jMax = Math.max(jMax, this.f86057i.get(i12).b(fVar, i11));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i11, ArrayList<m> arrayList) {
        for (d dVar : pVar.f86108h.f86068k) {
            if (dVar instanceof f) {
                a((f) dVar, i11, 0, pVar.f86109i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f86108h, i11, 0, pVar.f86109i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f86109i.f86068k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i11, 1, pVar.f86108h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f86109i, i11, 1, pVar.f86108h, arrayList, null);
            }
        }
        int i12 = i11;
        if (i12 == 1) {
            for (d dVar3 : ((n) pVar).f86084k.f86068k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i12, 2, null, arrayList, null);
                }
                i12 = i11;
            }
        }
    }

    private void l(w6.e eVar, e.b bVar, int i11, e.b bVar2, int i12) {
        b.a aVar = this.f86056h;
        aVar.f86037a = bVar;
        aVar.f86038b = bVar2;
        aVar.f86039c = i11;
        aVar.f86040d = i12;
        this.f86055g.b(eVar, aVar);
        eVar.r1(this.f86056h.f86041e);
        eVar.S0(this.f86056h.f86042f);
        eVar.R0(this.f86056h.f86044h);
        eVar.H0(this.f86056h.f86043g);
    }

    public void c() {
        d(this.f86053e);
        this.f86057i.clear();
        m.f86076h = 0;
        i(this.f86049a.f83083e, 0, this.f86057i);
        i(this.f86049a.f83085f, 1, this.f86057i);
        this.f86050b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f86052d.f83083e.f();
        this.f86052d.f83085f.f();
        arrayList.add(this.f86052d.f83083e);
        arrayList.add(this.f86052d.f83085f);
        HashSet hashSet = null;
        for (w6.e eVar : this.f86052d.V0) {
            if (eVar instanceof w6.h) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.m0()) {
                    if (eVar.f83079c == null) {
                        eVar.f83079c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f83079c);
                } else {
                    arrayList.add(eVar.f83083e);
                }
                if (eVar.o0()) {
                    if (eVar.f83081d == null) {
                        eVar.f83081d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f83081d);
                } else {
                    arrayList.add(eVar.f83085f);
                }
                if (eVar instanceof w6.j) {
                    arrayList.add(new k(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (p pVar : arrayList) {
            if (pVar.f86102b != this.f86052d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z11) {
        boolean z12;
        boolean z13 = false;
        if (this.f86050b || this.f86051c) {
            for (w6.e eVar : this.f86049a.V0) {
                eVar.p();
                eVar.f83075a = false;
                eVar.f83083e.r();
                eVar.f83085f.q();
            }
            this.f86049a.p();
            w6.f fVar = this.f86049a;
            fVar.f83075a = false;
            fVar.f83083e.r();
            this.f86049a.f83085f.q();
            this.f86051c = false;
        }
        if (b(this.f86052d)) {
            return false;
        }
        this.f86049a.t1(0);
        this.f86049a.u1(0);
        e.b bVarW = this.f86049a.w(0);
        e.b bVarW2 = this.f86049a.w(1);
        if (this.f86050b) {
            c();
        }
        int iB0 = this.f86049a.b0();
        int iC0 = this.f86049a.c0();
        this.f86049a.f83083e.f86108h.d(iB0);
        this.f86049a.f83085f.f86108h.d(iC0);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (bVarW == bVar || bVarW2 == bVar) {
            if (z11) {
                Iterator<p> it = this.f86053e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!it.next().m()) {
                        z11 = false;
                        break;
                    }
                }
            }
            if (z11 && bVarW == e.b.WRAP_CONTENT) {
                this.f86049a.W0(e.b.FIXED);
                w6.f fVar2 = this.f86049a;
                fVar2.r1(e(fVar2, 0));
                w6.f fVar3 = this.f86049a;
                fVar3.f83083e.f86105e.d(fVar3.a0());
            }
            if (z11 && bVarW2 == e.b.WRAP_CONTENT) {
                this.f86049a.n1(e.b.FIXED);
                w6.f fVar4 = this.f86049a;
                fVar4.S0(e(fVar4, 1));
                w6.f fVar5 = this.f86049a;
                fVar5.f83085f.f86105e.d(fVar5.z());
            }
        }
        w6.f fVar6 = this.f86049a;
        e.b bVar2 = fVar6.f83078b0[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int iA0 = fVar6.a0() + iB0;
            this.f86049a.f83083e.f86109i.d(iA0);
            this.f86049a.f83083e.f86105e.d(iA0 - iB0);
            m();
            w6.f fVar7 = this.f86049a;
            e.b bVar4 = fVar7.f83078b0[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int iZ = fVar7.z() + iC0;
                this.f86049a.f83085f.f86109i.d(iZ);
                this.f86049a.f83085f.f86105e.d(iZ - iC0);
            }
            m();
            z12 = true;
        } else {
            z12 = false;
        }
        for (p pVar : this.f86053e) {
            if (pVar.f86102b != this.f86049a || pVar.f86107g) {
                pVar.e();
            }
        }
        Iterator<p> it2 = this.f86053e.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z13 = true;
                break;
            }
            p next = it2.next();
            if (z12 || next.f86102b != this.f86049a) {
                if (!next.f86108h.f86067j || ((!next.f86109i.f86067j && !(next instanceof j)) || (!next.f86105e.f86067j && !(next instanceof c) && !(next instanceof j)))) {
                    break;
                }
            }
        }
        this.f86049a.W0(bVarW);
        this.f86049a.n1(bVarW2);
        return z13;
    }

    public boolean g(boolean z11) {
        if (this.f86050b) {
            for (w6.e eVar : this.f86049a.V0) {
                eVar.p();
                eVar.f83075a = false;
                l lVar = eVar.f83083e;
                lVar.f86105e.f86067j = false;
                lVar.f86107g = false;
                lVar.r();
                n nVar = eVar.f83085f;
                nVar.f86105e.f86067j = false;
                nVar.f86107g = false;
                nVar.q();
            }
            this.f86049a.p();
            w6.f fVar = this.f86049a;
            fVar.f83075a = false;
            l lVar2 = fVar.f83083e;
            lVar2.f86105e.f86067j = false;
            lVar2.f86107g = false;
            lVar2.r();
            n nVar2 = this.f86049a.f83085f;
            nVar2.f86105e.f86067j = false;
            nVar2.f86107g = false;
            nVar2.q();
            c();
        }
        if (b(this.f86052d)) {
            return false;
        }
        this.f86049a.t1(0);
        this.f86049a.u1(0);
        this.f86049a.f83083e.f86108h.d(0);
        this.f86049a.f83085f.f86108h.d(0);
        return true;
    }

    public boolean h(boolean z11, int i11) {
        boolean z12;
        e.b bVar;
        boolean z13 = false;
        e.b bVarW = this.f86049a.w(0);
        e.b bVarW2 = this.f86049a.w(1);
        int iB0 = this.f86049a.b0();
        int iC0 = this.f86049a.c0();
        if (z11 && (bVarW == (bVar = e.b.WRAP_CONTENT) || bVarW2 == bVar)) {
            Iterator<p> it = this.f86053e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f86106f == i11 && !next.m()) {
                    z11 = false;
                    break;
                }
            }
            if (i11 == 0) {
                if (z11 && bVarW == e.b.WRAP_CONTENT) {
                    this.f86049a.W0(e.b.FIXED);
                    w6.f fVar = this.f86049a;
                    fVar.r1(e(fVar, 0));
                    w6.f fVar2 = this.f86049a;
                    fVar2.f83083e.f86105e.d(fVar2.a0());
                }
            } else if (z11 && bVarW2 == e.b.WRAP_CONTENT) {
                this.f86049a.n1(e.b.FIXED);
                w6.f fVar3 = this.f86049a;
                fVar3.S0(e(fVar3, 1));
                w6.f fVar4 = this.f86049a;
                fVar4.f83085f.f86105e.d(fVar4.z());
            }
        }
        if (i11 == 0) {
            w6.f fVar5 = this.f86049a;
            e.b bVar2 = fVar5.f83078b0[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int iA0 = fVar5.a0() + iB0;
                this.f86049a.f83083e.f86109i.d(iA0);
                this.f86049a.f83083e.f86105e.d(iA0 - iB0);
                z12 = true;
            }
            z12 = false;
        } else {
            w6.f fVar6 = this.f86049a;
            e.b bVar3 = fVar6.f83078b0[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int iZ = fVar6.z() + iC0;
                this.f86049a.f83085f.f86109i.d(iZ);
                this.f86049a.f83085f.f86105e.d(iZ - iC0);
                z12 = true;
            }
            z12 = false;
        }
        m();
        for (p pVar : this.f86053e) {
            if (pVar.f86106f == i11 && (pVar.f86102b != this.f86049a || pVar.f86107g)) {
                pVar.e();
            }
        }
        Iterator<p> it2 = this.f86053e.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z13 = true;
                break;
            }
            p next2 = it2.next();
            if (next2.f86106f == i11 && (z12 || next2.f86102b != this.f86049a)) {
                if (!next2.f86108h.f86067j || !next2.f86109i.f86067j || (!(next2 instanceof c) && !next2.f86105e.f86067j)) {
                    break;
                }
            }
        }
        this.f86049a.W0(bVarW);
        this.f86049a.n1(bVarW2);
        return z13;
    }

    public void j() {
        this.f86050b = true;
    }

    public void k() {
        this.f86051c = true;
    }

    public void m() {
        g gVar;
        for (w6.e eVar : this.f86049a.V0) {
            if (!eVar.f83075a) {
                e.b[] bVarArr = eVar.f83078b0;
                boolean z11 = false;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i11 = eVar.f83119w;
                int i12 = eVar.f83121x;
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z12 = bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i11 == 1);
                if (bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i12 == 1)) {
                    z11 = true;
                }
                g gVar2 = eVar.f83083e.f86105e;
                boolean z13 = gVar2.f86067j;
                g gVar3 = eVar.f83085f.f86105e;
                boolean z14 = gVar3.f86067j;
                if (z13 && z14) {
                    e.b bVar4 = e.b.FIXED;
                    l(eVar, bVar4, gVar2.f86064g, bVar4, gVar3.f86064g);
                    eVar.f83075a = true;
                } else if (z13 && z11) {
                    l(eVar, e.b.FIXED, gVar2.f86064g, bVar3, gVar3.f86064g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        eVar.f83085f.f86105e.f86070m = eVar.z();
                    } else {
                        eVar.f83085f.f86105e.d(eVar.z());
                        eVar.f83075a = true;
                    }
                } else if (z14 && z12) {
                    l(eVar, bVar3, gVar2.f86064g, e.b.FIXED, gVar3.f86064g);
                    if (bVar == e.b.MATCH_CONSTRAINT) {
                        eVar.f83083e.f86105e.f86070m = eVar.a0();
                    } else {
                        eVar.f83083e.f86105e.d(eVar.a0());
                        eVar.f83075a = true;
                    }
                }
                if (eVar.f83075a && (gVar = eVar.f83085f.f86085l) != null) {
                    gVar.d(eVar.r());
                }
            }
        }
    }

    public void n(b.InterfaceC1273b interfaceC1273b) {
        this.f86055g = interfaceC1273b;
    }
}
