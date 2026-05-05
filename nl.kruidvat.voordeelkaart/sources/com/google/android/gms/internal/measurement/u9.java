package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f15707a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f15708b = 0;

    static int a(byte[] bArr, int i11, t9 t9Var) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return b(b11, bArr, i12, t9Var);
        }
        t9Var.f15676a = b11;
        return i12;
    }

    static int b(int i11, byte[] bArr, int i12, t9 t9Var) {
        byte b11 = bArr[i12];
        int i13 = i12 + 1;
        int i14 = i11 & 127;
        if (b11 >= 0) {
            t9Var.f15676a = i14 | (b11 << 7);
            return i13;
        }
        int i15 = i14 | ((b11 & 127) << 7);
        int i16 = i12 + 2;
        byte b12 = bArr[i13];
        if (b12 >= 0) {
            t9Var.f15676a = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 14);
        int i18 = i12 + 3;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            t9Var.f15676a = i17 | (b13 << 21);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 21);
        int i21 = i12 + 4;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            t9Var.f15676a = i19 | (b14 << 28);
            return i21;
        }
        int i22 = i19 | ((b14 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                t9Var.f15676a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    static int c(byte[] bArr, int i11, t9 t9Var) {
        long j11 = bArr[i11];
        int i12 = i11 + 1;
        if (j11 >= 0) {
            t9Var.f15677b = j11;
            return i12;
        }
        int i13 = i11 + 2;
        byte b11 = bArr[i12];
        long j12 = (j11 & 127) | (((long) (b11 & 127)) << 7);
        int i14 = 7;
        while (b11 < 0) {
            int i15 = i13 + 1;
            byte b12 = bArr[i13];
            i14 += 7;
            j12 |= ((long) (b12 & 127)) << i14;
            b11 = b12;
            i13 = i15;
        }
        t9Var.f15677b = j12;
        return i13;
    }

    static int d(byte[] bArr, int i11) {
        int i12 = bArr[i11] & 255;
        int i13 = bArr[i11 + 1] & 255;
        int i14 = bArr[i11 + 2] & 255;
        return ((bArr[i11 + 3] & 255) << 24) | (i13 << 8) | i12 | (i14 << 16);
    }

    static long e(byte[] bArr, int i11) {
        return (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    static int f(byte[] bArr, int i11, t9 t9Var) throws zzmr {
        int i12;
        int iA = a(bArr, i11, t9Var);
        int i13 = t9Var.f15676a;
        if (i13 < 0) {
            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i13 == 0) {
            t9Var.f15678c = "";
            return iA;
        }
        int i14 = pd.f15601a;
        int length = bArr.length;
        if ((((length - iA) - i13) | iA | i13) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iA), Integer.valueOf(i13)));
        }
        int i15 = iA + i13;
        char[] cArr = new char[i13];
        int i16 = 0;
        while (iA < i15) {
            byte b11 = bArr[iA];
            if (!nd.a(b11)) {
                break;
            }
            iA++;
            cArr[i16] = (char) b11;
            i16++;
        }
        int i17 = i16;
        while (iA < i15) {
            int i18 = iA + 1;
            byte b12 = bArr[iA];
            if (nd.a(b12)) {
                cArr[i17] = (char) b12;
                i17++;
                iA = i18;
                while (iA < i15) {
                    byte b13 = bArr[iA];
                    if (nd.a(b13)) {
                        iA++;
                        cArr[i17] = (char) b13;
                        i17++;
                    }
                }
            } else {
                if (b12 < -32) {
                    if (i18 >= i15) {
                        throw new zzmr("Protocol message had invalid UTF-8.");
                    }
                    i12 = i17 + 1;
                    iA += 2;
                    nd.b(b12, bArr[i18], cArr, i17);
                } else if (b12 < -16) {
                    if (i18 >= i15 - 1) {
                        throw new zzmr("Protocol message had invalid UTF-8.");
                    }
                    i12 = i17 + 1;
                    int i19 = iA + 2;
                    iA += 3;
                    nd.c(b12, bArr[i18], bArr[i19], cArr, i17);
                } else {
                    if (i18 >= i15 - 2) {
                        throw new zzmr("Protocol message had invalid UTF-8.");
                    }
                    byte b14 = bArr[i18];
                    int i21 = iA + 3;
                    byte b15 = bArr[iA + 2];
                    iA += 4;
                    nd.d(b12, b14, b15, bArr[i21], cArr, i17);
                    i17 += 2;
                }
                i17 = i12;
            }
        }
        t9Var.f15678c = new String(cArr, 0, i17);
        return i15;
    }

    static int g(byte[] bArr, int i11, t9 t9Var) throws zzmr {
        int iA = a(bArr, i11, t9Var);
        int i12 = t9Var.f15676a;
        if (i12 < 0) {
            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 > bArr.length - iA) {
            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i12 == 0) {
            t9Var.f15678c = fa.f15368b;
            return iA;
        }
        t9Var.f15678c = fa.h(bArr, iA, i12);
        return iA + i12;
    }

    static int h(uc ucVar, byte[] bArr, int i11, int i12, t9 t9Var) throws IOException {
        Object objZza = ucVar.zza();
        int iJ = j(objZza, ucVar, bArr, i11, i12, t9Var);
        ucVar.e(objZza);
        t9Var.f15678c = objZza;
        return iJ;
    }

    static int i(uc ucVar, byte[] bArr, int i11, int i12, int i13, t9 t9Var) throws IOException {
        Object objZza = ucVar.zza();
        int iK = k(objZza, ucVar, bArr, i11, i12, i13, t9Var);
        ucVar.e(objZza);
        t9Var.f15678c = objZza;
        return iK;
    }

    static int j(Object obj, uc ucVar, byte[] bArr, int i11, int i12, t9 t9Var) throws IOException {
        int iB = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iB = b(i13, bArr, iB, t9Var);
            i13 = t9Var.f15676a;
        }
        int i14 = iB;
        if (i13 < 0 || i13 > i12 - i14) {
            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = t9Var.f15680e + 1;
        t9Var.f15680e = i15;
        q(i15);
        int i16 = i14 + i13;
        ucVar.f(obj, bArr, i14, i16, t9Var);
        t9Var.f15680e--;
        t9Var.f15678c = obj;
        return i16;
    }

    static int k(Object obj, uc ucVar, byte[] bArr, int i11, int i12, int i13, t9 t9Var) throws IOException {
        int i14 = t9Var.f15680e + 1;
        t9Var.f15680e = i14;
        q(i14);
        int iZ = ((mc) ucVar).z(obj, bArr, i11, i12, i13, t9Var);
        t9Var.f15680e--;
        t9Var.f15678c = obj;
        return iZ;
    }

    static int l(int i11, byte[] bArr, int i12, int i13, mb mbVar, t9 t9Var) {
        eb ebVar = (eb) mbVar;
        int iA = a(bArr, i12, t9Var);
        ebVar.d(t9Var.f15676a);
        while (iA < i13) {
            int iA2 = a(bArr, iA, t9Var);
            if (i11 != t9Var.f15676a) {
                break;
            }
            iA = a(bArr, iA2, t9Var);
            ebVar.d(t9Var.f15676a);
        }
        return iA;
    }

    static int m(byte[] bArr, int i11, mb mbVar, t9 t9Var) throws IOException {
        eb ebVar = (eb) mbVar;
        int iA = a(bArr, i11, t9Var);
        int i12 = t9Var.f15676a + iA;
        while (iA < i12) {
            iA = a(bArr, iA, t9Var);
            ebVar.d(t9Var.f15676a);
        }
        if (iA == i12) {
            return iA;
        }
        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int n(uc ucVar, int i11, byte[] bArr, int i12, int i13, mb mbVar, t9 t9Var) throws IOException {
        int iH = h(ucVar, bArr, i12, i13, t9Var);
        mbVar.add(t9Var.f15678c);
        while (iH < i13) {
            int iA = a(bArr, iH, t9Var);
            if (i11 != t9Var.f15676a) {
                break;
            }
            iH = h(ucVar, bArr, iA, i13, t9Var);
            mbVar.add(t9Var.f15678c);
        }
        return iH;
    }

    static int o(int i11, byte[] bArr, int i12, int i13, gd gdVar, t9 t9Var) throws zzmr {
        if ((i11 >>> 3) == 0) {
            throw new zzmr("Protocol message contained an invalid tag (zero).");
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iC = c(bArr, i12, t9Var);
            gdVar.k(i11, Long.valueOf(t9Var.f15677b));
            return iC;
        }
        if (i14 == 1) {
            gdVar.k(i11, Long.valueOf(e(bArr, i12)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iA = a(bArr, i12, t9Var);
            int i15 = t9Var.f15676a;
            if (i15 < 0) {
                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i15 > bArr.length - iA) {
                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i15 == 0) {
                gdVar.k(i11, fa.f15368b);
            } else {
                gdVar.k(i11, fa.h(bArr, iA, i15));
            }
            return iA + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw new zzmr("Protocol message contained an invalid tag (zero).");
            }
            gdVar.k(i11, Integer.valueOf(d(bArr, i12)));
            return i12 + 4;
        }
        int i16 = (i11 & (-8)) | 4;
        gd gdVarB = gd.b();
        int i17 = t9Var.f15680e + 1;
        t9Var.f15680e = i17;
        q(i17);
        int i18 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iA2 = a(bArr, i12, t9Var);
            int i19 = t9Var.f15676a;
            if (i19 == i16) {
                i18 = i19;
                i12 = iA2;
                break;
            }
            i12 = o(i19, bArr, iA2, i13, gdVarB, t9Var);
            i18 = i19;
        }
        t9Var.f15680e--;
        if (i12 > i13 || i18 != i16) {
            throw new zzmr("Failed to parse the message.");
        }
        gdVar.k(i11, gdVarB);
        return i12;
    }

    static int p(int i11, byte[] bArr, int i12, int i13, t9 t9Var) throws zzmr {
        if ((i11 >>> 3) == 0) {
            throw new zzmr("Protocol message contained an invalid tag (zero).");
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            return c(bArr, i12, t9Var);
        }
        if (i14 == 1) {
            return i12 + 8;
        }
        if (i14 == 2) {
            return a(bArr, i12, t9Var) + t9Var.f15676a;
        }
        if (i14 != 3) {
            if (i14 == 5) {
                return i12 + 4;
            }
            throw new zzmr("Protocol message contained an invalid tag (zero).");
        }
        int i15 = (i11 & (-8)) | 4;
        int i16 = 0;
        while (i12 < i13) {
            i12 = a(bArr, i12, t9Var);
            i16 = t9Var.f15676a;
            if (i16 == i15) {
                break;
            }
            i12 = p(i16, bArr, i12, i13, t9Var);
        }
        if (i12 > i13 || i16 != i15) {
            throw new zzmr("Failed to parse the message.");
        }
        return i12;
    }

    private static void q(int i11) throws zzmr {
        if (i11 >= f15707a) {
            throw new zzmr("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
