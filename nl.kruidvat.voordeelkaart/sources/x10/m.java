package x10;

import java.io.IOException;

/* JADX INFO: compiled from: IndexToLocationTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class m extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long[] f85229g;

    m(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        j jVarI = g0Var.I();
        if (jVarI == null) {
            throw new IOException("Could not get head table");
        }
        int iI0 = g0Var.i0() + 1;
        this.f85229g = new long[iI0];
        for (int i11 = 0; i11 < iI0; i11++) {
            if (jVarI.j() == 0) {
                this.f85229g[i11] = c0Var.d0() * 2;
            } else {
                if (jVarI.j() != 1) {
                    throw new IOException("Error:TTF.loca unknown offset format.");
                }
                this.f85229g[i11] = c0Var.b0();
            }
        }
        this.f85114e = true;
    }
}
