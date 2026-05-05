package ri0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static a a(b bVar, i iVar) {
        int iD = bVar.d();
        int i11 = 1;
        int i12 = 1 << iD;
        int iG = iVar.g();
        int i13 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, iG, i12);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iG, i12);
        for (int i14 = 0; i14 < i12; i14++) {
            iArr2[0][i14] = bVar.f(iVar.e(i14));
        }
        for (int i15 = 1; i15 < iG; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                iArr2[i15][i16] = bVar.h(iArr2[i15 - 1][i16], i16);
            }
        }
        for (int i17 = 0; i17 < iG; i17++) {
            for (int i18 = i13; i18 < i12; i18++) {
                int i19 = i13;
                while (i19 <= i17) {
                    int[] iArr3 = iArr[i17];
                    iArr3[i18] = bVar.a(iArr3[i18], bVar.h(iArr2[i19][i18], iVar.f((iG + i19) - i17)));
                    i19++;
                    i11 = i11;
                    i13 = i13;
                }
            }
        }
        int i21 = i11;
        int i22 = i13;
        int[] iArr4 = new int[2];
        iArr4[i21] = (i12 + 31) >>> 5;
        iArr4[i22] = iG * iD;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, iArr4);
        for (int i23 = i22; i23 < i12; i23++) {
            int i24 = i23 >>> 5;
            int i25 = i21 << (i23 & 31);
            for (int i26 = i22; i26 < iG; i26++) {
                int i27 = iArr[i26][i23];
                for (int i28 = i22; i28 < iD; i28++) {
                    if (((i27 >>> i28) & 1) != 0) {
                        int[] iArr6 = iArr5[(((i26 + 1) * iD) - i28) - 1];
                        iArr6[i24] = iArr6[i24] ^ i25;
                    }
                }
            }
        }
        return new a(i12, iArr5);
    }
}
