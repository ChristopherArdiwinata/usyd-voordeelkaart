package fy;

import com.adyen.threeds2.R;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f30781a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(gy.a aVar, int i11, int i12) {
        int[] iArr = new int[i12];
        int iJ = aVar.j() / i11;
        for (int i13 = 0; i13 < iJ; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 |= aVar.i((i13 * i11) + i15) ? 1 << ((i11 - i15) - 1) : 0;
            }
            iArr[i13] = i14;
        }
        return iArr;
    }

    private static void b(gy.b bVar, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13 += 2) {
            int i14 = i11 - i13;
            int i15 = i14;
            while (true) {
                int i16 = i11 + i13;
                if (i15 <= i16) {
                    bVar.j(i15, i14);
                    bVar.j(i15, i16);
                    bVar.j(i14, i15);
                    bVar.j(i16, i15);
                    i15++;
                }
            }
        }
        int i17 = i11 - i12;
        bVar.j(i17, i17);
        int i18 = i17 + 1;
        bVar.j(i18, i17);
        bVar.j(i17, i18);
        int i19 = i11 + i12;
        bVar.j(i19, i17);
        bVar.j(i19, i18);
        bVar.j(i19, i19 - 1);
    }

    private static void c(gy.b bVar, boolean z11, int i11, gy.a aVar) {
        int i12 = i11 / 2;
        int i13 = 0;
        if (z11) {
            while (i13 < 7) {
                int i14 = (i12 - 3) + i13;
                if (aVar.i(i13)) {
                    bVar.j(i14, i12 - 5);
                }
                if (aVar.i(i13 + 7)) {
                    bVar.j(i12 + 5, i14);
                }
                if (aVar.i(20 - i13)) {
                    bVar.j(i14, i12 + 5);
                }
                if (aVar.i(27 - i13)) {
                    bVar.j(i12 - 5, i14);
                }
                i13++;
            }
            return;
        }
        while (i13 < 10) {
            int i15 = (i12 - 5) + i13 + (i13 / 5);
            if (aVar.i(i13)) {
                bVar.j(i15, i12 - 7);
            }
            if (aVar.i(i13 + 10)) {
                bVar.j(i12 + 7, i15);
            }
            if (aVar.i(29 - i13)) {
                bVar.j(i15, i12 + 7);
            }
            if (aVar.i(39 - i13)) {
                bVar.j(i12 - 7, i15);
            }
            i13++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a d(byte[] bArr, int i11, int i12) {
        gy.a aVarH;
        boolean z11;
        int iAbs;
        int i13;
        int i14;
        int i15;
        int i16;
        gy.a aVarA = new d(bArr).a();
        int iJ = ((aVarA.j() * i11) / 100) + 11;
        int iJ2 = aVarA.j() + iJ;
        int i17 = 1;
        if (i12 == 0) {
            gy.a aVarH2 = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 <= 32) {
                boolean z12 = i18 <= 3 ? i17 : 0;
                int i21 = z12 != 0 ? i18 + 1 : i18;
                int i22 = i(i21, z12);
                if (iJ2 <= i22) {
                    int i23 = f30781a[i21];
                    if (i19 != i23) {
                        aVarH2 = h(aVarA, i23);
                    } else {
                        i23 = i19;
                    }
                    int i24 = i22 - (i22 % i23);
                    if ((z12 == 0 || aVarH2.j() <= (i23 << 6)) && aVarH2.j() + iJ <= i24) {
                        aVarH = aVarH2;
                        z11 = z12;
                        iAbs = i21;
                        i13 = i22;
                        i14 = i23;
                    } else {
                        i19 = i23;
                    }
                }
                i18++;
                i17 = i17;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        boolean z13 = i12 < 0;
        iAbs = Math.abs(i12);
        if (iAbs > (z13 ? 4 : 32)) {
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i12)));
        }
        i13 = i(iAbs, z13);
        i14 = f30781a[iAbs];
        int i25 = i13 - (i13 % i14);
        aVarH = h(aVarA, i14);
        z11 = z13;
        if (aVarH.j() + iJ > i25) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z13) {
            z11 = z13;
            if (aVarH.j() > (i14 << 6)) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
        }
        gy.a aVarE = e(aVarH, i13, i14);
        int iJ3 = aVarH.j() / i14;
        gy.a aVarF = f(z11, iAbs, iJ3);
        int i26 = (z11 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i26];
        int i27 = 2;
        if (z11) {
            for (int i28 = 0; i28 < i26; i28++) {
                iArr[i28] = i28;
            }
            i15 = i26;
        } else {
            int i29 = i26 / 2;
            i15 = i26 + 1 + (((i29 - 1) / 15) * 2);
            int i31 = i15 / 2;
            for (int i32 = 0; i32 < i29; i32++) {
                iArr[(i29 - i32) - i17] = (i31 - r14) - 1;
                iArr[i29 + i32] = (i32 / 15) + i32 + i31 + i17;
            }
        }
        gy.b bVar = new gy.b(i15);
        int i33 = 0;
        for (int i34 = 0; i34 < iAbs; i34++) {
            int i35 = ((iAbs - i34) << i27) + (z11 ? 9 : 12);
            for (int i36 = 0; i36 < i35; i36++) {
                int i37 = i36 << 1;
                int i38 = 0;
                while (i38 < i27) {
                    int i39 = i17;
                    if (aVarE.i(i33 + i37 + i38)) {
                        int i41 = i34 << 1;
                        i16 = i27;
                        bVar.j(iArr[i41 + i38], iArr[i41 + i36]);
                    } else {
                        i16 = i27;
                    }
                    if (aVarE.i((i35 << 1) + i33 + i37 + i38)) {
                        int i42 = i34 << 1;
                        bVar.j(iArr[i42 + i36], iArr[((i26 - 1) - i42) - i38]);
                    }
                    if (aVarE.i((i35 << 2) + i33 + i37 + i38)) {
                        int i43 = (i26 - 1) - (i34 << 1);
                        bVar.j(iArr[i43 - i38], iArr[i43 - i36]);
                    }
                    if (aVarE.i((i35 * 6) + i33 + i37 + i38)) {
                        int i44 = i34 << 1;
                        bVar.j(iArr[((i26 - 1) - i44) - i36], iArr[i44 + i38]);
                    }
                    i38++;
                    i17 = i39;
                    i27 = i16;
                }
            }
            i33 += i35 << 3;
        }
        c(bVar, z11, i15, aVarF);
        if (z11) {
            b(bVar, i15 / 2, 5);
        } else {
            int i45 = i15 / 2;
            b(bVar, i45, 7);
            int i46 = 0;
            int i47 = 0;
            while (i47 < (i26 / 2) - 1) {
                for (int i48 = i45 & 1; i48 < i15; i48 += 2) {
                    int i49 = i45 - i46;
                    bVar.j(i49, i48);
                    int i51 = i45 + i46;
                    bVar.j(i51, i48);
                    bVar.j(i48, i49);
                    bVar.j(i48, i51);
                }
                i47 += 15;
                i46 += 16;
            }
        }
        a aVar = new a();
        aVar.c(z11);
        aVar.f(i15);
        aVar.d(iAbs);
        aVar.b(iJ3);
        aVar.e(bVar);
        return aVar;
    }

    private static gy.a e(gy.a aVar, int i11, int i12) {
        int iJ = aVar.j() / i12;
        hy.c cVar = new hy.c(g(i12));
        int i13 = i11 / i12;
        int[] iArrA = a(aVar, i12, i13);
        cVar.b(iArrA, i13 - iJ);
        gy.a aVar2 = new gy.a();
        aVar2.c(0, i11 % i12);
        for (int i14 : iArrA) {
            aVar2.c(i14, i12);
        }
        return aVar2;
    }

    static gy.a f(boolean z11, int i11, int i12) {
        gy.a aVar = new gy.a();
        if (z11) {
            aVar.c(i11 - 1, 2);
            aVar.c(i12 - 1, 6);
            return e(aVar, 28, 4);
        }
        aVar.c(i11 - 1, 5);
        aVar.c(i12 - 1, 11);
        return e(aVar, 40, 4);
    }

    private static hy.a g(int i11) {
        if (i11 == 4) {
            return hy.a.f35737k;
        }
        if (i11 == 6) {
            return hy.a.f35736j;
        }
        if (i11 == 8) {
            return hy.a.f35740n;
        }
        if (i11 == 10) {
            return hy.a.f35735i;
        }
        if (i11 == 12) {
            return hy.a.f35734h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i11);
    }

    static gy.a h(gy.a aVar, int i11) {
        gy.a aVar2 = new gy.a();
        int iJ = aVar.j();
        int i12 = (1 << i11) - 2;
        int i13 = 0;
        while (i13 < iJ) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = i13 + i15;
                if (i16 >= iJ || aVar.i(i16)) {
                    i14 |= 1 << ((i11 - 1) - i15);
                }
            }
            int i17 = i14 & i12;
            if (i17 == i12) {
                aVar2.c(i17, i11);
            } else if (i17 == 0) {
                aVar2.c(i14 | 1, i11);
            } else {
                aVar2.c(i14, i11);
                i13 += i11;
            }
            i13--;
            i13 += i11;
        }
        return aVar2;
    }

    private static int i(int i11, boolean z11) {
        return ((z11 ? 88 : R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) + (i11 << 4)) * i11;
    }
}
