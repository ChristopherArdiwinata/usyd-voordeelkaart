package x10;

import java.io.IOException;

/* JADX INFO: compiled from: GlyphTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class i extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g[] f85176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c0 f85177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m f85178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f85179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f85180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f85181l;

    i(g0 g0Var) {
        super(g0Var);
        this.f85180k = 0;
        this.f85181l = null;
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        this.f85178i = g0Var.b0();
        int iI0 = g0Var.i0();
        this.f85179j = iI0;
        if (iI0 < 5000) {
            this.f85176g = new g[iI0];
        }
        this.f85177h = c0Var;
        this.f85181l = this.f85115f.a0();
        this.f85114e = true;
    }
}
