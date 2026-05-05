package ny;

import com.google.zxing.WriterException;
import com.google.zxing.c;
import com.google.zxing.e;
import gy.b;
import java.util.Map;
import py.f;

/* JADX INFO: compiled from: QRCodeWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {
    private static b b(f fVar, int i11, int i12, int i13) {
        py.b bVarA = fVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iE = bVarA.e();
        int iD = bVarA.d();
        int i14 = i13 << 1;
        int i15 = iE + i14;
        int i16 = i14 + iD;
        int iMax = Math.max(i11, i15);
        int iMax2 = Math.max(i12, i16);
        int iMin = Math.min(iMax / i15, iMax2 / i16);
        int i17 = (iMax - (iE * iMin)) / 2;
        int i18 = (iMax2 - (iD * iMin)) / 2;
        b bVar = new b(iMax, iMax2);
        int i19 = 0;
        while (i19 < iD) {
            int i21 = 0;
            int i22 = i17;
            while (i21 < iE) {
                if (bVarA.b(i21, i19) == 1) {
                    bVar.k(i22, i18, iMin, iMin);
                }
                i21++;
                i22 += iMin;
            }
            i19++;
            i18 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.e
    public b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<c, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i11 + 'x' + i12);
        }
        oy.a aVarValueOf = oy.a.L;
        int i13 = 4;
        if (map != null) {
            c cVar = c.ERROR_CORRECTION;
            if (map.containsKey(cVar)) {
                aVarValueOf = oy.a.valueOf(map.get(cVar).toString());
            }
            c cVar2 = c.MARGIN;
            if (map.containsKey(cVar2)) {
                i13 = Integer.parseInt(map.get(cVar2).toString());
            }
        }
        return b(py.c.n(str, aVarValueOf, map), i11, i12, i13);
    }
}
