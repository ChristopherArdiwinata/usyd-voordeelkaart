package lo;

import java.math.BigDecimal;

/* JADX INFO: compiled from: JavaBigDecimalFromCharSequence.java */
/* JADX INFO: loaded from: classes.dex */
final class n extends e {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.math.BigDecimal e(java.lang.CharSequence r6, int r7, int r8, int r9, int r10, boolean r11, int r12) {
        /*
            r5 = this;
            int r0 = r10 - r8
            int r0 = r0 + (-1)
            int r1 = r10 - r9
            int r2 = r8 - r7
            r3 = 400(0x190, float:5.6E-43)
            r4 = 0
            if (r2 <= 0) goto L21
            if (r2 <= r3) goto L1b
            java.util.NavigableMap r2 = lo.j.c()
            lo.j.f(r2, r7, r8)
            java.math.BigInteger r7 = lo.b0.b(r6, r7, r8, r2)
            goto L24
        L1b:
            java.math.BigInteger r7 = lo.b0.b(r6, r7, r8, r4)
        L1f:
            r2 = r4
            goto L24
        L21:
            java.math.BigInteger r7 = java.math.BigInteger.ZERO
            goto L1f
        L24:
            if (r0 <= 0) goto L4f
            if (r1 <= r3) goto L36
            if (r2 != 0) goto L2e
            java.util.NavigableMap r2 = lo.j.c()
        L2e:
            lo.j.f(r2, r9, r10)
            java.math.BigInteger r6 = lo.b0.b(r6, r9, r10, r2)
            goto L3a
        L36:
            java.math.BigInteger r6 = lo.b0.b(r6, r9, r10, r4)
        L3a:
            int r8 = r7.signum()
            if (r8 != 0) goto L42
        L40:
            r7 = r6
            goto L4f
        L42:
            java.math.BigInteger r8 = lo.j.a(r2, r0)
            java.math.BigInteger r7 = lo.k.k(r7, r8)
            java.math.BigInteger r6 = r7.add(r6)
            goto L40
        L4f:
            java.math.BigDecimal r6 = new java.math.BigDecimal
            if (r11 == 0) goto L57
            java.math.BigInteger r7 = r7.negate()
        L57:
            int r8 = -r12
            r6.<init>(r7, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: lo.n.e(java.lang.CharSequence, int, int, int, int, boolean, int):java.math.BigDecimal");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.math.BigDecimal c(java.lang.CharSequence r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lo.n.c(java.lang.CharSequence, int, int):java.math.BigDecimal");
    }

    BigDecimal d(CharSequence charSequence, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z11;
        long j11;
        boolean z12;
        int i17;
        boolean z13;
        boolean z14;
        long j12;
        int i18 = i11;
        if (i12 > 1292782635) {
            throw new NumberFormatException("illegal syntax");
        }
        int i19 = i12 + i18;
        char cA = e.a(charSequence, i18, i19);
        boolean z15 = cA == '-';
        if ((z15 || cA == '+') && (cA = e.a(charSequence, (i18 = i18 + 1), i19)) == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        int i21 = i18;
        while (true) {
            i13 = i19 - 8;
            if (i21 >= i13 || !h.d(charSequence, i21)) {
                break;
            }
            i21 += 8;
        }
        while (i21 < i19 && charSequence.charAt(i21) == '0') {
            i21++;
        }
        int i22 = i21;
        while (i22 < i13 && h.c(charSequence, i22)) {
            i22 += 8;
        }
        while (i22 < i19) {
            cA = charSequence.charAt(i22);
            if (!h.b(cA)) {
                break;
            }
            i22++;
        }
        if (cA == '.') {
            int i23 = i22 + 1;
            while (i23 < i13 && h.d(charSequence, i23)) {
                i23 += 8;
            }
            while (i23 < i19 && charSequence.charAt(i23) == '0') {
                i23++;
            }
            int i24 = i23;
            while (i24 < i13 && h.c(charSequence, i24)) {
                i24 += 8;
            }
            while (i24 < i19) {
                cA = charSequence.charAt(i24);
                if (!h.b(cA)) {
                    break;
                }
                i24++;
            }
            i15 = i23;
            i14 = i22;
            i22 = i24;
        } else {
            i14 = -1;
            i15 = -1;
        }
        if (i14 < 0) {
            z11 = true;
            i16 = i22 - i21;
            i15 = i22;
            i14 = i15;
            j11 = 0;
        } else {
            i16 = i21 == i14 ? i22 - i15 : (i22 - i21) - 1;
            z11 = true;
            j11 = (i14 - i22) + 1;
        }
        if ((cA | ' ') == 101) {
            int i25 = i22 + 1;
            char cA2 = e.a(charSequence, i25, i19);
            boolean z16 = cA2 == '-' ? z11 : false;
            if (z16 || cA2 == '+') {
                i25 = i22 + 2;
                cA2 = e.a(charSequence, i25, i19);
            }
            boolean z17 = !h.b(cA2);
            long j13 = 0;
            while (true) {
                if (j13 < 2147483647L) {
                    z14 = z16;
                    z12 = z15;
                    j13 = ((j13 * 10) + ((long) cA2)) - 48;
                } else {
                    z14 = z16;
                    z12 = z15;
                }
                j12 = j13;
                i25++;
                cA2 = e.a(charSequence, i25, i19);
                if (!h.b(cA2)) {
                    break;
                }
                j13 = j12;
                z15 = z12;
                z16 = z14;
            }
            if (z14) {
                j12 = -j12;
            }
            j11 += j12;
            i17 = i22;
            z13 = z17;
            i22 = i25;
        } else {
            z12 = z15;
            i17 = i19;
            z13 = false;
        }
        if (z13 || i22 < i19) {
            throw new NumberFormatException("illegal syntax");
        }
        if (i17 - i18 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        if (j11 < -2147483648L || j11 > 2147483647L || i16 > 1292782621) {
            throw new NumberFormatException("value exceeds limits");
        }
        return e(charSequence, i21, i14, i15, i17, z12, (int) j11);
    }
}
