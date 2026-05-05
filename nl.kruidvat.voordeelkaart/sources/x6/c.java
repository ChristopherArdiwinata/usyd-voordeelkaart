package x6;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<p> f86047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f86048l;

    public c(w6.e eVar, int i11) {
        super(eVar);
        this.f86047k = new ArrayList<>();
        this.f86106f = i11;
        q();
    }

    private void q() {
        w6.e eVar;
        w6.e eVar2 = this.f86102b;
        w6.e eVarO = eVar2.O(this.f86106f);
        while (true) {
            w6.e eVar3 = eVarO;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarO = eVar2.O(this.f86106f);
            }
        }
        this.f86102b = eVar;
        this.f86047k.add(eVar.Q(this.f86106f));
        w6.e eVarM = eVar.M(this.f86106f);
        while (eVarM != null) {
            this.f86047k.add(eVarM.Q(this.f86106f));
            eVarM = eVarM.M(this.f86106f);
        }
        for (p pVar : this.f86047k) {
            int i11 = this.f86106f;
            if (i11 == 0) {
                pVar.f86102b.f83079c = this;
            } else if (i11 == 1) {
                pVar.f86102b.f83081d = this;
            }
        }
        if (this.f86106f == 0 && ((w6.f) this.f86102b.N()).Y1() && this.f86047k.size() > 1) {
            ArrayList<p> arrayList = this.f86047k;
            this.f86102b = arrayList.get(arrayList.size() - 1).f86102b;
        }
        this.f86048l = this.f86106f == 0 ? this.f86102b.B() : this.f86102b.W();
    }

    private w6.e r() {
        for (int i11 = 0; i11 < this.f86047k.size(); i11++) {
            p pVar = this.f86047k.get(i11);
            if (pVar.f86102b.Z() != 8) {
                return pVar.f86102b;
            }
        }
        return null;
    }

    private w6.e s() {
        for (int size = this.f86047k.size() - 1; size >= 0; size--) {
            p pVar = this.f86047k.get(size);
            if (pVar.f86102b.Z() != 8) {
                return pVar.f86102b;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    @Override // x6.p, x6.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(x6.d r27) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.c.a(x6.d):void");
    }

    @Override // x6.p
    void d() {
        Iterator<p> it = this.f86047k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f86047k.size();
        if (size < 1) {
            return;
        }
        w6.e eVar = this.f86047k.get(0).f86102b;
        w6.e eVar2 = this.f86047k.get(size - 1).f86102b;
        if (this.f86106f == 0) {
            w6.d dVar = eVar.Q;
            w6.d dVar2 = eVar2.S;
            f fVarI = i(dVar, 0);
            int iF = dVar.f();
            w6.e eVarR = r();
            if (eVarR != null) {
                iF = eVarR.Q.f();
            }
            if (fVarI != null) {
                b(this.f86108h, fVarI, iF);
            }
            f fVarI2 = i(dVar2, 0);
            int iF2 = dVar2.f();
            w6.e eVarS = s();
            if (eVarS != null) {
                iF2 = eVarS.S.f();
            }
            if (fVarI2 != null) {
                b(this.f86109i, fVarI2, -iF2);
            }
        } else {
            w6.d dVar3 = eVar.R;
            w6.d dVar4 = eVar2.T;
            f fVarI3 = i(dVar3, 1);
            int iF3 = dVar3.f();
            w6.e eVarR2 = r();
            if (eVarR2 != null) {
                iF3 = eVarR2.R.f();
            }
            if (fVarI3 != null) {
                b(this.f86108h, fVarI3, iF3);
            }
            f fVarI4 = i(dVar4, 1);
            int iF4 = dVar4.f();
            w6.e eVarS2 = s();
            if (eVarS2 != null) {
                iF4 = eVarS2.T.f();
            }
            if (fVarI4 != null) {
                b(this.f86109i, fVarI4, -iF4);
            }
        }
        this.f86108h.f86058a = this;
        this.f86109i.f86058a = this;
    }

    @Override // x6.p
    public void e() {
        for (int i11 = 0; i11 < this.f86047k.size(); i11++) {
            this.f86047k.get(i11).e();
        }
    }

    @Override // x6.p
    void f() {
        this.f86103c = null;
        Iterator<p> it = this.f86047k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // x6.p
    public long j() {
        int size = this.f86047k.size();
        long j11 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            p pVar = this.f86047k.get(i11);
            j11 = j11 + ((long) pVar.f86108h.f86063f) + pVar.j() + ((long) pVar.f86109i.f86063f);
        }
        return j11;
    }

    @Override // x6.p
    boolean m() {
        int size = this.f86047k.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.f86047k.get(i11).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f86106f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f86047k) {
            sb2.append("<");
            sb2.append(pVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
