package s50;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: utfEncoding.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public static final byte[] a(String[] strings) {
        s.i(strings, "strings");
        int length = 0;
        for (String str : strings) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i11 = 0;
        for (String str2 : strings) {
            int length2 = str2.length();
            int i12 = 0;
            while (i12 < length2) {
                bArr[i11] = (byte) str2.charAt(i12);
                i12++;
                i11++;
            }
        }
        return bArr;
    }
}
