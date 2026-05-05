package z60;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;
import x60.g;

/* JADX INFO: compiled from: Uuid.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0011\u001a\u00020\u0010*\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u00020\u0013*\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0007H\u0000¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lz60/b;", "j", "()Lz60/b;", "", "randomBytes", "m", "([B)Lz60/b;", "", "index", "", "i", "([BI)J", "dst", "dstOffset", "startIndex", "endIndex", "Ll30/j0;", "h", "(J[BIII)V", "", "hexDashString", "o", "(Ljava/lang/String;)Lz60/b;", "hexString", "n", "maxLength", "k", "(Ljava/lang/String;I)Ljava/lang/String;", "maxSize", "l", "([BI)Ljava/lang/String;", "inputString", "errorDescription", "errorIndex", "", "p", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Void;", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
class d extends c {
    public static final void h(long j11, byte[] dst, int i11, int i12, int i13) {
        s.i(dst, "dst");
        int i14 = 7 - i12;
        int i15 = 8 - i13;
        if (i15 > i14) {
            return;
        }
        while (true) {
            int i16 = g.b()[(int) ((j11 >> (i14 << 3)) & 255)];
            int i17 = i11 + 1;
            dst[i11] = (byte) (i16 >> 8);
            i11 += 2;
            dst[i17] = (byte) i16;
            if (i14 == i15) {
                return;
            } else {
                i14--;
            }
        }
    }

    public static final long i(byte[] bArr, int i11) {
        s.i(bArr, "<this>");
        return (((long) bArr[i11 + 7]) & 255) | ((((long) bArr[i11]) & 255) << 56) | ((((long) bArr[i11 + 1]) & 255) << 48) | ((((long) bArr[i11 + 2]) & 255) << 40) | ((((long) bArr[i11 + 3]) & 255) << 32) | ((((long) bArr[i11 + 4]) & 255) << 24) | ((((long) bArr[i11 + 5]) & 255) << 16) | ((((long) bArr[i11 + 6]) & 255) << 8);
    }

    public static final b j() {
        byte[] bArr = new byte[16];
        c.c(bArr);
        return m(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(String str, int i11) {
        if (str.length() <= i11) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        s.g(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(0, i11);
        s.h(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append("...");
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(byte[] bArr, int i11) {
        return n.H0(bArr, null, "[", "]", i11, null, null, 49, null);
    }

    public static final b m(byte[] randomBytes) {
        s.i(randomBytes, "randomBytes");
        byte b11 = (byte) (randomBytes[6] & 15);
        randomBytes[6] = b11;
        randomBytes[6] = (byte) (b11 | 64);
        byte b12 = (byte) (randomBytes[8] & 63);
        randomBytes[8] = b12;
        randomBytes[8] = (byte) (b12 | 128);
        return b.f91989c.a(randomBytes);
    }

    public static final b n(String hexString) {
        s.i(hexString, "hexString");
        int i11 = 0;
        long j11 = 0;
        while (true) {
            if (i11 >= 16) {
                long j12 = 0;
                for (int i12 = 16; i12 < 32; i12++) {
                    long j13 = j12 << 4;
                    char cCharAt = hexString.charAt(i12);
                    if ((cCharAt >>> '\b') != 0 || g.f86138d[cCharAt] < 0) {
                        p(hexString, "a hexadecimal digit", i12);
                        throw new KotlinNothingValueException();
                    }
                    j12 = j13 | g.f86138d[cCharAt];
                }
                return b.f91989c.b(j11, j12);
            }
            long j14 = j11 << 4;
            char cCharAt2 = hexString.charAt(i11);
            if ((cCharAt2 >>> '\b') != 0 || g.f86138d[cCharAt2] < 0) {
                break;
            }
            j11 = j14 | g.f86138d[cCharAt2];
            i11++;
        }
        p(hexString, "a hexadecimal digit", i11);
        throw new KotlinNothingValueException();
    }

    public static final b o(String hexDashString) {
        s.i(hexDashString, "hexDashString");
        long j11 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            long j12 = j11 << 4;
            char cCharAt = hexDashString.charAt(i11);
            if ((cCharAt >>> '\b') != 0 || g.f86138d[cCharAt] < 0) {
                p(hexDashString, "a hexadecimal digit", i11);
                throw new KotlinNothingValueException();
            }
            j11 = j12 | g.f86138d[cCharAt];
        }
        if (hexDashString.charAt(8) != '-') {
            p(hexDashString, "'-' (hyphen)", 8);
            throw new KotlinNothingValueException();
        }
        long j13 = 0;
        for (int i12 = 9; i12 < 13; i12++) {
            long j14 = j13 << 4;
            char cCharAt2 = hexDashString.charAt(i12);
            if ((cCharAt2 >>> '\b') != 0 || g.f86138d[cCharAt2] < 0) {
                p(hexDashString, "a hexadecimal digit", i12);
                throw new KotlinNothingValueException();
            }
            j13 = j14 | g.f86138d[cCharAt2];
        }
        if (hexDashString.charAt(13) != '-') {
            p(hexDashString, "'-' (hyphen)", 13);
            throw new KotlinNothingValueException();
        }
        long j15 = 0;
        for (int i13 = 14; i13 < 18; i13++) {
            long j16 = j15 << 4;
            char cCharAt3 = hexDashString.charAt(i13);
            if ((cCharAt3 >>> '\b') != 0 || g.f86138d[cCharAt3] < 0) {
                p(hexDashString, "a hexadecimal digit", i13);
                throw new KotlinNothingValueException();
            }
            j15 = j16 | g.f86138d[cCharAt3];
        }
        if (hexDashString.charAt(18) != '-') {
            p(hexDashString, "'-' (hyphen)", 18);
            throw new KotlinNothingValueException();
        }
        long j17 = 0;
        for (int i14 = 19; i14 < 23; i14++) {
            long j18 = j17 << 4;
            char cCharAt4 = hexDashString.charAt(i14);
            if ((cCharAt4 >>> '\b') != 0 || g.f86138d[cCharAt4] < 0) {
                p(hexDashString, "a hexadecimal digit", i14);
                throw new KotlinNothingValueException();
            }
            j17 = j18 | g.f86138d[cCharAt4];
        }
        if (hexDashString.charAt(23) != '-') {
            p(hexDashString, "'-' (hyphen)", 23);
            throw new KotlinNothingValueException();
        }
        long j19 = 0;
        for (int i15 = 24; i15 < 36; i15++) {
            long j21 = j19 << 4;
            char cCharAt5 = hexDashString.charAt(i15);
            if ((cCharAt5 >>> '\b') != 0 || g.f86138d[cCharAt5] < 0) {
                p(hexDashString, "a hexadecimal digit", i15);
                throw new KotlinNothingValueException();
            }
            j19 = j21 | g.f86138d[cCharAt5];
        }
        return b.f91989c.b((j11 << 32) | (j13 << 16) | j15, (j17 << 48) | j19);
    }

    public static final Void p(String inputString, String errorDescription, int i11) {
        s.i(inputString, "inputString");
        s.i(errorDescription, "errorDescription");
        throw new IllegalArgumentException("Expected " + errorDescription + " at index " + i11 + ", but was '" + inputString.charAt(i11) + '\'');
    }
}
