package x6;

import java.util.Iterator;
import x6.f;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: classes.dex */
class k extends p {
    k(w6.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f86108h.f86068k.add(fVar);
        fVar.f86069l.add(this.f86108h);
    }

    @Override // x6.p, x6.d
    public void a(d dVar) {
        w6.a aVar = (w6.a) this.f86102b;
        int iC1 = aVar.C1();
        Iterator<f> it = this.f86108h.f86069l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = it.next().f86064g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (iC1 == 0 || iC1 == 2) {
            this.f86108h.d(i12 + aVar.D1());
        } else {
            this.f86108h.d(i11 + aVar.D1());
        }
    }

    @Override // x6.p
    void d() {
        w6.e eVar = this.f86102b;
        if (eVar instanceof w6.a) {
            this.f86108h.f86059b = true;
            w6.a aVar = (w6.a) eVar;
            int iC1 = aVar.C1();
            boolean zB1 = aVar.B1();
            int i11 = 0;
            if (iC1 == 0) {
                this.f86108h.f86062e = f.a.LEFT;
                while (i11 < aVar.W0) {
                    w6.e eVar2 = aVar.V0[i11];
                    if (zB1 || eVar2.Z() != 8) {
                        f fVar = eVar2.f83083e.f86108h;
                        fVar.f86068k.add(this.f86108h);
                        this.f86108h.f86069l.add(fVar);
                    }
                    i11++;
                }
                q(this.f86102b.f83083e.f86108h);
                q(this.f86102b.f83083e.f86109i);
                return;
            }
            if (iC1 == 1) {
                this.f86108h.f86062e = f.a.RIGHT;
                while (i11 < aVar.W0) {
                    w6.e eVar3 = aVar.V0[i11];
                    if (zB1 || eVar3.Z() != 8) {
                        f fVar2 = eVar3.f83083e.f86109i;
                        fVar2.f86068k.add(this.f86108h);
                        this.f86108h.f86069l.add(fVar2);
                    }
                    i11++;
                }
                q(this.f86102b.f83083e.f86108h);
                q(this.f86102b.f83083e.f86109i);
                return;
            }
            if (iC1 == 2) {
                this.f86108h.f86062e = f.a.TOP;
                while (i11 < aVar.W0) {
                    w6.e eVar4 = aVar.V0[i11];
                    if (zB1 || eVar4.Z() != 8) {
                        f fVar3 = eVar4.f83085f.f86108h;
                        fVar3.f86068k.add(this.f86108h);
                        this.f86108h.f86069l.add(fVar3);
                    }
                    i11++;
                }
                q(this.f86102b.f83085f.f86108h);
                q(this.f86102b.f83085f.f86109i);
                return;
            }
            if (iC1 != 3) {
                return;
            }
            this.f86108h.f86062e = f.a.BOTTOM;
            while (i11 < aVar.W0) {
                w6.e eVar5 = aVar.V0[i11];
                if (zB1 || eVar5.Z() != 8) {
                    f fVar4 = eVar5.f83085f.f86109i;
                    fVar4.f86068k.add(this.f86108h);
                    this.f86108h.f86069l.add(fVar4);
                }
                i11++;
            }
            q(this.f86102b.f83085f.f86108h);
            q(this.f86102b.f83085f.f86109i);
        }
    }

    @Override // x6.p
    public void e() {
        w6.e eVar = this.f86102b;
        if (eVar instanceof w6.a) {
            int iC1 = ((w6.a) eVar).C1();
            if (iC1 == 0 || iC1 == 1) {
                this.f86102b.t1(this.f86108h.f86064g);
            } else {
                this.f86102b.u1(this.f86108h.f86064g);
            }
        }
    }

    @Override // x6.p
    void f() {
        this.f86103c = null;
        this.f86108h.c();
    }

    @Override // x6.p
    boolean m() {
        return false;
    }
}
