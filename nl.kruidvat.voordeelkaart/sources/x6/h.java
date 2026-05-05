package x6;

import java.util.ArrayList;
import java.util.Iterator;
import w6.d;
import w6.e;
import x6.b;

/* JADX INFO: compiled from: Direct.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.a f86071a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f86072b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f86073c = 0;

    private static boolean a(int i11, w6.e eVar) {
        e.b bVar;
        e.b bVar2;
        e.b bVarC = eVar.C();
        e.b bVarX = eVar.X();
        w6.f fVar = eVar.N() != null ? (w6.f) eVar.N() : null;
        if (fVar != null) {
            fVar.C();
            e.b bVar3 = e.b.FIXED;
        }
        if (fVar != null) {
            fVar.X();
            e.b bVar4 = e.b.FIXED;
        }
        e.b bVar5 = e.b.FIXED;
        boolean z11 = bVarC == bVar5 || eVar.r0() || bVarC == e.b.WRAP_CONTENT || (bVarC == (bVar2 = e.b.MATCH_CONSTRAINT) && eVar.f83119w == 0 && eVar.f83086f0 == 0.0f && eVar.e0(0)) || (bVarC == bVar2 && eVar.f83119w == 1 && eVar.h0(0, eVar.a0()));
        boolean z12 = bVarX == bVar5 || eVar.s0() || bVarX == e.b.WRAP_CONTENT || (bVarX == (bVar = e.b.MATCH_CONSTRAINT) && eVar.f83121x == 0 && eVar.f83086f0 == 0.0f && eVar.e0(1)) || (bVarX == bVar && eVar.f83121x == 1 && eVar.h0(1, eVar.z()));
        if (eVar.f83086f0 <= 0.0f || !(z11 || z12)) {
            return z11 && z12;
        }
        return true;
    }

    private static void b(int i11, w6.e eVar, b.InterfaceC1273b interfaceC1273b, boolean z11) {
        w6.d dVar;
        w6.d dVar2;
        boolean z12;
        w6.d dVar3;
        w6.d dVar4;
        if (eVar.k0()) {
            return;
        }
        boolean z13 = true;
        f86072b++;
        if (!(eVar instanceof w6.f) && eVar.q0()) {
            int i12 = i11 + 1;
            if (a(i12, eVar)) {
                w6.f.b2(i12, eVar, interfaceC1273b, new b.a(), b.a.f86034k);
            }
        }
        w6.d dVarQ = eVar.q(d.a.LEFT);
        w6.d dVarQ2 = eVar.q(d.a.RIGHT);
        int iE = dVarQ.e();
        int iE2 = dVarQ2.e();
        if (dVarQ.d() != null && dVarQ.n()) {
            Iterator<w6.d> it = dVarQ.d().iterator();
            while (it.hasNext()) {
                w6.d next = it.next();
                w6.e eVar2 = next.f83069d;
                int i13 = i11 + 1;
                boolean zA = a(i13, eVar2);
                if (eVar2.q0() && zA) {
                    z12 = z13;
                    w6.f.b2(i13, eVar2, interfaceC1273b, new b.a(), b.a.f86034k);
                } else {
                    z12 = z13;
                }
                boolean z14 = ((next == eVar2.Q && (dVar4 = eVar2.S.f83071f) != null && dVar4.n()) || (next == eVar2.S && (dVar3 = eVar2.Q.f83071f) != null && dVar3.n())) ? z12 : false;
                e.b bVarC = eVar2.C();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarC != bVar || zA) {
                    if (!eVar2.q0()) {
                        w6.d dVar5 = eVar2.Q;
                        if (next == dVar5 && eVar2.S.f83071f == null) {
                            int iF = dVar5.f() + iE;
                            eVar2.M0(iF, eVar2.a0() + iF);
                            b(i13, eVar2, interfaceC1273b, z11);
                        } else {
                            w6.d dVar6 = eVar2.S;
                            if (next == dVar6 && dVar5.f83071f == null) {
                                int iF2 = iE - dVar6.f();
                                eVar2.M0(iF2 - eVar2.a0(), iF2);
                                b(i13, eVar2, interfaceC1273b, z11);
                            } else if (z14 && !eVar2.m0()) {
                                d(i13, interfaceC1273b, eVar2, z11);
                            }
                        }
                    }
                } else if (eVar2.C() == bVar && eVar2.A >= 0 && eVar2.f83125z >= 0 && ((eVar2.Z() == 8 || (eVar2.f83119w == 0 && eVar2.x() == 0.0f)) && !eVar2.m0() && !eVar2.p0() && z14 && !eVar2.m0())) {
                    e(i13, eVar, interfaceC1273b, eVar2, z11);
                }
                z13 = z12;
            }
        }
        boolean z15 = z13;
        if (eVar instanceof w6.h) {
            return;
        }
        if (dVarQ2.d() != null && dVarQ2.n()) {
            Iterator<w6.d> it2 = dVarQ2.d().iterator();
            while (it2.hasNext()) {
                w6.d next2 = it2.next();
                w6.e eVar3 = next2.f83069d;
                int i14 = i11 + 1;
                boolean zA2 = a(i14, eVar3);
                if (eVar3.q0() && zA2) {
                    w6.f.b2(i14, eVar3, interfaceC1273b, new b.a(), b.a.f86034k);
                }
                boolean z16 = ((next2 == eVar3.Q && (dVar2 = eVar3.S.f83071f) != null && dVar2.n()) || (next2 == eVar3.S && (dVar = eVar3.Q.f83071f) != null && dVar.n())) ? z15 : false;
                e.b bVarC2 = eVar3.C();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVarC2 != bVar2 || zA2) {
                    if (!eVar3.q0()) {
                        w6.d dVar7 = eVar3.Q;
                        if (next2 == dVar7 && eVar3.S.f83071f == null) {
                            int iF3 = dVar7.f() + iE2;
                            eVar3.M0(iF3, eVar3.a0() + iF3);
                            b(i14, eVar3, interfaceC1273b, z11);
                        } else {
                            w6.d dVar8 = eVar3.S;
                            if (next2 == dVar8 && dVar7.f83071f == null) {
                                int iF4 = iE2 - dVar8.f();
                                eVar3.M0(iF4 - eVar3.a0(), iF4);
                                b(i14, eVar3, interfaceC1273b, z11);
                            } else if (z16 && !eVar3.m0()) {
                                d(i14, interfaceC1273b, eVar3, z11);
                            }
                        }
                    }
                } else if (eVar3.C() == bVar2 && eVar3.A >= 0 && eVar3.f83125z >= 0 && (eVar3.Z() == 8 || (eVar3.f83119w == 0 && eVar3.x() == 0.0f))) {
                    if (!eVar3.m0() && !eVar3.p0() && z16 && !eVar3.m0()) {
                        e(i14, eVar, interfaceC1273b, eVar3, z11);
                    }
                }
            }
        }
        eVar.u0();
    }

    private static void c(int i11, w6.a aVar, b.InterfaceC1273b interfaceC1273b, int i12, boolean z11) {
        if (aVar.A1()) {
            if (i12 == 0) {
                b(i11 + 1, aVar, interfaceC1273b, z11);
            } else {
                i(i11 + 1, aVar, interfaceC1273b);
            }
        }
    }

    private static void d(int i11, b.InterfaceC1273b interfaceC1273b, w6.e eVar, boolean z11) {
        float fA = eVar.A();
        int iE = eVar.Q.f83071f.e();
        int iE2 = eVar.S.f83071f.e();
        int iF = eVar.Q.f() + iE;
        int iF2 = iE2 - eVar.S.f();
        if (iE == iE2) {
            fA = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iA0 = eVar.a0();
        int i12 = (iE2 - iE) - iA0;
        if (iE > iE2) {
            i12 = (iE - iE2) - iA0;
        }
        int i13 = ((int) (i12 > 0 ? (fA * i12) + 0.5f : fA * i12)) + iE;
        int i14 = i13 + iA0;
        if (iE > iE2) {
            i14 = i13 - iA0;
        }
        eVar.M0(i13, i14);
        b(i11 + 1, eVar, interfaceC1273b, z11);
    }

    private static void e(int i11, w6.e eVar, b.InterfaceC1273b interfaceC1273b, w6.e eVar2, boolean z11) {
        float fA = eVar2.A();
        int iE = eVar2.Q.f83071f.e() + eVar2.Q.f();
        int iE2 = eVar2.S.f83071f.e() - eVar2.S.f();
        if (iE2 >= iE) {
            int iA0 = eVar2.a0();
            if (eVar2.Z() != 8) {
                int i12 = eVar2.f83119w;
                if (i12 == 2) {
                    iA0 = (int) (eVar2.A() * 0.5f * (eVar instanceof w6.f ? eVar.a0() : eVar.N().a0()));
                } else if (i12 == 0) {
                    iA0 = iE2 - iE;
                }
                iA0 = Math.max(eVar2.f83125z, iA0);
                int i13 = eVar2.A;
                if (i13 > 0) {
                    iA0 = Math.min(i13, iA0);
                }
            }
            int i14 = iE + ((int) ((fA * ((iE2 - iE) - iA0)) + 0.5f));
            eVar2.M0(i14, iA0 + i14);
            b(i11 + 1, eVar2, interfaceC1273b, z11);
        }
    }

    private static void f(int i11, b.InterfaceC1273b interfaceC1273b, w6.e eVar) {
        float fV = eVar.V();
        int iE = eVar.R.f83071f.e();
        int iE2 = eVar.T.f83071f.e();
        int iF = eVar.R.f() + iE;
        int iF2 = iE2 - eVar.T.f();
        if (iE == iE2) {
            fV = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iZ = eVar.z();
        int i12 = (iE2 - iE) - iZ;
        if (iE > iE2) {
            i12 = (iE - iE2) - iZ;
        }
        int i13 = (int) (i12 > 0 ? (fV * i12) + 0.5f : fV * i12);
        int i14 = iE + i13;
        int i15 = i14 + iZ;
        if (iE > iE2) {
            i14 = iE - i13;
            i15 = i14 - iZ;
        }
        eVar.P0(i14, i15);
        i(i11 + 1, eVar, interfaceC1273b);
    }

    private static void g(int i11, w6.e eVar, b.InterfaceC1273b interfaceC1273b, w6.e eVar2) {
        float fV = eVar2.V();
        int iE = eVar2.R.f83071f.e() + eVar2.R.f();
        int iE2 = eVar2.T.f83071f.e() - eVar2.T.f();
        if (iE2 >= iE) {
            int iZ = eVar2.z();
            if (eVar2.Z() != 8) {
                int i12 = eVar2.f83121x;
                if (i12 == 2) {
                    iZ = (int) (fV * 0.5f * (eVar instanceof w6.f ? eVar.z() : eVar.N().z()));
                } else if (i12 == 0) {
                    iZ = iE2 - iE;
                }
                iZ = Math.max(eVar2.C, iZ);
                int i13 = eVar2.D;
                if (i13 > 0) {
                    iZ = Math.min(i13, iZ);
                }
            }
            int i14 = iE + ((int) ((fV * ((iE2 - iE) - iZ)) + 0.5f));
            eVar2.P0(i14, iZ + i14);
            i(i11 + 1, eVar2, interfaceC1273b);
        }
    }

    public static void h(w6.f fVar, b.InterfaceC1273b interfaceC1273b) {
        e.b bVarC = fVar.C();
        e.b bVarX = fVar.X();
        f86072b = 0;
        f86073c = 0;
        fVar.A0();
        ArrayList<w6.e> arrayListZ1 = fVar.z1();
        int size = arrayListZ1.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayListZ1.get(i11).A0();
        }
        boolean zY1 = fVar.Y1();
        if (bVarC == e.b.FIXED) {
            fVar.M0(0, fVar.a0());
        } else {
            fVar.N0(0);
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < size; i12++) {
            w6.e eVar = arrayListZ1.get(i12);
            if (eVar instanceof w6.h) {
                w6.h hVar = (w6.h) eVar;
                if (hVar.z1() == 1) {
                    if (hVar.A1() != -1) {
                        hVar.D1(hVar.A1());
                    } else if (hVar.B1() != -1 && fVar.r0()) {
                        hVar.D1(fVar.a0() - hVar.B1());
                    } else if (fVar.r0()) {
                        hVar.D1((int) ((hVar.C1() * fVar.a0()) + 0.5f));
                    }
                    z11 = true;
                }
            } else if ((eVar instanceof w6.a) && ((w6.a) eVar).E1() == 0) {
                z12 = true;
            }
        }
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                w6.e eVar2 = arrayListZ1.get(i13);
                if (eVar2 instanceof w6.h) {
                    w6.h hVar2 = (w6.h) eVar2;
                    if (hVar2.z1() == 1) {
                        b(0, hVar2, interfaceC1273b, zY1);
                    }
                }
            }
        }
        b(0, fVar, interfaceC1273b, zY1);
        if (z12) {
            for (int i14 = 0; i14 < size; i14++) {
                w6.e eVar3 = arrayListZ1.get(i14);
                if (eVar3 instanceof w6.a) {
                    w6.a aVar = (w6.a) eVar3;
                    if (aVar.E1() == 0) {
                        c(0, aVar, interfaceC1273b, 0, zY1);
                    }
                }
            }
        }
        if (bVarX == e.b.FIXED) {
            fVar.P0(0, fVar.z());
        } else {
            fVar.O0(0);
        }
        boolean z13 = false;
        boolean z14 = false;
        for (int i15 = 0; i15 < size; i15++) {
            w6.e eVar4 = arrayListZ1.get(i15);
            if (eVar4 instanceof w6.h) {
                w6.h hVar3 = (w6.h) eVar4;
                if (hVar3.z1() == 0) {
                    if (hVar3.A1() != -1) {
                        hVar3.D1(hVar3.A1());
                    } else if (hVar3.B1() != -1 && fVar.s0()) {
                        hVar3.D1(fVar.z() - hVar3.B1());
                    } else if (fVar.s0()) {
                        hVar3.D1((int) ((hVar3.C1() * fVar.z()) + 0.5f));
                    }
                    z13 = true;
                }
            } else if ((eVar4 instanceof w6.a) && ((w6.a) eVar4).E1() == 1) {
                z14 = true;
            }
        }
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                w6.e eVar5 = arrayListZ1.get(i16);
                if (eVar5 instanceof w6.h) {
                    w6.h hVar4 = (w6.h) eVar5;
                    if (hVar4.z1() == 0) {
                        i(1, hVar4, interfaceC1273b);
                    }
                }
            }
        }
        i(0, fVar, interfaceC1273b);
        if (z14) {
            for (int i17 = 0; i17 < size; i17++) {
                w6.e eVar6 = arrayListZ1.get(i17);
                if (eVar6 instanceof w6.a) {
                    w6.a aVar2 = (w6.a) eVar6;
                    if (aVar2.E1() == 1) {
                        c(0, aVar2, interfaceC1273b, 1, zY1);
                    }
                }
            }
        }
        for (int i18 = 0; i18 < size; i18++) {
            w6.e eVar7 = arrayListZ1.get(i18);
            if (eVar7.q0() && a(0, eVar7)) {
                w6.f.b2(0, eVar7, interfaceC1273b, f86071a, b.a.f86034k);
                if (!(eVar7 instanceof w6.h)) {
                    b(0, eVar7, interfaceC1273b, zY1);
                    i(0, eVar7, interfaceC1273b);
                } else if (((w6.h) eVar7).z1() == 0) {
                    i(0, eVar7, interfaceC1273b);
                } else {
                    b(0, eVar7, interfaceC1273b, zY1);
                }
            }
        }
    }

    private static void i(int i11, w6.e eVar, b.InterfaceC1273b interfaceC1273b) {
        w6.d dVar;
        w6.d dVar2;
        w6.d dVar3;
        w6.d dVar4;
        if (eVar.t0()) {
            return;
        }
        boolean z11 = true;
        f86073c++;
        if (!(eVar instanceof w6.f) && eVar.q0()) {
            int i12 = i11 + 1;
            if (a(i12, eVar)) {
                w6.f.b2(i12, eVar, interfaceC1273b, new b.a(), b.a.f86034k);
            }
        }
        w6.d dVarQ = eVar.q(d.a.TOP);
        w6.d dVarQ2 = eVar.q(d.a.BOTTOM);
        int iE = dVarQ.e();
        int iE2 = dVarQ2.e();
        if (dVarQ.d() != null && dVarQ.n()) {
            Iterator<w6.d> it = dVarQ.d().iterator();
            while (it.hasNext()) {
                w6.d next = it.next();
                w6.e eVar2 = next.f83069d;
                int i13 = i11 + 1;
                boolean zA = a(i13, eVar2);
                if (eVar2.q0() && zA) {
                    w6.f.b2(i13, eVar2, interfaceC1273b, new b.a(), b.a.f86034k);
                }
                boolean z12 = ((next == eVar2.R && (dVar4 = eVar2.T.f83071f) != null && dVar4.n()) || (next == eVar2.T && (dVar3 = eVar2.R.f83071f) != null && dVar3.n())) ? z11 : false;
                e.b bVarX = eVar2.X();
                boolean z13 = z11;
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarX != bVar || zA) {
                    if (!eVar2.q0()) {
                        w6.d dVar5 = eVar2.R;
                        if (next == dVar5 && eVar2.T.f83071f == null) {
                            int iF = dVar5.f() + iE;
                            eVar2.P0(iF, eVar2.z() + iF);
                            i(i13, eVar2, interfaceC1273b);
                        } else {
                            w6.d dVar6 = eVar2.T;
                            if (next == dVar6 && dVar5.f83071f == null) {
                                int iF2 = iE - dVar6.f();
                                eVar2.P0(iF2 - eVar2.z(), iF2);
                                i(i13, eVar2, interfaceC1273b);
                            } else if (z12 && !eVar2.o0()) {
                                f(i13, interfaceC1273b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.X() == bVar && eVar2.D >= 0 && eVar2.C >= 0 && ((eVar2.Z() == 8 || (eVar2.f83121x == 0 && eVar2.x() == 0.0f)) && !eVar2.o0() && !eVar2.p0() && z12 && !eVar2.o0())) {
                    g(i13, eVar, interfaceC1273b, eVar2);
                }
                z11 = z13;
            }
        }
        boolean z14 = z11;
        if (eVar instanceof w6.h) {
            return;
        }
        if (dVarQ2.d() != null && dVarQ2.n()) {
            Iterator<w6.d> it2 = dVarQ2.d().iterator();
            while (it2.hasNext()) {
                w6.d next2 = it2.next();
                w6.e eVar3 = next2.f83069d;
                int i14 = i11 + 1;
                boolean zA2 = a(i14, eVar3);
                if (eVar3.q0() && zA2) {
                    w6.f.b2(i14, eVar3, interfaceC1273b, new b.a(), b.a.f86034k);
                }
                boolean z15 = ((next2 == eVar3.R && (dVar2 = eVar3.T.f83071f) != null && dVar2.n()) || (next2 == eVar3.T && (dVar = eVar3.R.f83071f) != null && dVar.n())) ? z14 : false;
                e.b bVarX2 = eVar3.X();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVarX2 != bVar2 || zA2) {
                    if (!eVar3.q0()) {
                        w6.d dVar7 = eVar3.R;
                        if (next2 == dVar7 && eVar3.T.f83071f == null) {
                            int iF3 = dVar7.f() + iE2;
                            eVar3.P0(iF3, eVar3.z() + iF3);
                            i(i14, eVar3, interfaceC1273b);
                        } else {
                            w6.d dVar8 = eVar3.T;
                            if (next2 == dVar8 && dVar7.f83071f == null) {
                                int iF4 = iE2 - dVar8.f();
                                eVar3.P0(iF4 - eVar3.z(), iF4);
                                i(i14, eVar3, interfaceC1273b);
                            } else if (z15 && !eVar3.o0()) {
                                f(i14, interfaceC1273b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.X() == bVar2 && eVar3.D >= 0 && eVar3.C >= 0 && (eVar3.Z() == 8 || (eVar3.f83121x == 0 && eVar3.x() == 0.0f))) {
                    if (!eVar3.o0() && !eVar3.p0() && z15 && !eVar3.o0()) {
                        g(i14, eVar, interfaceC1273b, eVar3);
                    }
                }
            }
        }
        w6.d dVarQ3 = eVar.q(d.a.BASELINE);
        if (dVarQ3.d() != null && dVarQ3.n()) {
            int iE3 = dVarQ3.e();
            for (w6.d dVar9 : dVarQ3.d()) {
                w6.e eVar4 = dVar9.f83069d;
                int i15 = i11 + 1;
                boolean zA3 = a(i15, eVar4);
                if (eVar4.q0() && zA3) {
                    w6.f.b2(i15, eVar4, interfaceC1273b, new b.a(), b.a.f86034k);
                }
                if (eVar4.X() != e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.q0() && dVar9 == eVar4.U) {
                        eVar4.L0(dVar9.f() + iE3);
                        i(i15, eVar4, interfaceC1273b);
                    }
                }
            }
        }
        eVar.v0();
    }
}
