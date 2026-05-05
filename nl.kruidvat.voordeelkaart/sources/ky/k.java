package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: EAN8Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends r {
    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.EAN_8) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        if (str.length() != 8) {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + str.length());
        }
        boolean[] zArr = new boolean[67];
        int iB = o.b(zArr, 0, q.f45661a, true);
        int i11 = 0;
        while (i11 <= 3) {
            int i12 = i11 + 1;
            iB += o.b(zArr, iB, q.f45664d[Integer.parseInt(str.substring(i11, i12))], false);
            i11 = i12;
        }
        int iB2 = iB + o.b(zArr, iB, q.f45662b, false);
        int i13 = 4;
        while (i13 <= 7) {
            int i14 = i13 + 1;
            iB2 += o.b(zArr, iB2, q.f45664d[Integer.parseInt(str.substring(i13, i14))], true);
            i13 = i14;
        }
        o.b(zArr, iB2, q.f45661a, true);
        return zArr;
    }
}
