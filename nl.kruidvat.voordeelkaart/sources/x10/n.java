package x10;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Comparator;

/* JADX INFO: compiled from: KerningSubtable.java */
/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f85230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f85231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f85232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f85233d;

    /* JADX INFO: compiled from: KerningSubtable.java */
    private static class b implements Comparator<int[]>, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f85234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int[][] f85235b;

        private b() {
        }

        @Override // x10.n.c
        public void a(c0 c0Var) throws IOException {
            int iD0 = c0Var.d0();
            this.f85234a = c0Var.d0() / 6;
            c0Var.d0();
            c0Var.d0();
            this.f85235b = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iD0, 3);
            for (int i11 = 0; i11 < iD0; i11++) {
                int iD02 = c0Var.d0();
                int iD03 = c0Var.d0();
                short sA = c0Var.A();
                int[] iArr = this.f85235b[i11];
                iArr[0] = iD02;
                iArr[1] = iD03;
                iArr[2] = sA;
            }
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            int i11 = iArr[0];
            int i12 = iArr2[0];
            if (i11 < i12) {
                return -1;
            }
            if (i11 > i12) {
                return 1;
            }
            int i13 = iArr[1];
            int i14 = iArr2[1];
            if (i13 < i14) {
                return -1;
            }
            return i13 > i14 ? 1 : 0;
        }
    }

    /* JADX INFO: compiled from: KerningSubtable.java */
    private interface c {
        void a(c0 c0Var) throws IOException;
    }

    n() {
    }

    private static int a(int i11, int i12, int i13) {
        return (i11 & i12) >> i13;
    }

    private static boolean b(int i11, int i12, int i13) {
        return a(i11, i12, i13) != 0;
    }

    private void d(c0 c0Var) throws IOException {
        int iD0 = c0Var.d0();
        if (iD0 != 0) {
            Log.i("PdfBox-Android", "Unsupported kerning sub-table version: " + iD0);
            return;
        }
        int iD02 = c0Var.d0();
        if (iD02 < 6) {
            throw new IOException("Kerning sub-table too short, got " + iD02 + " bytes, expect 6 or more.");
        }
        int iD03 = c0Var.d0();
        if (b(iD03, 1, 0)) {
            this.f85230a = true;
        }
        if (b(iD03, 2, 1)) {
            this.f85231b = true;
        }
        if (b(iD03, 4, 2)) {
            this.f85232c = true;
        }
        int iA = a(iD03, 65280, 8);
        if (iA == 0) {
            e(c0Var);
            return;
        }
        if (iA == 2) {
            f(c0Var);
            return;
        }
        Log.d("PdfBox-Android", "Skipped kerning subtable due to an unsupported kerning subtable version: " + iA);
    }

    private void e(c0 c0Var) throws IOException {
        b bVar = new b();
        this.f85233d = bVar;
        bVar.a(c0Var);
    }

    private void f(c0 c0Var) {
        Log.i("PdfBox-Android", "Kerning subtable format 2 not yet supported.");
    }

    private void g(c0 c0Var) {
        Log.i("PdfBox-Android", "Kerning subtable format 1 not yet supported.");
    }

    void c(c0 c0Var, int i11) throws IOException {
        if (i11 == 0) {
            d(c0Var);
        } else {
            if (i11 != 1) {
                throw new IllegalStateException();
            }
            g(c0Var);
        }
    }
}
