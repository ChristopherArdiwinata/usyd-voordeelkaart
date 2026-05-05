package x10;

import java.io.IOException;

/* JADX INFO: compiled from: HorizontalMetricsTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class l extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f85225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short[] f85226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private short[] f85227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f85228j;

    l(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        int i11;
        k kVarS = g0Var.S();
        if (kVarS == null) {
            throw new IOException("Could not get hmtx table");
        }
        this.f85228j = kVarS.j();
        int iI0 = g0Var.i0();
        int i12 = this.f85228j;
        this.f85225g = new int[i12];
        this.f85226h = new short[i12];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i11 = this.f85228j;
            if (i13 >= i11) {
                break;
            }
            this.f85225g[i13] = c0Var.d0();
            this.f85226h[i13] = c0Var.A();
            i14 += 4;
            i13++;
        }
        int i15 = iI0 - i11;
        if (i15 >= 0) {
            iI0 = i15;
        }
        this.f85227i = new short[iI0];
        if (i14 < b()) {
            for (int i16 = 0; i16 < iI0; i16++) {
                if (i14 < b()) {
                    this.f85227i[i16] = c0Var.A();
                    i14 += 2;
                }
            }
        }
        this.f85114e = true;
    }

    public int j(int i11) {
        int[] iArr = this.f85225g;
        if (iArr.length == 0) {
            return 250;
        }
        return i11 < this.f85228j ? iArr[i11] : iArr[iArr.length - 1];
    }
}
