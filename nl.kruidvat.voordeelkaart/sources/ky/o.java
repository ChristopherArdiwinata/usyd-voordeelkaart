package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: OneDimensionalCodeWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o implements com.google.zxing.e {
    protected static int b(boolean[] zArr, int i11, int[] iArr, boolean z11) {
        int i12 = 0;
        for (int i13 : iArr) {
            int i14 = 0;
            while (i14 < i13) {
                zArr[i11] = z11;
                i14++;
                i11++;
            }
            i12 += i13;
            z11 = !z11;
        }
        return i12;
    }

    private static gy.b e(boolean[] zArr, int i11, int i12, int i13) {
        int length = zArr.length;
        int i14 = i13 + length;
        int iMax = Math.max(i11, i14);
        int iMax2 = Math.max(1, i12);
        int i15 = iMax / i14;
        int i16 = (iMax - (length * i15)) / 2;
        gy.b bVar = new gy.b(iMax, iMax2);
        int i17 = 0;
        while (i17 < length) {
            if (zArr[i17]) {
                bVar.k(i16, 0, i15, iMax2);
            }
            i17++;
            i16 += i15;
        }
        return bVar;
    }

    @Override // com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i11 + 'x' + i12);
        }
        int iD = d();
        if (map != null) {
            com.google.zxing.c cVar = com.google.zxing.c.MARGIN;
            if (map.containsKey(cVar)) {
                iD = Integer.parseInt(map.get(cVar).toString());
            }
        }
        return e(c(str), i11, i12, iD);
    }

    public abstract boolean[] c(String str);

    public int d() {
        return 10;
    }
}
