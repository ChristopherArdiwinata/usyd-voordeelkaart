package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: UPCEWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends r {
    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.UPC_E) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        if (str.length() != 8) {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + str.length());
        }
        int i11 = s.f45666f[Integer.parseInt(str.substring(7, 8))];
        boolean[] zArr = new boolean[51];
        int iB = o.b(zArr, 0, q.f45661a, true);
        int i12 = 1;
        while (i12 <= 6) {
            int i13 = i12 + 1;
            int i14 = Integer.parseInt(str.substring(i12, i13));
            if (((i11 >> (6 - i12)) & 1) == 1) {
                i14 += 10;
            }
            iB += o.b(zArr, iB, q.f45665e[i14], false);
            i12 = i13;
        }
        o.b(zArr, iB, q.f45663c, false);
        return zArr;
    }
}
