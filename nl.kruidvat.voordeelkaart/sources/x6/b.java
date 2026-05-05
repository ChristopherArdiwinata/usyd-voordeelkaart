package x6;

import java.util.ArrayList;
import w6.d;
import w6.e;

/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<w6.e> f86031a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f86032b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w6.f f86033c;

    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f86034k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f86035l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f86036m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e.b f86037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e.b f86038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f86040d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f86041e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f86042f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f86043g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f86044h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f86045i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f86046j;
    }

    /* JADX INFO: renamed from: x6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface InterfaceC1273b {
        void a();

        void b(w6.e eVar, a aVar);
    }

    public b(w6.f fVar) {
        this.f86033c = fVar;
    }

    private boolean a(InterfaceC1273b interfaceC1273b, w6.e eVar, int i11) {
        this.f86032b.f86037a = eVar.C();
        this.f86032b.f86038b = eVar.X();
        this.f86032b.f86039c = eVar.a0();
        this.f86032b.f86040d = eVar.z();
        a aVar = this.f86032b;
        aVar.f86045i = false;
        aVar.f86046j = i11;
        e.b bVar = aVar.f86037a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z11 = bVar == bVar2;
        boolean z12 = aVar.f86038b == bVar2;
        boolean z13 = z11 && eVar.f83086f0 > 0.0f;
        boolean z14 = z12 && eVar.f83086f0 > 0.0f;
        if (z13 && eVar.f83123y[0] == 4) {
            aVar.f86037a = e.b.FIXED;
        }
        if (z14 && eVar.f83123y[1] == 4) {
            aVar.f86038b = e.b.FIXED;
        }
        interfaceC1273b.b(eVar, aVar);
        eVar.r1(this.f86032b.f86041e);
        eVar.S0(this.f86032b.f86042f);
        eVar.R0(this.f86032b.f86044h);
        eVar.H0(this.f86032b.f86043g);
        a aVar2 = this.f86032b;
        aVar2.f86046j = a.f86034k;
        return aVar2.f86045i;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0097 A[PHI: r10
      0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(w6.f r13) {
        /*
            r12 = this;
            java.util.ArrayList<w6.e> r0 = r13.V0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.c2(r1)
            x6.b$b r2 = r13.R1()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList<w6.e> r5 = r13.V0
            java.lang.Object r5 = r5.get(r4)
            w6.e r5 = (w6.e) r5
            boolean r6 = r5 instanceof w6.h
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof w6.a
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.p0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            x6.l r6 = r5.f83083e
            if (r6 == 0) goto L47
            x6.n r7 = r5.f83085f
            if (r7 == 0) goto L47
            x6.g r6 = r6.f86105e
            boolean r6 = r6.f86067j
            if (r6 == 0) goto L47
            x6.g r6 = r7.f86105e
            boolean r6 = r6.f86067j
            if (r6 == 0) goto L47
            goto La0
        L47:
            w6.e$b r6 = r5.w(r3)
            r7 = 1
            w6.e$b r8 = r5.w(r7)
            w6.e$b r9 = w6.e.b.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.f83119w
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.f83121x
            if (r10 == r7) goto L60
            r10 = r7
            goto L61
        L60:
            r10 = r3
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.c2(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof w6.m
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.f83119w
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.m0()
            if (r11 != 0) goto L7c
            r10 = r7
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.f83121x
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.m0()
            if (r11 != 0) goto L8b
            r10 = r7
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.f83086f0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = x6.b.a.f86034k
            r12.a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.b.b(w6.f):void");
    }

    private void c(w6.f fVar, String str, int i11, int i12, int i13) {
        fVar.getClass();
        int iL = fVar.L();
        int iK = fVar.K();
        fVar.h1(0);
        fVar.g1(0);
        fVar.r1(i12);
        fVar.S0(i13);
        fVar.h1(iL);
        fVar.g1(iK);
        this.f86033c.g2(i11);
        this.f86033c.A1();
    }

    public long d(w6.f fVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        boolean zP1;
        int i21;
        int i22;
        int i23;
        boolean z11;
        int i24;
        int i25;
        boolean z12;
        b bVar = this;
        InterfaceC1273b interfaceC1273bR1 = fVar.R1();
        int size = fVar.V0.size();
        int iA0 = fVar.a0();
        int iZ = fVar.z();
        boolean zB = w6.k.b(i11, 128);
        boolean z13 = zB || w6.k.b(i11, 64);
        if (z13) {
            for (int i26 = 0; i26 < size; i26++) {
                w6.e eVar = fVar.V0.get(i26);
                e.b bVarC = eVar.C();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                boolean z14 = (bVarC == bVar2) && (eVar.X() == bVar2) && eVar.x() > 0.0f;
                if ((eVar.m0() && z14) || ((eVar.o0() && z14) || (eVar instanceof w6.m) || eVar.m0() || eVar.o0())) {
                    z13 = false;
                    break;
                }
            }
        }
        if (z13) {
            boolean z15 = p6.d.f61023s;
        }
        boolean z16 = z13 & ((i14 == 1073741824 && i16 == 1073741824) || zB);
        int i27 = 2;
        if (z16) {
            int iMin = Math.min(fVar.J(), i15);
            int iMin2 = Math.min(fVar.I(), i17);
            if (i14 == 1073741824 && fVar.a0() != iMin) {
                fVar.r1(iMin);
                fVar.V1();
            }
            if (i16 == 1073741824 && fVar.z() != iMin2) {
                fVar.S0(iMin2);
                fVar.V1();
            }
            if (i14 == 1073741824 && i16 == 1073741824) {
                zP1 = fVar.N1(zB);
                i21 = 2;
            } else {
                boolean zO1 = fVar.O1(zB);
                if (i14 == 1073741824) {
                    zO1 &= fVar.P1(zB, 0);
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                if (i16 == 1073741824) {
                    zP1 = fVar.P1(zB, 1) & zO1;
                    i21++;
                } else {
                    zP1 = zO1;
                }
            }
            if (zP1) {
                fVar.w1(i14 == 1073741824, i16 == 1073741824);
            }
        } else {
            zP1 = false;
            i21 = 0;
        }
        if (zP1 && i21 == 2) {
            return 0L;
        }
        int iS1 = fVar.S1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f86031a.size();
        if (size > 0) {
            bVar.c(fVar, "First pass", 0, iA0, iZ);
            i22 = iA0;
            i23 = iZ;
        } else {
            i22 = iA0;
            i23 = iZ;
        }
        if (size2 > 0) {
            e.b bVarC2 = fVar.C();
            e.b bVar3 = e.b.WRAP_CONTENT;
            boolean z17 = bVarC2 == bVar3;
            boolean z18 = fVar.X() == bVar3;
            int iMax = Math.max(fVar.a0(), bVar.f86033c.L());
            int iMax2 = Math.max(fVar.z(), bVar.f86033c.K());
            int i28 = 0;
            boolean zM1 = false;
            while (i28 < size2) {
                w6.e eVar2 = bVar.f86031a.get(i28);
                if (eVar2 instanceof w6.m) {
                    int iA02 = eVar2.a0();
                    int iZ2 = eVar2.z();
                    i25 = i22;
                    boolean zA = bVar.a(interfaceC1273bR1, eVar2, a.f86035l) | zM1;
                    int iA03 = eVar2.a0();
                    int iZ3 = eVar2.z();
                    if (iA03 != iA02) {
                        eVar2.r1(iA03);
                        if (z17 && eVar2.P() > iMax) {
                            iMax = Math.max(iMax, eVar2.P() + eVar2.q(d.a.RIGHT).f());
                        }
                        z12 = true;
                    } else {
                        z12 = zA;
                    }
                    if (iZ3 != iZ2) {
                        eVar2.S0(iZ3);
                        if (z18 && eVar2.t() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.t() + eVar2.q(d.a.BOTTOM).f());
                        }
                        z12 = true;
                    }
                    zM1 = z12 | ((w6.m) eVar2).M1();
                } else {
                    i25 = i22;
                }
                i28++;
                i22 = i25;
                i27 = 2;
            }
            int i29 = i22;
            int i31 = i27;
            int i32 = 0;
            while (i32 < i31) {
                int i33 = 0;
                while (i33 < size2) {
                    w6.e eVar3 = bVar.f86031a.get(i33);
                    if (((eVar3 instanceof w6.i) && !(eVar3 instanceof w6.m)) || (eVar3 instanceof w6.h) || eVar3.Z() == 8 || ((z16 && eVar3.f83083e.f86105e.f86067j && eVar3.f83085f.f86105e.f86067j) || (eVar3 instanceof w6.m))) {
                        z11 = z16;
                        i24 = size2;
                    } else {
                        int iA04 = eVar3.a0();
                        int iZ4 = eVar3.z();
                        z11 = z16;
                        int iR = eVar3.r();
                        int i34 = a.f86035l;
                        i24 = size2;
                        if (i32 == 1) {
                            i34 = a.f86036m;
                        }
                        boolean zA2 = bVar.a(interfaceC1273bR1, eVar3, i34) | zM1;
                        int iA05 = eVar3.a0();
                        int iZ5 = eVar3.z();
                        if (iA05 != iA04) {
                            eVar3.r1(iA05);
                            if (z17 && eVar3.P() > iMax) {
                                iMax = Math.max(iMax, eVar3.P() + eVar3.q(d.a.RIGHT).f());
                            }
                            zA2 = true;
                        }
                        if (iZ5 != iZ4) {
                            eVar3.S0(iZ5);
                            if (z18 && eVar3.t() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.t() + eVar3.q(d.a.BOTTOM).f());
                            }
                            zA2 = true;
                        }
                        zM1 = (!eVar3.d0() || iR == eVar3.r()) ? zA2 : true;
                    }
                    i33++;
                    bVar = this;
                    size2 = i24;
                    z16 = z11;
                }
                boolean z19 = z16;
                int i35 = size2;
                if (!zM1) {
                    break;
                }
                i32++;
                c(fVar, "intermediate pass", i32, i29, i23);
                bVar = this;
                size2 = i35;
                z16 = z19;
                i31 = 2;
                zM1 = false;
            }
        }
        fVar.f2(iS1);
        return 0L;
    }

    public void e(w6.f fVar) {
        this.f86031a.clear();
        int size = fVar.V0.size();
        for (int i11 = 0; i11 < size; i11++) {
            w6.e eVar = fVar.V0.get(i11);
            e.b bVarC = eVar.C();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (bVarC == bVar || eVar.X() == bVar) {
                this.f86031a.add(eVar);
            }
        }
        fVar.V1();
    }
}
