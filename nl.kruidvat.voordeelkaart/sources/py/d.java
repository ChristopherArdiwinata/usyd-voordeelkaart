package py;

/* JADX INFO: compiled from: MaskUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {
    static int a(b bVar) {
        return b(bVar, true) + b(bVar, false);
    }

    private static int b(b bVar, boolean z11) {
        int iD = z11 ? bVar.d() : bVar.e();
        int iE = z11 ? bVar.e() : bVar.d();
        byte[][] bArrC = bVar.c();
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            byte b11 = -1;
            int i13 = 0;
            for (int i14 = 0; i14 < iE; i14++) {
                byte b12 = z11 ? bArrC[i12][i14] : bArrC[i14][i12];
                if (b12 == b11) {
                    i13++;
                } else {
                    if (i13 >= 5) {
                        i11 += i13 - 2;
                    }
                    i13 = 1;
                    b11 = b12;
                }
            }
            if (i13 >= 5) {
                i11 += i13 - 2;
            }
        }
        return i11;
    }

    static int c(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i11 = 0;
        for (int i12 = 0; i12 < iD - 1; i12++) {
            int i13 = 0;
            while (i13 < iE - 1) {
                byte[] bArr = bArrC[i12];
                byte b11 = bArr[i13];
                int i14 = i13 + 1;
                if (b11 == bArr[i14]) {
                    byte[] bArr2 = bArrC[i12 + 1];
                    if (b11 == bArr2[i13] && b11 == bArr2[i14]) {
                        i11++;
                    }
                }
                i13 = i14;
            }
        }
        return i11 * 3;
    }

    static int d(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            for (int i13 = 0; i13 < iE; i13++) {
                byte[] bArr = bArrC[i12];
                int i14 = i13 + 6;
                if (i14 < iE && bArr[i13] == 1 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 1 && bArr[i13 + 3] == 1 && bArr[i13 + 4] == 1 && bArr[i13 + 5] == 0 && bArr[i14] == 1 && (g(bArr, i13 - 4, i13) || g(bArr, i13 + 7, i13 + 11))) {
                    i11++;
                }
                int i15 = i12 + 6;
                if (i15 < iD && bArrC[i12][i13] == 1 && bArrC[i12 + 1][i13] == 0 && bArrC[i12 + 2][i13] == 1 && bArrC[i12 + 3][i13] == 1 && bArrC[i12 + 4][i13] == 1 && bArrC[i12 + 5][i13] == 0 && bArrC[i15][i13] == 1 && (h(bArrC, i13, i12 - 4, i12) || h(bArrC, i13, i12 + 7, i12 + 11))) {
                    i11++;
                }
            }
        }
        return i11 * 40;
    }

    static int e(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            byte[] bArr = bArrC[i12];
            for (int i13 = 0; i13 < iE; i13++) {
                if (bArr[i13] == 1) {
                    i11++;
                }
            }
        }
        int iD2 = bVar.d() * bVar.e();
        return ((Math.abs((i11 << 1) - iD2) * 10) / iD2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static boolean f(int r1, int r2, int r3) {
        /*
            r0 = 1
            switch(r1) {
                case 0: goto L34;
                case 1: goto L35;
                case 2: goto L3c;
                case 3: goto L38;
                case 4: goto L30;
                case 5: goto L29;
                case 6: goto L22;
                case 7: goto L18;
                default: goto L4;
            }
        L4:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid mask pattern: "
            r3.<init>(r0)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L18:
            int r1 = r3 * r2
            int r1 = r1 % 3
            int r3 = r3 + r2
            r2 = r3 & 1
            int r1 = r1 + r2
        L20:
            r1 = r1 & r0
            goto L3e
        L22:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L20
        L29:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L3e
        L30:
            int r3 = r3 / 2
            int r2 = r2 / 3
        L34:
            int r3 = r3 + r2
        L35:
            r1 = r3 & 1
            goto L3e
        L38:
            int r3 = r3 + r2
            int r1 = r3 % 3
            goto L3e
        L3c:
            int r1 = r2 % 3
        L3e:
            if (r1 != 0) goto L41
            return r0
        L41:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: py.d.f(int, int, int):boolean");
    }

    private static boolean g(byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, bArr.length);
        for (int iMax = Math.max(i11, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean h(byte[][] bArr, int i11, int i12, int i13) {
        int iMin = Math.min(i13, bArr.length);
        for (int iMax = Math.max(i12, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i11] == 1) {
                return false;
            }
        }
        return true;
    }
}
