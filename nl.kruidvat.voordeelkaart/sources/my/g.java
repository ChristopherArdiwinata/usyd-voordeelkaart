package my;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.zxing.WriterException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;

/* JADX INFO: compiled from: PDF417HighLevelEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f50137c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f50135a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f50136b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f50138d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f50139e = Charset.forName("ISO-8859-1");

    static {
        byte[] bArr = new byte[128];
        f50137c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = f50135a;
            if (i12 >= bArr2.length) {
                break;
            }
            byte b11 = bArr2[i12];
            if (b11 > 0) {
                f50137c[b11] = (byte) i12;
            }
            i12++;
        }
        Arrays.fill(f50138d, (byte) -1);
        while (true) {
            byte[] bArr3 = f50136b;
            if (i11 >= bArr3.length) {
                return;
            }
            byte b12 = bArr3[i11];
            if (b12 > 0) {
                f50138d[b12] = (byte) i11;
            }
            i11++;
        }
    }

    private static int a(String str, int i11, Charset charset) throws WriterException {
        int i12;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i13 = i11;
        while (i13 < length) {
            char cCharAt = str.charAt(i13);
            int i14 = 0;
            while (i14 < 13 && k(cCharAt) && (i12 = i13 + (i14 = i14 + 1)) < length) {
                cCharAt = str.charAt(i12);
            }
            if (i14 >= 13) {
                return i13 - i11;
            }
            char cCharAt2 = str.charAt(i13);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new WriterException("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i13++;
        }
        return i13 - i11;
    }

    private static int b(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        if (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            while (k(cCharAt) && i11 < length) {
                i12++;
                i11++;
                if (i11 < length) {
                    cCharAt = charSequence.charAt(i11);
                }
            }
        }
        return i12;
    }

    private static int c(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = i11;
        while (i12 < length) {
            char cCharAt = charSequence.charAt(i12);
            int i13 = 0;
            while (i13 < 13 && k(cCharAt) && i12 < length) {
                i13++;
                i12++;
                if (i12 < length) {
                    cCharAt = charSequence.charAt(i12);
                }
            }
            if (i13 < 13) {
                if (i13 <= 0) {
                    if (!n(charSequence.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
            } else {
                return (i12 - i11) - i13;
            }
        }
        return i12 - i11;
    }

    private static void d(byte[] bArr, int i11, int i12, int i13, StringBuilder sb2) {
        int i14;
        if (i12 == 1 && i13 == 0) {
            sb2.append((char) 913);
        } else if (i12 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i12 >= 6) {
            char[] cArr = new char[5];
            i14 = i11;
            while ((i11 + i12) - i14 >= 6) {
                long j11 = 0;
                for (int i15 = 0; i15 < 6; i15++) {
                    j11 = (j11 << 8) + ((long) (bArr[i14 + i15] & 255));
                }
                for (int i16 = 0; i16 < 5; i16++) {
                    cArr[i16] = (char) (j11 % 900);
                    j11 /= 900;
                }
                for (int i17 = 4; i17 >= 0; i17--) {
                    sb2.append(cArr[i17]);
                }
                i14 += 6;
            }
        } else {
            i14 = i11;
        }
        while (i14 < i11 + i12) {
            sb2.append((char) (bArr[i14] & 255));
            i14++;
        }
    }

    static String e(String str, c cVar, Charset charset) throws WriterException {
        gy.c cVarA;
        StringBuilder sb2 = new StringBuilder(str.length());
        if (charset == null) {
            charset = f50139e;
        } else if (!f50139e.equals(charset) && (cVarA = gy.c.a(charset.name())) != null) {
            h(cVarA.b(), sb2);
        }
        int length = str.length();
        if (cVar == c.TEXT) {
            g(str, 0, length, sb2, 0);
        } else if (cVar == c.BYTE) {
            byte[] bytes = str.getBytes(charset);
            d(bytes, 0, bytes.length, 1, sb2);
        } else if (cVar == c.NUMERIC) {
            sb2.append((char) 902);
            f(str, 0, length, sb2);
        } else {
            int i11 = 0;
            int iG = 0;
            int i12 = 0;
            while (i11 < length) {
                int iB = b(str, i11);
                if (iB >= 13) {
                    sb2.append((char) 902);
                    f(str, i11, iB, sb2);
                    i11 += iB;
                    i12 = 2;
                    iG = 0;
                } else {
                    int iC = c(str, i11);
                    if (iC >= 5 || iB == length) {
                        if (i12 != 0) {
                            sb2.append((char) 900);
                            iG = 0;
                            i12 = 0;
                        }
                        iG = g(str, i11, iC, sb2, iG);
                        i11 += iC;
                    } else {
                        int iA = a(str, i11, charset);
                        if (iA == 0) {
                            iA = 1;
                        }
                        int i13 = iA + i11;
                        byte[] bytes2 = str.substring(i11, i13).getBytes(charset);
                        if (bytes2.length == 1 && i12 == 0) {
                            d(bytes2, 0, 1, 0, sb2);
                        } else {
                            d(bytes2, 0, bytes2.length, i12, sb2);
                            iG = 0;
                            i12 = 1;
                        }
                        i11 = i13;
                    }
                }
            }
        }
        return sb2.toString();
    }

    private static void f(String str, int i11, int i12, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i12 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i13 = 0;
        while (i13 < i12) {
            sb3.setLength(0);
            int iMin = Math.min(44, i12 - i13);
            StringBuilder sb4 = new StringBuilder("1");
            int i14 = i11 + i13;
            sb4.append(str.substring(i14, i14 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i13 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int g(java.lang.CharSequence r16, int r17, int r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: my.g.g(java.lang.CharSequence, int, int, java.lang.StringBuilder, int):int");
    }

    private static void h(int i11, StringBuilder sb2) throws WriterException {
        if (i11 >= 0 && i11 < 900) {
            sb2.append((char) 927);
            sb2.append((char) i11);
            return;
        }
        if (i11 < 810900) {
            sb2.append((char) 926);
            sb2.append((char) ((i11 / DescriptorProtos.Edition.EDITION_LEGACY_VALUE) - 1));
            sb2.append((char) (i11 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE));
        } else if (i11 < 811800) {
            sb2.append((char) 925);
            sb2.append((char) (810900 - i11));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i11);
        }
    }

    private static boolean i(char c11) {
        if (c11 != ' ') {
            return c11 >= 'a' && c11 <= 'z';
        }
        return true;
    }

    private static boolean j(char c11) {
        if (c11 != ' ') {
            return c11 >= 'A' && c11 <= 'Z';
        }
        return true;
    }

    private static boolean k(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    private static boolean l(char c11) {
        return f50137c[c11] != -1;
    }

    private static boolean m(char c11) {
        return f50138d[c11] != -1;
    }

    private static boolean n(char c11) {
        if (c11 == '\t' || c11 == '\n' || c11 == '\r') {
            return true;
        }
        return c11 >= ' ' && c11 <= '~';
    }
}
