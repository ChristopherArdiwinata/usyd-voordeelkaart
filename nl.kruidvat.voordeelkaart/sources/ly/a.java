package ly;

import com.google.zxing.WriterException;
import com.google.zxing.c;
import com.google.zxing.e;
import gy.b;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import my.d;

/* JADX INFO: compiled from: PDF417Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {
    private static b b(my.e eVar, String str, int i11, int i12, int i13, int i14) throws WriterException {
        boolean z11;
        eVar.e(str, i11);
        byte[][] bArrB = eVar.f().b(1, 4);
        if ((i13 > i12) ^ (bArrB[0].length < bArrB.length)) {
            bArrB = d(bArrB);
            z11 = true;
        } else {
            z11 = false;
        }
        int length = i12 / bArrB[0].length;
        int length2 = i13 / bArrB.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return c(bArrB, i14);
        }
        byte[][] bArrB2 = eVar.f().b(length, length << 2);
        if (z11) {
            bArrB2 = d(bArrB2);
        }
        return c(bArrB2, i14);
    }

    private static b c(byte[][] bArr, int i11) {
        int i12 = i11 * 2;
        b bVar = new b(bArr[0].length + i12, bArr.length + i12);
        bVar.b();
        int iE = (bVar.e() - i11) - 1;
        int i13 = 0;
        while (i13 < bArr.length) {
            for (int i14 = 0; i14 < bArr[0].length; i14++) {
                if (bArr[i13][i14] == 1) {
                    bVar.j(i14 + i11, iE);
                }
            }
            i13++;
            iE--;
        }
        return bVar;
    }

    private static byte[][] d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            int length = (bArr.length - i11) - 1;
            for (int i12 = 0; i12 < bArr[0].length; i12++) {
                bArr2[i12][length] = bArr[i11][i12];
            }
        }
        return bArr2;
    }

    @Override // com.google.zxing.e
    public b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<c, ?> map) throws WriterException {
        if (aVar != com.google.zxing.a.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + aVar);
        }
        my.e eVar = new my.e();
        if (map != null) {
            c cVar = c.PDF417_COMPACT;
            if (map.containsKey(cVar)) {
                eVar.h(Boolean.valueOf(map.get(cVar).toString()).booleanValue());
            }
            c cVar2 = c.PDF417_COMPACTION;
            if (map.containsKey(cVar2)) {
                eVar.i(my.c.valueOf(map.get(cVar2).toString()));
            }
            c cVar3 = c.PDF417_DIMENSIONS;
            if (map.containsKey(cVar3)) {
                d dVar = (d) map.get(cVar3);
                eVar.j(dVar.a(), dVar.c(), dVar.b(), dVar.d());
            }
            c cVar4 = c.MARGIN;
            i = map.containsKey(cVar4) ? Integer.parseInt(map.get(cVar4).toString()) : 30;
            c cVar5 = c.ERROR_CORRECTION;
            i = map.containsKey(cVar5) ? Integer.parseInt(map.get(cVar5).toString()) : 2;
            c cVar6 = c.CHARACTER_SET;
            if (map.containsKey(cVar6)) {
                eVar.k(Charset.forName(map.get(cVar6).toString()));
            }
        }
        return b(eVar, str, i, i11, i12, i);
    }
}
