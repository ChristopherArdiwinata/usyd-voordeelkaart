package zx;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f93878a = new int[0];

    static int a(int i11, int i12) {
        int i13 = i11 < 0 ? 5 : 0;
        if (i11 == 10) {
            i13 |= 1;
        }
        if (i12 < 0) {
            i13 |= 10;
        }
        if (i12 == 10) {
            i13 |= 2;
        }
        return d(i11) != d(i12) ? i13 | 16 : i13 | 32;
    }

    static void b(StringBuilder sb2, int i11) {
        if (p.c(i11)) {
            if ("\\.+*?()|[]{}^$".indexOf((char) i11) >= 0) {
                sb2.append('\\');
            }
            sb2.appendCodePoint(i11);
        }
        if (i11 == 12) {
            sb2.append("\\f");
            return;
        }
        if (i11 == 13) {
            sb2.append("\\r");
            return;
        }
        if (i11 == 34) {
            sb2.append("\\\"");
            return;
        }
        if (i11 == 92) {
            sb2.append("\\\\");
            return;
        }
        switch (i11) {
            case 8:
                sb2.append("\\b");
                break;
            case 9:
                sb2.append("\\t");
                break;
            case 10:
                sb2.append("\\n");
                break;
            default:
                String hexString = Integer.toHexString(i11);
                if (i11 >= 256) {
                    sb2.append("\\x{");
                    sb2.append(hexString);
                    sb2.append('}');
                } else {
                    sb2.append("\\x");
                    if (hexString.length() == 1) {
                        sb2.append('0');
                    }
                    sb2.append(hexString);
                }
                break;
        }
    }

    static int c(byte[] bArr, byte[] bArr2, int i11) {
        if (i11 >= bArr.length) {
            if (bArr2.length == 0) {
                return bArr.length;
            }
            return -1;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if (bArr2.length == 0) {
            return i11;
        }
        byte b11 = bArr2[0];
        int length = bArr.length - bArr2.length;
        while (i11 <= length) {
            if (bArr[i11] != b11) {
                do {
                    i11++;
                    if (i11 > length) {
                        break;
                    }
                } while (bArr[i11] != b11);
            }
            if (i11 <= length) {
                int i12 = i11 + 1;
                int length2 = (bArr2.length + i12) - 1;
                for (int i13 = 1; i12 < length2 && bArr[i12] == bArr2[i13]; i13++) {
                    i12++;
                }
                if (i12 == length2) {
                    return i11;
                }
            }
            i11++;
        }
        return -1;
    }

    static boolean d(int i11) {
        if (65 <= i11 && i11 <= 90) {
            return true;
        }
        if (97 > i11 || i11 > 122) {
            return (48 <= i11 && i11 <= 57) || i11 == 95;
        }
        return true;
    }

    static boolean e(int i11) {
        if (48 <= i11 && i11 <= 57) {
            return true;
        }
        if (65 > i11 || i11 > 90) {
            return 97 <= i11 && i11 <= 122;
        }
        return true;
    }

    static String f(int i11) {
        char c11 = (char) i11;
        return i11 == c11 ? String.valueOf(c11) : new String(Character.toChars(c11));
    }

    static int[] g(String str) {
        int length = str.length();
        int iCharCount = 0;
        int[] iArr = new int[str.codePointCount(0, length)];
        int i11 = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            iArr[i11] = iCodePointAt;
            iCharCount += Character.charCount(iCodePointAt);
            i11++;
        }
        return iArr;
    }

    static int[] h(int[] iArr, int i11, int i12) {
        int[] iArr2 = new int[i12 - i11];
        for (int i13 = i11; i13 < i12; i13++) {
            iArr2[i13 - i11] = iArr[i13];
        }
        return iArr2;
    }

    static int i(int i11) {
        if (48 <= i11 && i11 <= 57) {
            return i11 - 48;
        }
        if (97 <= i11 && i11 <= 102) {
            return i11 - 87;
        }
        if (65 > i11 || i11 > 70) {
            return -1;
        }
        return i11 - 55;
    }
}
