package ey;

import com.google.zxing.e;
import fy.c;
import gy.b;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: AztecWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f26743a = Charset.forName("ISO-8859-1");

    private static b b(String str, com.google.zxing.a aVar, int i11, int i12, Charset charset, int i13, int i14) {
        if (aVar == com.google.zxing.a.AZTEC) {
            return c(c.d(str.getBytes(charset), i13, i14), i11, i12);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + aVar);
    }

    private static b c(fy.a aVar, int i11, int i12) {
        b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int i13 = bVarA.i();
        int iE = bVarA.e();
        int iMax = Math.max(i11, i13);
        int iMax2 = Math.max(i12, iE);
        int iMin = Math.min(iMax / i13, iMax2 / iE);
        int i14 = (iMax - (i13 * iMin)) / 2;
        int i15 = (iMax2 - (iE * iMin)) / 2;
        b bVar = new b(iMax, iMax2);
        int i16 = 0;
        while (i16 < iE) {
            int i17 = 0;
            int i18 = i14;
            while (i17 < i13) {
                if (bVarA.d(i17, i16)) {
                    bVar.k(i18, i15, iMin, iMin);
                }
                i17++;
                i18 += iMin;
            }
            i16++;
            i15 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.e
    public b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) {
        Charset charsetForName = f26743a;
        int i13 = 0;
        if (map != null) {
            com.google.zxing.c cVar = com.google.zxing.c.CHARACTER_SET;
            if (map.containsKey(cVar)) {
                charsetForName = Charset.forName(map.get(cVar).toString());
            }
            com.google.zxing.c cVar2 = com.google.zxing.c.ERROR_CORRECTION;
            i = map.containsKey(cVar2) ? Integer.parseInt(map.get(cVar2).toString()) : 33;
            com.google.zxing.c cVar3 = com.google.zxing.c.AZTEC_LAYERS;
            if (map.containsKey(cVar3)) {
                i13 = Integer.parseInt(map.get(cVar3).toString());
            }
        }
        return b(str, aVar, i11, i12, charsetForName, i, i13);
    }
}
