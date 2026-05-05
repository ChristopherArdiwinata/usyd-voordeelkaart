package w6;

import w6.e;

/* JADX INFO: compiled from: Optimizer.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f83192a = new boolean[3];

    static void a(f fVar, p6.d dVar, e eVar) {
        eVar.f83113t = -1;
        eVar.f83115u = -1;
        e.b bVar = fVar.f83078b0[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f83078b0[0] == e.b.MATCH_PARENT) {
            int i11 = eVar.Q.f83072g;
            int iA0 = fVar.a0() - eVar.S.f83072g;
            d dVar2 = eVar.Q;
            dVar2.f83074i = dVar.q(dVar2);
            d dVar3 = eVar.S;
            dVar3.f83074i = dVar.q(dVar3);
            dVar.f(eVar.Q.f83074i, i11);
            dVar.f(eVar.S.f83074i, iA0);
            eVar.f83113t = 2;
            eVar.V0(i11, iA0);
        }
        if (fVar.f83078b0[1] == bVar2 || eVar.f83078b0[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i12 = eVar.R.f83072g;
        int iZ = fVar.z() - eVar.T.f83072g;
        d dVar4 = eVar.R;
        dVar4.f83074i = dVar.q(dVar4);
        d dVar5 = eVar.T;
        dVar5.f83074i = dVar.q(dVar5);
        dVar.f(eVar.R.f83074i, i12);
        dVar.f(eVar.T.f83074i, iZ);
        if (eVar.f83102n0 > 0 || eVar.Z() == 8) {
            d dVar6 = eVar.U;
            dVar6.f83074i = dVar.q(dVar6);
            dVar.f(eVar.U.f83074i, eVar.f83102n0 + i12);
        }
        eVar.f83115u = 2;
        eVar.m1(i12, iZ);
    }

    public static final boolean b(int i11, int i12) {
        return (i11 & i12) == i12;
    }
}
