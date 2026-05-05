package py;

import com.google.zxing.WriterException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f62067a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: compiled from: Encoder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f62068a;

        static {
            int[] iArr = new int[oy.b.values().length];
            f62068a = iArr;
            try {
                iArr[oy.b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62068a[oy.b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62068a[oy.b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62068a[oy.b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, gy.a aVar, String str2) throws WriterException {
        try {
            for (byte b11 : str.getBytes(str2)) {
                aVar.c(b11, 8);
            }
        } catch (UnsupportedEncodingException e11) {
            throw new WriterException(e11);
        }
    }

    static void b(CharSequence charSequence, gy.a aVar) throws WriterException {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iP = p(charSequence.charAt(i11));
            if (iP == -1) {
                throw new WriterException();
            }
            int i12 = i11 + 1;
            if (i12 < length) {
                int iP2 = p(charSequence.charAt(i12));
                if (iP2 == -1) {
                    throw new WriterException();
                }
                aVar.c((iP * 45) + iP2, 11);
                i11 += 2;
            } else {
                aVar.c(iP, 6);
                i11 = i12;
            }
        }
    }

    static void c(String str, oy.b bVar, gy.a aVar, String str2) throws WriterException {
        int i11 = a.f62068a[bVar.ordinal()];
        if (i11 == 1) {
            h(str, aVar);
            return;
        }
        if (i11 == 2) {
            b(str, aVar);
            return;
        }
        if (i11 == 3) {
            a(str, aVar, str2);
        } else if (i11 == 4) {
            e(str, aVar);
        } else {
            throw new WriterException("Invalid mode: " + bVar);
        }
    }

    private static void d(gy.c cVar, gy.a aVar) {
        aVar.c(oy.b.ECI.a(), 4);
        aVar.c(cVar.b(), 8);
    }

    static void e(String str, gy.a aVar) throws WriterException {
        int i11;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i12 = 0; i12 < length; i12 += 2) {
                int i13 = ((bytes[i12] & 255) << 8) | (bytes[i12 + 1] & 255);
                int i14 = 33088;
                if (i13 >= 33088 && i13 <= 40956) {
                    i11 = i13 - i14;
                } else if (i13 < 57408 || i13 > 60351) {
                    i11 = -1;
                } else {
                    i14 = 49472;
                    i11 = i13 - i14;
                }
                if (i11 == -1) {
                    throw new WriterException("Invalid byte sequence");
                }
                aVar.c(((i11 >> 8) * 192) + (i11 & 255), 13);
            }
        } catch (UnsupportedEncodingException e11) {
            throw new WriterException(e11);
        }
    }

    static void f(int i11, oy.c cVar, oy.b bVar, gy.a aVar) throws WriterException {
        int iB = bVar.b(cVar);
        int i12 = 1 << iB;
        if (i11 < i12) {
            aVar.c(i11, iB);
            return;
        }
        throw new WriterException(i11 + " is bigger than " + (i12 - 1));
    }

    static void g(oy.b bVar, gy.a aVar) {
        aVar.c(bVar.a(), 4);
    }

    static void h(CharSequence charSequence, gy.a aVar) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iCharAt = charSequence.charAt(i11) - '0';
            int i12 = i11 + 2;
            if (i12 < length) {
                aVar.c((iCharAt * 100) + ((charSequence.charAt(i11 + 1) - '0') * 10) + (charSequence.charAt(i12) - '0'), 10);
                i11 += 3;
            } else {
                i11++;
                if (i11 < length) {
                    aVar.c((iCharAt * 10) + (charSequence.charAt(i11) - '0'), 7);
                    i11 = i12;
                } else {
                    aVar.c(iCharAt, 4);
                }
            }
        }
    }

    private static int i(oy.b bVar, gy.a aVar, gy.a aVar2, oy.c cVar) {
        return aVar.j() + bVar.b(cVar) + aVar2.j();
    }

    private static int j(b bVar) {
        return d.a(bVar) + d.c(bVar) + d.d(bVar) + d.e(bVar);
    }

    private static int k(gy.a aVar, oy.a aVar2, oy.c cVar, b bVar) throws WriterException {
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 8; i13++) {
            e.a(aVar, aVar2, cVar, i13, bVar);
            int iJ = j(bVar);
            if (iJ < i11) {
                i12 = i13;
                i11 = iJ;
            }
        }
        return i12;
    }

    private static oy.b l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && s(str)) {
            return oy.b.KANJI;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z12 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return oy.b.BYTE;
                }
                z11 = true;
            }
        }
        return z11 ? oy.b.ALPHANUMERIC : z12 ? oy.b.NUMERIC : oy.b.BYTE;
    }

    private static oy.c m(int i11, oy.a aVar) throws WriterException {
        for (int i12 = 1; i12 <= 40; i12++) {
            oy.c cVarE = oy.c.e(i12);
            if (v(i11, cVarE, aVar)) {
                return cVarE;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static py.f n(java.lang.String r6, oy.a r7, java.util.Map<com.google.zxing.c, ?> r8) throws com.google.zxing.WriterException {
        /*
            java.lang.String r0 = "ISO-8859-1"
            if (r8 == 0) goto L15
            com.google.zxing.c r1 = com.google.zxing.c.CHARACTER_SET
            boolean r2 = r8.containsKey(r1)
            if (r2 == 0) goto L15
            java.lang.Object r1 = r8.get(r1)
            java.lang.String r1 = r1.toString()
            goto L16
        L15:
            r1 = r0
        L16:
            oy.b r2 = l(r6, r1)
            gy.a r3 = new gy.a
            r3.<init>()
            oy.b r4 = oy.b.BYTE
            if (r2 != r4) goto L32
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L32
            gy.c r0 = gy.c.a(r1)
            if (r0 == 0) goto L32
            d(r0, r3)
        L32:
            g(r2, r3)
            gy.a r0 = new gy.a
            r0.<init>()
            c(r6, r2, r0, r1)
            if (r8 == 0) goto L6a
            com.google.zxing.c r1 = com.google.zxing.c.QR_VERSION
            boolean r5 = r8.containsKey(r1)
            if (r5 == 0) goto L6a
            java.lang.Object r8 = r8.get(r1)
            java.lang.String r8 = r8.toString()
            int r8 = java.lang.Integer.parseInt(r8)
            oy.c r8 = oy.c.e(r8)
            int r1 = i(r2, r3, r0, r8)
            boolean r1 = v(r1, r8, r7)
            if (r1 == 0) goto L62
            goto L6e
        L62:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Data too big for requested version"
            r6.<init>(r7)
            throw r6
        L6a:
            oy.c r8 = t(r7, r2, r3, r0)
        L6e:
            gy.a r1 = new gy.a
            r1.<init>()
            r1.b(r3)
            if (r2 != r4) goto L7d
            int r6 = r0.k()
            goto L81
        L7d:
            int r6 = r6.length()
        L81:
            f(r6, r8, r2, r1)
            r1.b(r0)
            oy.c$b r6 = r8.c(r7)
            int r0 = r8.d()
            int r3 = r6.d()
            int r0 = r0 - r3
            u(r0, r1)
            int r3 = r8.d()
            int r6 = r6.c()
            gy.a r6 = r(r1, r3, r0, r6)
            py.f r0 = new py.f
            r0.<init>()
            r0.c(r7)
            r0.f(r2)
            r0.g(r8)
            int r1 = r8.b()
            py.b r2 = new py.b
            r2.<init>(r1, r1)
            int r1 = k(r6, r7, r8, r2)
            r0.d(r1)
            py.e.a(r6, r7, r8, r1, r2)
            r0.e(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: py.c.n(java.lang.String, oy.a, java.util.Map):py.f");
    }

    static byte[] o(byte[] bArr, int i11) {
        int length = bArr.length;
        int[] iArr = new int[length + i11];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        new hy.c(hy.a.f35738l).b(iArr, i11);
        byte[] bArr2 = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13] = (byte) iArr[length + i13];
        }
        return bArr2;
    }

    static int p(int i11) {
        int[] iArr = f62067a;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    static void q(int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) throws WriterException {
        if (i14 >= i13) {
            throw new WriterException("Block ID too large");
        }
        int i15 = i11 % i13;
        int i16 = i13 - i15;
        int i17 = i11 / i13;
        int i18 = i17 + 1;
        int i19 = i12 / i13;
        int i21 = i19 + 1;
        int i22 = i17 - i19;
        int i23 = i18 - i21;
        if (i22 != i23) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i13 != i16 + i15) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i11 != ((i19 + i22) * i16) + ((i21 + i23) * i15)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i14 < i16) {
            iArr[0] = i19;
            iArr2[0] = i22;
        } else {
            iArr[0] = i21;
            iArr2[0] = i23;
        }
    }

    static gy.a r(gy.a aVar, int i11, int i12, int i13) throws WriterException {
        if (aVar.k() != i12) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i13);
        int i14 = 0;
        int i15 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i14 < i13) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i16 = i11;
            int i17 = i12;
            int i18 = i13;
            q(i16, i17, i18, i14, iArr, iArr2);
            int i19 = iArr[0];
            byte[] bArr = new byte[i19];
            aVar.m(i15 << 3, bArr, 0, i19);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new py.a(bArr, bArrO));
            iMax = Math.max(iMax, i19);
            iMax2 = Math.max(iMax2, bArrO.length);
            i15 += iArr[0];
            i14++;
            i11 = i16;
            i12 = i17;
            i13 = i18;
        }
        int i21 = i11;
        if (i12 != i15) {
            throw new WriterException("Data bytes does not match offset");
        }
        gy.a aVar2 = new gy.a();
        for (int i22 = 0; i22 < iMax; i22++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((py.a) it.next()).a();
                if (i22 < bArrA.length) {
                    aVar2.c(bArrA[i22], 8);
                }
            }
        }
        for (int i23 = 0; i23 < iMax2; i23++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((py.a) it2.next()).b();
                if (i23 < bArrB.length) {
                    aVar2.c(bArrB[i23], 8);
                }
            }
        }
        if (i21 == aVar2.k()) {
            return aVar2;
        }
        throw new WriterException("Interleaving error: " + i21 + " and " + aVar2.k() + " differ.");
    }

    private static boolean s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i11 = 0; i11 < length; i11 += 2) {
                int i12 = bytes[i11] & 255;
                if ((i12 < 129 || i12 > 159) && (i12 < 224 || i12 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static oy.c t(oy.a aVar, oy.b bVar, gy.a aVar2, gy.a aVar3) throws WriterException {
        return m(i(bVar, aVar2, aVar3, m(i(bVar, aVar2, aVar3, oy.c.e(1)), aVar)), aVar);
    }

    static void u(int i11, gy.a aVar) throws WriterException {
        int i12 = i11 << 3;
        if (aVar.j() > i12) {
            throw new WriterException("data bits cannot fit in the QR Code" + aVar.j() + " > " + i12);
        }
        for (int i13 = 0; i13 < 4 && aVar.j() < i12; i13++) {
            aVar.a(false);
        }
        int iJ = aVar.j() & 7;
        if (iJ > 0) {
            while (iJ < 8) {
                aVar.a(false);
                iJ++;
            }
        }
        int iK = i11 - aVar.k();
        for (int i14 = 0; i14 < iK; i14++) {
            aVar.c((i14 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.j() != i12) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    private static boolean v(int i11, oy.c cVar, oy.a aVar) {
        return cVar.d() - cVar.c(aVar).d() >= (i11 + 7) / 8;
    }
}
