package lo;

import java.util.Arrays;

/* JADX INFO: compiled from: AbstractNumberParser.java */
/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f48714a;

    static {
        byte[] bArr = new byte[256];
        f48714a = bArr;
        Arrays.fill(bArr, (byte) -1);
        for (char c11 = '0'; c11 <= '9'; c11 = (char) (c11 + 1)) {
            f48714a[c11] = (byte) (c11 - '0');
        }
        for (char c12 = 'A'; c12 <= 'F'; c12 = (char) (c12 + 1)) {
            f48714a[c12] = (byte) (c12 - '7');
        }
        for (char c13 = 'a'; c13 <= 'f'; c13 = (char) (c13 + 1)) {
            f48714a[c13] = (byte) (c13 - 'W');
        }
        for (char c14 = '.'; c14 <= '.'; c14 = (char) (c14 + 1)) {
            f48714a[c14] = -4;
        }
    }

    e() {
    }

    protected static char a(CharSequence charSequence, int i11, int i12) {
        if (i11 < i12) {
            return charSequence.charAt(i11);
        }
        return (char) 0;
    }

    protected static int b(char c11) {
        if (c11 < 128) {
            return f48714a[c11];
        }
        return -1;
    }
}
