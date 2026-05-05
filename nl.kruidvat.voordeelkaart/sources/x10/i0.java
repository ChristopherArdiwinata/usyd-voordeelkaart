package x10;

import java.io.IOException;

/* JADX INFO: compiled from: VerticalMetricsTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class i0 extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f85182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short[] f85183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private short[] f85184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f85185j;

    i0(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        h0 h0VarW0 = g0Var.W0();
        if (h0VarW0 == null) {
            throw new IOException("Could not get vhea table");
        }
        this.f85185j = h0VarW0.j();
        int iI0 = g0Var.i0();
        int i11 = this.f85185j;
        this.f85182g = new int[i11];
        this.f85183h = new short[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f85185j; i13++) {
            this.f85182g[i13] = c0Var.d0();
            this.f85183h[i13] = c0Var.A();
            i12 += 4;
        }
        if (i12 < b()) {
            int i14 = iI0 - this.f85185j;
            if (i14 >= 0) {
                iI0 = i14;
            }
            this.f85184i = new short[iI0];
            for (int i15 = 0; i15 < iI0; i15++) {
                if (i12 < b()) {
                    this.f85184i[i15] = c0Var.A();
                    i12 += 2;
                }
            }
        }
        this.f85114e = true;
    }
}
