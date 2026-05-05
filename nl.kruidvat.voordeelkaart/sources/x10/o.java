package x10;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: KerningTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class o extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n[] f85236g;

    o(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        int iB0;
        int iD0 = c0Var.d0();
        if (iD0 != 0) {
            iD0 = (iD0 << 16) | c0Var.d0();
        }
        if (iD0 == 0) {
            iB0 = c0Var.d0();
        } else if (iD0 == 1) {
            iB0 = (int) c0Var.b0();
        } else {
            Log.d("PdfBox-Android", "Skipped kerning table due to an unsupported kerning table version: " + iD0);
            iB0 = 0;
        }
        if (iB0 > 0) {
            this.f85236g = new n[iB0];
            for (int i11 = 0; i11 < iB0; i11++) {
                n nVar = new n();
                nVar.c(c0Var, iD0);
                this.f85236g[i11] = nVar;
            }
        }
        this.f85114e = true;
    }
}
