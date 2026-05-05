package py;

import com.adyen.threeds2.R;
import com.google.zxing.WriterException;

/* JADX INFO: compiled from: MatrixUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f62069a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f62070b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f62071c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, -1, -1}, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowActionBarOverlay, -1, -1}, new int[]{6, 26, 50, 74, 98, R.styleable.AppCompatTheme_windowFixedWidthMajor, -1}, new int[]{6, 30, 54, 78, 102, R.styleable.AppCompatTheme_windowNoTitle, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 138, -1}, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 142, -1}, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowActionBarOverlay, 146, -1}, new int[]{6, 30, 54, 78, 102, R.styleable.AppCompatTheme_windowNoTitle, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 142, 170}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f62072d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(gy.a aVar, oy.a aVar2, oy.c cVar, int i11, b bVar) throws WriterException {
        c(bVar);
        d(cVar, bVar);
        l(aVar2, i11, bVar);
        s(cVar, bVar);
        f(aVar, i11, bVar);
    }

    static int b(int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iN = n(i12);
        int iN2 = i11 << (iN - 1);
        while (n(iN2) >= iN) {
            iN2 ^= i12 << (n(iN2) - iN);
        }
        return iN2;
    }

    static void c(b bVar) {
        bVar.a((byte) -1);
    }

    static void d(oy.c cVar, b bVar) throws WriterException {
        j(bVar);
        e(bVar);
        r(cVar, bVar);
        k(bVar);
    }

    private static void e(b bVar) throws WriterException {
        if (bVar.b(8, bVar.d() - 8) == 0) {
            throw new WriterException();
        }
        bVar.f(8, bVar.d() - 8, 1);
    }

    static void f(gy.a aVar, int i11, b bVar) throws WriterException {
        boolean zI;
        int iE = bVar.e() - 1;
        int iD = bVar.d() - 1;
        int i12 = 0;
        int i13 = -1;
        while (iE > 0) {
            if (iE == 6) {
                iE--;
            }
            while (iD >= 0 && iD < bVar.d()) {
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = iE - i14;
                    if (o(bVar.b(i15, iD))) {
                        if (i12 < aVar.j()) {
                            zI = aVar.i(i12);
                            i12++;
                        } else {
                            zI = false;
                        }
                        if (i11 != -1 && d.f(i11, i15, iD)) {
                            zI = !zI;
                        }
                        bVar.g(i15, iD, zI);
                    }
                }
                iD += i13;
            }
            i13 = -i13;
            iD += i13;
            iE -= 2;
        }
        if (i12 == aVar.j()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i12 + '/' + aVar.j());
    }

    private static void g(int i11, int i12, b bVar) throws WriterException {
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = i11 + i13;
            if (!o(bVar.b(i14, i12))) {
                throw new WriterException();
            }
            bVar.f(i14, i12, 0);
        }
    }

    private static void h(int i11, int i12, b bVar) {
        for (int i13 = 0; i13 < 5; i13++) {
            for (int i14 = 0; i14 < 5; i14++) {
                bVar.f(i11 + i14, i12 + i13, f62070b[i13][i14]);
            }
        }
    }

    private static void i(int i11, int i12, b bVar) {
        for (int i13 = 0; i13 < 7; i13++) {
            for (int i14 = 0; i14 < 7; i14++) {
                bVar.f(i11 + i14, i12 + i13, f62069a[i13][i14]);
            }
        }
    }

    private static void j(b bVar) throws WriterException {
        int length = f62069a[0].length;
        i(0, 0, bVar);
        i(bVar.e() - length, 0, bVar);
        i(0, bVar.e() - length, bVar);
        g(0, 7, bVar);
        g(bVar.e() - 8, 7, bVar);
        g(0, bVar.e() - 8, bVar);
        m(7, 0, bVar);
        m(bVar.d() - 8, 0, bVar);
        m(7, bVar.d() - 7, bVar);
    }

    private static void k(b bVar) {
        int i11 = 8;
        while (i11 < bVar.e() - 8) {
            int i12 = i11 + 1;
            int i13 = i12 % 2;
            if (o(bVar.b(i11, 6))) {
                bVar.f(i11, 6, i13);
            }
            if (o(bVar.b(6, i11))) {
                bVar.f(6, i11, i13);
            }
            i11 = i12;
        }
    }

    static void l(oy.a aVar, int i11, b bVar) throws WriterException {
        gy.a aVar2 = new gy.a();
        p(aVar, i11, aVar2);
        for (int i12 = 0; i12 < aVar2.j(); i12++) {
            boolean zI = aVar2.i((aVar2.j() - 1) - i12);
            int[] iArr = f62072d[i12];
            bVar.g(iArr[0], iArr[1], zI);
            if (i12 < 8) {
                bVar.g((bVar.e() - i12) - 1, 8, zI);
            } else {
                bVar.g(8, (bVar.d() - 7) + (i12 - 8), zI);
            }
        }
    }

    private static void m(int i11, int i12, b bVar) throws WriterException {
        for (int i13 = 0; i13 < 7; i13++) {
            int i14 = i12 + i13;
            if (!o(bVar.b(i11, i14))) {
                throw new WriterException();
            }
            bVar.f(i11, i14, 0);
        }
    }

    static int n(int i11) {
        return 32 - Integer.numberOfLeadingZeros(i11);
    }

    private static boolean o(int i11) {
        return i11 == -1;
    }

    static void p(oy.a aVar, int i11, gy.a aVar2) throws WriterException {
        if (!f.b(i11)) {
            throw new WriterException("Invalid mask pattern");
        }
        int iA = (aVar.a() << 3) | i11;
        aVar2.c(iA, 5);
        aVar2.c(b(iA, 1335), 10);
        gy.a aVar3 = new gy.a();
        aVar3.c(21522, 15);
        aVar2.n(aVar3);
        if (aVar2.j() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar2.j());
    }

    static void q(oy.c cVar, gy.a aVar) throws WriterException {
        aVar.c(cVar.f(), 6);
        aVar.c(b(cVar.f(), 7973), 12);
        if (aVar.j() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar.j());
    }

    private static void r(oy.c cVar, b bVar) {
        if (cVar.f() < 2) {
            return;
        }
        int[] iArr = f62071c[cVar.f() - 1];
        for (int i11 : iArr) {
            for (int i12 : iArr) {
                if (i12 != -1 && i11 != -1 && o(bVar.b(i12, i11))) {
                    h(i12 - 2, i11 - 2, bVar);
                }
            }
        }
    }

    static void s(oy.c cVar, b bVar) throws WriterException {
        if (cVar.f() < 7) {
            return;
        }
        gy.a aVar = new gy.a();
        q(cVar, aVar);
        int i11 = 17;
        for (int i12 = 0; i12 < 6; i12++) {
            for (int i13 = 0; i13 < 3; i13++) {
                boolean zI = aVar.i(i11);
                i11--;
                bVar.g(i12, (bVar.d() - 11) + i13, zI);
                bVar.g((bVar.d() - 11) + i13, i12, zI);
            }
        }
    }
}
