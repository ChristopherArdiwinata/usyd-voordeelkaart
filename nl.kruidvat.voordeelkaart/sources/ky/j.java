package ky;

import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: EAN13Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends r {
    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.EAN_13) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        if (str.length() != 13) {
            throw new IllegalArgumentException("Requested contents should be 13 digits long, but got " + str.length());
        }
        try {
            if (!q.a(str)) {
                throw new IllegalArgumentException("Contents do not pass checksum");
            }
            int i11 = i.f45653f[Integer.parseInt(str.substring(0, 1))];
            boolean[] zArr = new boolean[95];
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
            int iB2 = iB + o.b(zArr, iB, q.f45662b, false);
            int i15 = 7;
            while (i15 <= 12) {
                int i16 = i15 + 1;
                iB2 += o.b(zArr, iB2, q.f45664d[Integer.parseInt(str.substring(i15, i16))], true);
                i15 = i16;
            }
            o.b(zArr, iB2, q.f45661a, true);
            return zArr;
        } catch (FormatException unused) {
            throw new IllegalArgumentException("Illegal contents");
        }
    }
}
