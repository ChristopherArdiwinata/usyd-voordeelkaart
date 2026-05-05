package lo;

import java.math.BigInteger;
import java.util.Map;

/* JADX INFO: compiled from: ParseDigitsTaskCharSequence.java */
/* JADX INFO: loaded from: classes.dex */
class b0 {
    static BigInteger a(CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        f fVar = new f(j.d(i13));
        int i14 = (i13 & 7) + i11;
        int iM = h.m(charSequence, i11, i14);
        boolean z11 = iM >= 0;
        fVar.a(iM);
        while (i14 < i12) {
            int iF = h.f(charSequence, i14);
            z11 &= iF >= 0;
            fVar.b(100000000, iF);
            i14 += 8;
        }
        if (z11) {
            return fVar.c();
        }
        throw new NumberFormatException("illegal syntax");
    }

    static BigInteger b(CharSequence charSequence, int i11, int i12, Map<Integer, BigInteger> map) {
        if (i12 - i11 <= 400) {
            return a(charSequence, i11, i12);
        }
        int iH = j.h(i11, i12);
        return b(charSequence, iH, i12, map).add(k.k(b(charSequence, i11, iH, map), map.get(Integer.valueOf(i12 - iH))));
    }
}
