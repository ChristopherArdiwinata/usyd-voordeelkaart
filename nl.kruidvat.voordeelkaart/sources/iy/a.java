package iy;

import com.google.zxing.c;
import com.google.zxing.e;
import gy.b;
import java.util.Map;
import jy.i;
import jy.j;
import jy.k;
import jy.l;

/* JADX INFO: compiled from: DataMatrixWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {
    private static b b(py.b bVar) {
        int iE = bVar.e();
        int iD = bVar.d();
        b bVar2 = new b(iE, iD);
        bVar2.b();
        for (int i11 = 0; i11 < iE; i11++) {
            for (int i12 = 0; i12 < iD; i12++) {
                if (bVar.b(i11, i12) == 1) {
                    bVar2.j(i11, i12);
                }
            }
        }
        return bVar2;
    }

    private static b c(jy.e eVar, k kVar) {
        int iH = kVar.h();
        int iG = kVar.g();
        py.b bVar = new py.b(kVar.j(), kVar.i());
        int i11 = 0;
        for (int i12 = 0; i12 < iG; i12++) {
            if (i12 % kVar.f42878e == 0) {
                int i13 = 0;
                for (int i14 = 0; i14 < kVar.j(); i14++) {
                    bVar.g(i13, i11, i14 % 2 == 0);
                    i13++;
                }
                i11++;
            }
            int i15 = 0;
            for (int i16 = 0; i16 < iH; i16++) {
                if (i16 % kVar.f42877d == 0) {
                    bVar.g(i15, i11, true);
                    i15++;
                }
                bVar.g(i15, i11, eVar.e(i16, i12));
                int i17 = i15 + 1;
                int i18 = kVar.f42877d;
                if (i16 % i18 == i18 - 1) {
                    bVar.g(i17, i11, i12 % 2 == 0);
                    i15 += 2;
                } else {
                    i15 = i17;
                }
            }
            int i19 = i11 + 1;
            int i21 = kVar.f42878e;
            if (i12 % i21 == i21 - 1) {
                int i22 = 0;
                for (int i23 = 0; i23 < kVar.j(); i23++) {
                    bVar.g(i22, i19, true);
                    i22++;
                }
                i11 += 2;
            } else {
                i11 = i19;
            }
        }
        return b(bVar);
    }

    @Override // com.google.zxing.e
    public b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<c, ?> map) {
        com.google.zxing.b bVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + aVar);
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i11 + 'x' + i12);
        }
        l lVar = l.FORCE_NONE;
        com.google.zxing.b bVar2 = null;
        if (map != null) {
            l lVar2 = (l) map.get(c.DATA_MATRIX_SHAPE);
            if (lVar2 != null) {
                lVar = lVar2;
            }
            com.google.zxing.b bVar3 = (com.google.zxing.b) map.get(c.MIN_SIZE);
            if (bVar3 == null) {
                bVar3 = null;
            }
            bVar = (com.google.zxing.b) map.get(c.MAX_SIZE);
            if (bVar == null) {
                bVar = null;
            }
            bVar2 = bVar3;
        } else {
            bVar = null;
        }
        String strB = j.b(str, lVar, bVar2, bVar);
        k kVarL = k.l(strB.length(), lVar, bVar2, bVar, true);
        jy.e eVar = new jy.e(i.c(strB, kVarL), kVarL.h(), kVarL.g());
        eVar.h();
        return c(eVar, kVarL);
    }
}
