package w6;

import java.util.HashSet;
import w6.e;
import x6.b;

/* JADX INFO: compiled from: VirtualLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends j {
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f83193a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f83194b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f83195c1 = 0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f83196d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f83197e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f83198f1 = false;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f83199g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f83200h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected b.a f83201i1 = new b.a();

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    b.InterfaceC1273b f83202j1 = null;

    public void A1(boolean z11) {
        int i11 = this.f83194b1;
        if (i11 > 0 || this.f83195c1 > 0) {
            if (z11) {
                this.f83196d1 = this.f83195c1;
                this.f83197e1 = i11;
            } else {
                this.f83196d1 = i11;
                this.f83197e1 = this.f83195c1;
            }
        }
    }

    public void B1() {
        for (int i11 = 0; i11 < this.W0; i11++) {
            e eVar = this.V0[i11];
            if (eVar != null) {
                eVar.b1(true);
            }
        }
    }

    public boolean C1(HashSet<e> hashSet) {
        for (int i11 = 0; i11 < this.W0; i11++) {
            if (hashSet.contains(this.V0[i11])) {
                return true;
            }
        }
        return false;
    }

    public int D1() {
        return this.f83200h1;
    }

    public int E1() {
        return this.f83199g1;
    }

    public int F1() {
        return this.Y0;
    }

    public int G1() {
        return this.f83196d1;
    }

    public int H1() {
        return this.f83197e1;
    }

    public int I1() {
        return this.X0;
    }

    protected void K1(e eVar, e.b bVar, int i11, e.b bVar2, int i12) {
        while (this.f83202j1 == null && N() != null) {
            this.f83202j1 = ((f) N()).R1();
        }
        b.a aVar = this.f83201i1;
        aVar.f86037a = bVar;
        aVar.f86038b = bVar2;
        aVar.f86039c = i11;
        aVar.f86040d = i12;
        this.f83202j1.b(eVar, aVar);
        eVar.r1(this.f83201i1.f86041e);
        eVar.S0(this.f83201i1.f86042f);
        eVar.R0(this.f83201i1.f86044h);
        eVar.H0(this.f83201i1.f86043g);
    }

    protected boolean L1() {
        e eVar = this.f83080c0;
        b.InterfaceC1273b interfaceC1273bR1 = eVar != null ? ((f) eVar).R1() : null;
        if (interfaceC1273bR1 == null) {
            return false;
        }
        for (int i11 = 0; i11 < this.W0; i11++) {
            e eVar2 = this.V0[i11];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarW = eVar2.w(0);
                e.b bVarW2 = eVar2.w(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar || eVar2.f83119w == 1 || bVarW2 != bVar || eVar2.f83121x == 1) {
                    if (bVarW == bVar) {
                        bVarW = e.b.WRAP_CONTENT;
                    }
                    if (bVarW2 == bVar) {
                        bVarW2 = e.b.WRAP_CONTENT;
                    }
                    b.a aVar = this.f83201i1;
                    aVar.f86037a = bVarW;
                    aVar.f86038b = bVarW2;
                    aVar.f86039c = eVar2.a0();
                    this.f83201i1.f86040d = eVar2.z();
                    interfaceC1273bR1.b(eVar2, this.f83201i1);
                    eVar2.r1(this.f83201i1.f86041e);
                    eVar2.S0(this.f83201i1.f86042f);
                    eVar2.H0(this.f83201i1.f86043g);
                }
            }
        }
        return true;
    }

    public boolean M1() {
        return this.f83198f1;
    }

    protected void N1(boolean z11) {
        this.f83198f1 = z11;
    }

    public void O1(int i11, int i12) {
        this.f83199g1 = i11;
        this.f83200h1 = i12;
    }

    public void P1(int i11) {
        this.Z0 = i11;
        this.X0 = i11;
        this.f83193a1 = i11;
        this.Y0 = i11;
        this.f83194b1 = i11;
        this.f83195c1 = i11;
    }

    public void Q1(int i11) {
        this.Y0 = i11;
    }

    public void R1(int i11) {
        this.f83195c1 = i11;
    }

    public void S1(int i11) {
        this.Z0 = i11;
        this.f83196d1 = i11;
    }

    public void T1(int i11) {
        this.f83193a1 = i11;
        this.f83197e1 = i11;
    }

    public void U1(int i11) {
        this.f83194b1 = i11;
        this.f83196d1 = i11;
        this.f83197e1 = i11;
    }

    public void V1(int i11) {
        this.X0 = i11;
    }

    @Override // w6.j, w6.i
    public void a(f fVar) {
        B1();
    }

    public void J1(int i11, int i12, int i13, int i14) {
    }
}
