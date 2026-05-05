package w6;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import w6.e;
import x6.b;

/* JADX INFO: compiled from: ConstraintWidgetContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends n {
    x6.b W0;
    public x6.e X0;
    private int Y0;
    protected b.InterfaceC1273b Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f83128a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected p6.d f83129b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    int f83130c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    int f83131d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    int f83132e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    int f83133f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f83134g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f83135h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    c[] f83136i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    c[] f83137j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f83138k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f83139l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public boolean f83140m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f83141n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f83142o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f83143p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f83144q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f83145r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private boolean f83146s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    int f83147t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private WeakReference<d> f83148u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private WeakReference<d> f83149v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private WeakReference<d> f83150w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private WeakReference<d> f83151x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    HashSet<e> f83152y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public b.a f83153z1;

    public f() {
        this.W0 = new x6.b(this);
        this.X0 = new x6.e(this);
        this.Z0 = null;
        this.f83128a1 = false;
        this.f83129b1 = new p6.d();
        this.f83134g1 = 0;
        this.f83135h1 = 0;
        this.f83136i1 = new c[4];
        this.f83137j1 = new c[4];
        this.f83138k1 = false;
        this.f83139l1 = false;
        this.f83140m1 = false;
        this.f83141n1 = 0;
        this.f83142o1 = 0;
        this.f83143p1 = 257;
        this.f83144q1 = false;
        this.f83145r1 = false;
        this.f83146s1 = false;
        this.f83147t1 = 0;
        this.f83148u1 = null;
        this.f83149v1 = null;
        this.f83150w1 = null;
        this.f83151x1 = null;
        this.f83152y1 = new HashSet<>();
        this.f83153z1 = new b.a();
    }

    private void F1(e eVar) {
        int i11 = this.f83134g1 + 1;
        c[] cVarArr = this.f83137j1;
        if (i11 >= cVarArr.length) {
            this.f83137j1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f83137j1[this.f83134g1] = new c(eVar, 0, Y1());
        this.f83134g1++;
    }

    private void I1(d dVar, p6.i iVar) {
        this.f83129b1.h(iVar, this.f83129b1.q(dVar), 0, 5);
    }

    private void J1(d dVar, p6.i iVar) {
        this.f83129b1.h(this.f83129b1.q(dVar), iVar, 0, 5);
    }

    private void K1(e eVar) {
        int i11 = this.f83135h1 + 1;
        c[] cVarArr = this.f83136i1;
        if (i11 >= cVarArr.length) {
            this.f83136i1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f83136i1[this.f83135h1] = new c(eVar, 1, Y1());
        this.f83135h1++;
    }

    public static boolean b2(int i11, e eVar, b.InterfaceC1273b interfaceC1273b, b.a aVar, int i12) {
        int i13;
        int i14;
        if (interfaceC1273b == null) {
            return false;
        }
        if (eVar.Z() == 8 || (eVar instanceof h) || (eVar instanceof a)) {
            aVar.f86041e = 0;
            aVar.f86042f = 0;
            return false;
        }
        aVar.f86037a = eVar.C();
        aVar.f86038b = eVar.X();
        aVar.f86039c = eVar.a0();
        aVar.f86040d = eVar.z();
        aVar.f86045i = false;
        aVar.f86046j = i12;
        e.b bVar = aVar.f86037a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z11 = bVar == bVar2;
        boolean z12 = aVar.f86038b == bVar2;
        boolean z13 = z11 && eVar.f83086f0 > 0.0f;
        boolean z14 = z12 && eVar.f83086f0 > 0.0f;
        if (z11 && eVar.e0(0) && eVar.f83119w == 0 && !z13) {
            aVar.f86037a = e.b.WRAP_CONTENT;
            if (z12 && eVar.f83121x == 0) {
                aVar.f86037a = e.b.FIXED;
            }
            z11 = false;
        }
        if (z12 && eVar.e0(1) && eVar.f83121x == 0 && !z14) {
            aVar.f86038b = e.b.WRAP_CONTENT;
            if (z11 && eVar.f83119w == 0) {
                aVar.f86038b = e.b.FIXED;
            }
            z12 = false;
        }
        if (eVar.r0()) {
            aVar.f86037a = e.b.FIXED;
            z11 = false;
        }
        if (eVar.s0()) {
            aVar.f86038b = e.b.FIXED;
            z12 = false;
        }
        if (z13) {
            if (eVar.f83123y[0] == 4) {
                aVar.f86037a = e.b.FIXED;
            } else if (!z12) {
                e.b bVar3 = aVar.f86038b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i14 = aVar.f86040d;
                } else {
                    aVar.f86037a = e.b.WRAP_CONTENT;
                    interfaceC1273b.b(eVar, aVar);
                    i14 = aVar.f86042f;
                }
                aVar.f86037a = bVar4;
                aVar.f86039c = (int) (eVar.x() * i14);
            }
        }
        if (z14) {
            if (eVar.f83123y[1] == 4) {
                aVar.f86038b = e.b.FIXED;
            } else if (!z11) {
                e.b bVar5 = aVar.f86037a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i13 = aVar.f86039c;
                } else {
                    aVar.f86038b = e.b.WRAP_CONTENT;
                    interfaceC1273b.b(eVar, aVar);
                    i13 = aVar.f86041e;
                }
                aVar.f86038b = bVar6;
                if (eVar.y() == -1) {
                    aVar.f86040d = (int) (i13 / eVar.x());
                } else {
                    aVar.f86040d = (int) (eVar.x() * i13);
                }
            }
        }
        interfaceC1273b.b(eVar, aVar);
        eVar.r1(aVar.f86041e);
        eVar.S0(aVar.f86042f);
        eVar.R0(aVar.f86044h);
        eVar.H0(aVar.f86043g);
        aVar.f86046j = b.a.f86034k;
        return aVar.f86045i;
    }

    private void d2() {
        this.f83134g1 = 0;
        this.f83135h1 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0329 A[PHI: r13 r19
      0x0329: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
      0x0329: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0330  */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // w6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A1() {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w6.f.A1():void");
    }

    void D1(e eVar, int i11) {
        if (i11 == 0) {
            F1(eVar);
        } else if (i11 == 1) {
            K1(eVar);
        }
    }

    public boolean E1(p6.d dVar) {
        f fVar;
        p6.d dVar2;
        boolean zC2 = c2(64);
        g(dVar, zC2);
        int size = this.V0.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            e eVar = this.V0.get(i11);
            eVar.Z0(0, false);
            eVar.Z0(1, false);
            if (eVar instanceof a) {
                z11 = true;
            }
        }
        if (z11) {
            for (int i12 = 0; i12 < size; i12++) {
                e eVar2 = this.V0.get(i12);
                if (eVar2 instanceof a) {
                    ((a) eVar2).F1();
                }
            }
        }
        this.f83152y1.clear();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar3 = this.V0.get(i13);
            if (eVar3.f()) {
                if (eVar3 instanceof m) {
                    this.f83152y1.add(eVar3);
                } else {
                    eVar3.g(dVar, zC2);
                }
            }
        }
        while (this.f83152y1.size() > 0) {
            int size2 = this.f83152y1.size();
            Iterator<e> it = this.f83152y1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m mVar = (m) it.next();
                if (mVar.C1(this.f83152y1)) {
                    mVar.g(dVar, zC2);
                    this.f83152y1.remove(mVar);
                    break;
                }
            }
            if (size2 == this.f83152y1.size()) {
                Iterator<e> it2 = this.f83152y1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, zC2);
                }
                this.f83152y1.clear();
            }
        }
        if (p6.d.f61023s) {
            HashSet<e> hashSet = new HashSet<>();
            for (int i14 = 0; i14 < size; i14++) {
                e eVar4 = this.V0.get(i14);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            fVar = this;
            dVar2 = dVar;
            fVar.e(this, dVar2, hashSet, C() == e.b.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar5 : hashSet) {
                k.a(this, dVar2, eVar5);
                eVar5.g(dVar2, zC2);
            }
        } else {
            fVar = this;
            dVar2 = dVar;
            for (int i15 = 0; i15 < size; i15++) {
                e eVar6 = fVar.V0.get(i15);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.f83078b0;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar6.W0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.n1(e.b.FIXED);
                    }
                    eVar6.g(dVar2, zC2);
                    if (bVar == bVar3) {
                        eVar6.W0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.n1(bVar2);
                    }
                } else {
                    k.a(this, dVar2, eVar6);
                    if (!eVar6.f()) {
                        eVar6.g(dVar2, zC2);
                    }
                }
            }
        }
        if (fVar.f83134g1 > 0) {
            b.b(this, dVar2, null, 0);
        }
        if (fVar.f83135h1 > 0) {
            b.b(this, dVar2, null, 1);
        }
        return true;
    }

    public void G1(d dVar) {
        WeakReference<d> weakReference = this.f83151x1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f83151x1.get().e()) {
            this.f83151x1 = new WeakReference<>(dVar);
        }
    }

    public void H1(d dVar) {
        WeakReference<d> weakReference = this.f83149v1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f83149v1.get().e()) {
            this.f83149v1 = new WeakReference<>(dVar);
        }
    }

    void L1(d dVar) {
        WeakReference<d> weakReference = this.f83150w1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f83150w1.get().e()) {
            this.f83150w1 = new WeakReference<>(dVar);
        }
    }

    void M1(d dVar) {
        WeakReference<d> weakReference = this.f83148u1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f83148u1.get().e()) {
            this.f83148u1 = new WeakReference<>(dVar);
        }
    }

    public boolean N1(boolean z11) {
        return this.X0.f(z11);
    }

    public boolean O1(boolean z11) {
        return this.X0.g(z11);
    }

    public boolean P1(boolean z11, int i11) {
        return this.X0.h(z11, i11);
    }

    public void Q1(p6.e eVar) {
        this.f83129b1.v(eVar);
    }

    @Override // w6.e
    public void R(StringBuilder sb2) {
        sb2.append(this.f83103o + ":{\n");
        sb2.append("  actualWidth:" + this.f83082d0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f83084e0);
        sb2.append("\n");
        Iterator<e> it = z1().iterator();
        while (it.hasNext()) {
            it.next().R(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public b.InterfaceC1273b R1() {
        return this.Z0;
    }

    public int S1() {
        return this.f83143p1;
    }

    public p6.d T1() {
        return this.f83129b1;
    }

    public boolean U1() {
        return false;
    }

    public void V1() {
        this.X0.j();
    }

    public void W1() {
        this.X0.k();
    }

    public boolean X1() {
        return this.f83146s1;
    }

    public boolean Y1() {
        return this.f83128a1;
    }

    public boolean Z1() {
        return this.f83145r1;
    }

    public long a2(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this.f83130c1 = i18;
        this.f83131d1 = i19;
        return this.W0.d(this, i11, i18, i19, i12, i13, i14, i15, i16, i17);
    }

    public boolean c2(int i11) {
        return (this.f83143p1 & i11) == i11;
    }

    public void e2(b.InterfaceC1273b interfaceC1273b) {
        this.Z0 = interfaceC1273b;
        this.X0.n(interfaceC1273b);
    }

    public void f2(int i11) {
        this.f83143p1 = i11;
        p6.d.f61023s = c2(512);
    }

    public void g2(int i11) {
        this.Y0 = i11;
    }

    public void h2(boolean z11) {
        this.f83128a1 = z11;
    }

    public boolean i2(p6.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zC2 = c2(64);
        x1(dVar, zC2);
        int size = this.V0.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            e eVar = this.V0.get(i11);
            eVar.x1(dVar, zC2);
            if (eVar.g0()) {
                z11 = true;
            }
        }
        return z11;
    }

    public void j2() {
        this.W0.e(this);
    }

    @Override // w6.e
    public void w1(boolean z11, boolean z12) {
        super.w1(z11, z12);
        int size = this.V0.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.V0.get(i11).w1(z11, z12);
        }
    }

    @Override // w6.n, w6.e
    public void x0() {
        this.f83129b1.E();
        this.f83130c1 = 0;
        this.f83132e1 = 0;
        this.f83131d1 = 0;
        this.f83133f1 = 0;
        this.f83144q1 = false;
        super.x0();
    }

    public f(int i11, int i12) {
        super(i11, i12);
        this.W0 = new x6.b(this);
        this.X0 = new x6.e(this);
        this.Z0 = null;
        this.f83128a1 = false;
        this.f83129b1 = new p6.d();
        this.f83134g1 = 0;
        this.f83135h1 = 0;
        this.f83136i1 = new c[4];
        this.f83137j1 = new c[4];
        this.f83138k1 = false;
        this.f83139l1 = false;
        this.f83140m1 = false;
        this.f83141n1 = 0;
        this.f83142o1 = 0;
        this.f83143p1 = 257;
        this.f83144q1 = false;
        this.f83145r1 = false;
        this.f83146s1 = false;
        this.f83147t1 = 0;
        this.f83148u1 = null;
        this.f83149v1 = null;
        this.f83150w1 = null;
        this.f83151x1 = null;
        this.f83152y1 = new HashSet<>();
        this.f83153z1 = new b.a();
    }
}
