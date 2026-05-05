package w6;

import w6.d;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends m {
    @Override // w6.m
    public void J1(int i11, int i12, int i13, int i14) {
        int iG1 = G1() + H1();
        int iI1 = I1() + F1();
        if (this.W0 > 0) {
            iG1 += this.V0[0].a0();
            iI1 += this.V0[0].z();
        }
        int iMax = Math.max(L(), iG1);
        int iMax2 = Math.max(K(), iI1);
        if (i11 != 1073741824) {
            i12 = i11 == Integer.MIN_VALUE ? Math.min(iMax, i12) : i11 == 0 ? iMax : 0;
        }
        if (i13 != 1073741824) {
            i14 = i13 == Integer.MIN_VALUE ? Math.min(iMax2, i14) : i13 == 0 ? iMax2 : 0;
        }
        O1(i12, i14);
        r1(i12);
        S0(i14);
        N1(this.W0 > 0);
    }

    @Override // w6.e
    public void g(p6.d dVar, boolean z11) {
        super.g(dVar, z11);
        if (this.W0 > 0) {
            e eVar = this.V0[0];
            eVar.y0();
            d.a aVar = d.a.LEFT;
            eVar.j(aVar, this, aVar);
            d.a aVar2 = d.a.RIGHT;
            eVar.j(aVar2, this, aVar2);
            d.a aVar3 = d.a.TOP;
            eVar.j(aVar3, this, aVar3);
            d.a aVar4 = d.a.BOTTOM;
            eVar.j(aVar4, this, aVar4);
        }
    }
}
