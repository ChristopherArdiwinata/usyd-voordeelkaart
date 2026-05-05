package lo;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: compiled from: AbstractJavaFloatingPointBitsFromCharSequence.java */
/* JADX INFO: loaded from: classes.dex */
abstract class d extends a {
    d() {
    }

    private long e(CharSequence charSequence, int i11, int i12, int i13, boolean z11, boolean z12) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j11;
        boolean z13;
        int i19;
        d dVar;
        int i21;
        boolean z14;
        int i22;
        int i23 = -1;
        int i24 = i11;
        long j12 = 0;
        char cCharAt = 0;
        boolean z15 = false;
        while (true) {
            if (i24 >= i13) {
                break;
            }
            cCharAt = charSequence.charAt(i24);
            if (!h.b(cCharAt)) {
                if (cCharAt != '.') {
                    break;
                }
                z15 |= i23 >= 0;
                i23 = i24;
            } else {
                j12 = ((j12 * 10) + ((long) cCharAt)) - 48;
            }
            i24++;
        }
        if (i23 < 0) {
            i16 = i24 - i11;
            i15 = i24;
            i14 = 0;
        } else {
            i14 = (i23 - i24) + 1;
            i15 = i23;
            i16 = (i24 - i11) - 1;
        }
        if ((cCharAt | ' ') == 101) {
            i17 = i24 + 1;
            char cA = e.a(charSequence, i17, i13);
            boolean z16 = cA == '-';
            if (z16 || cA == '+') {
                i17 = i24 + 2;
                cA = e.a(charSequence, i17, i13);
            }
            boolean z17 = z15 | (!h.b(cA));
            int i25 = 0;
            do {
                if (i25 < 1024) {
                    i25 = ((i25 * 10) + cA) - 48;
                }
                i17++;
                cA = e.a(charSequence, i17, i13);
            } while (h.b(cA));
            if (z16) {
                i25 = -i25;
            }
            i14 += i25;
            int i26 = i25;
            cCharAt = cA;
            i18 = i26;
            z15 = z17;
        } else {
            i17 = i24;
            i18 = 0;
        }
        if ((cCharAt == 'd') | (cCharAt == 'D') | (cCharAt == 'f') | (cCharAt == 'F')) {
            i17++;
        }
        int iJ = j(charSequence, i17, i13);
        if (z15 || iJ < i13 || (!z12 && i16 == 0)) {
            throw new NumberFormatException("illegal syntax");
        }
        if (i16 > 19) {
            int i27 = i11;
            int i28 = 0;
            long j13 = 0;
            while (i27 < i24) {
                char cCharAt2 = charSequence.charAt(i27);
                if (cCharAt2 != '.') {
                    if (Long.compare(j13 ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) >= 0) {
                        break;
                    }
                    j13 = ((j13 * 10) + ((long) cCharAt2)) - 48;
                } else {
                    i28++;
                }
                i27++;
            }
            i19 = (i15 - i27) + i28 + i18;
            j11 = j13;
            z13 = i27 < i24;
            dVar = this;
            z14 = z11;
            i22 = i14;
            i21 = i12;
        } else {
            j11 = j12;
            z13 = false;
            i19 = 0;
            dVar = this;
            i21 = i12;
            z14 = z11;
            i22 = i14;
        }
        return dVar.k(charSequence, i21, i13, z14, j11, i22, z13, i19);
    }

    private long g(CharSequence charSequence, int i11, int i12, int i13, boolean z11) {
        int iMin;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j11;
        int i19;
        boolean z12;
        int i21 = -1;
        int i22 = i11;
        long j12 = 0;
        char cCharAt = 0;
        boolean z13 = false;
        while (true) {
            if (i22 >= i13) {
                break;
            }
            cCharAt = charSequence.charAt(i22);
            int iB = e.b(cCharAt);
            if (iB < 0) {
                if (iB != -4) {
                    break;
                }
                z13 |= i21 >= 0;
                int i23 = i22;
                while (i23 < i13 - 8) {
                    long jH = h.h(charSequence, i23 + 1);
                    if (jH < 0) {
                        break;
                    }
                    j12 = (j12 << 32) + jH;
                    i23 += 8;
                }
                int i24 = i22;
                i22 = i23;
                i21 = i24;
            } else {
                j12 = (j12 << 4) | ((long) iB);
            }
            i22++;
        }
        if (i21 < 0) {
            i15 = i22 - i11;
            i14 = i22;
            iMin = 0;
        } else {
            iMin = Math.min((i21 - i22) + 1, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) * 4;
            i14 = i21;
            i15 = (i22 - i11) - 1;
        }
        boolean z14 = (cCharAt | ' ') == 112;
        if (z14) {
            i16 = i22 + 1;
            char cA = e.a(charSequence, i16, i13);
            boolean z15 = cA == '-';
            if (z15 || cA == '+') {
                i16 = i22 + 2;
                cA = e.a(charSequence, i16, i13);
            }
            boolean z16 = z13 | (!h.b(cA));
            int i25 = 0;
            do {
                if (i25 < 1024) {
                    i25 = ((i25 * 10) + cA) - 48;
                }
                i16++;
                cA = e.a(charSequence, i16, i13);
            } while (h.b(cA));
            if (z15) {
                i25 = -i25;
            }
            iMin += i25;
            int i26 = i25;
            cCharAt = cA;
            i17 = i26;
            z13 = z16;
        } else {
            i16 = i22;
            i17 = 0;
        }
        if ((cCharAt == 'F') | (cCharAt == 'D') | (cCharAt == 'd') | (cCharAt == 'f')) {
            i16++;
        }
        int iJ = j(charSequence, i16, i13);
        if (z13 || iJ < i13 || i15 == 0 || !z14) {
            throw new NumberFormatException("illegal syntax");
        }
        if (i15 > 16) {
            int i27 = i11;
            int i28 = 0;
            long j13 = 0;
            while (i27 < i22) {
                int iB2 = e.b(charSequence.charAt(i27));
                if (iB2 < 0) {
                    i28++;
                } else {
                    if (Long.compare(j13 ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) >= 0) {
                        break;
                    }
                    j13 = (j13 << 4) | ((long) iB2);
                }
                i27++;
            }
            boolean z17 = i27 < i22;
            iJ = i27;
            i19 = i28;
            i18 = i17;
            j11 = j13;
            z12 = z17;
        } else {
            i18 = i17;
            j11 = j12;
            i19 = 0;
            z12 = false;
        }
        return l(charSequence, i12, i13, z11, j11, iMin, z12, (((i14 - iJ) + i19) * 4) + i18);
    }

    private long h(CharSequence charSequence, int i11, int i12, boolean z11) {
        if (charSequence.charAt(i11) == 'N') {
            int i13 = i11 + 2;
            if (i13 < i12 && charSequence.charAt(i11 + 1) == 'a' && charSequence.charAt(i13) == 'N' && j(charSequence, i11 + 3, i12) == i12) {
                return c();
            }
        } else {
            int i14 = i11 + 7;
            if (i14 < i12 && charSequence.charAt(i11) == 'I' && charSequence.charAt(i11 + 1) == 'n' && charSequence.charAt(i11 + 2) == 'f' && charSequence.charAt(i11 + 3) == 'i' && charSequence.charAt(i11 + 4) == 'n' && charSequence.charAt(i11 + 5) == 'i' && charSequence.charAt(i11 + 6) == 't' && charSequence.charAt(i14) == 'y' && j(charSequence, i11 + 8, i12) == i12) {
                return z11 ? d() : i();
            }
        }
        throw new NumberFormatException("illegal syntax");
    }

    private static int j(CharSequence charSequence, int i11, int i12) {
        while (i11 < i12 && charSequence.charAt(i11) <= ' ') {
            i11++;
        }
        return i11;
    }

    abstract long c();

    abstract long d();

    public final long f(CharSequence charSequence, int i11, int i12) {
        boolean z11;
        int i13;
        d dVar;
        CharSequence charSequence2;
        int i14;
        int i15 = i11 + i12;
        if (i11 < 0 || i15 < i11 || i15 > charSequence.length() || i12 > 2147483643) {
            throw new IllegalArgumentException("offset < 0 or length > str.length");
        }
        int iJ = j(charSequence, i11, i15);
        if (iJ == i15) {
            throw new NumberFormatException("illegal syntax");
        }
        char cCharAt = charSequence.charAt(iJ);
        boolean z12 = true;
        if (cCharAt == '-') {
            z11 = true;
        } else {
            z11 = true;
            z12 = false;
        }
        if ((z12 || cCharAt == '+') && (cCharAt = e.a(charSequence, (iJ = iJ + 1), i15)) == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        if (cCharAt >= 'I') {
            return h(charSequence, iJ, i15, z12);
        }
        boolean z13 = cCharAt == '0' ? z11 : false;
        if (z13) {
            int i16 = iJ + 1;
            char cA = e.a(charSequence, i16, i15);
            if (cA == 'x' || cA == 'X') {
                return g(charSequence, iJ + 2, i11, i15, z12);
            }
            i13 = i16;
            charSequence2 = charSequence;
            i14 = i11;
            dVar = this;
        } else {
            i13 = iJ;
            dVar = this;
            charSequence2 = charSequence;
            i14 = i11;
        }
        return dVar.e(charSequence2, i13, i14, i15, z12, z13);
    }

    abstract long i();

    abstract long k(CharSequence charSequence, int i11, int i12, boolean z11, long j11, int i13, boolean z12, int i14);

    abstract long l(CharSequence charSequence, int i11, int i12, boolean z11, long j11, int i13, boolean z12, int i14);
}
