package x10;

import java.io.IOException;
import t10.k;

/* JADX INFO: compiled from: CFFTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t10.h f85094g;

    /* JADX INFO: compiled from: CFFTable.java */
    private static class a implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g0 f85095a;

        a(g0 g0Var) {
            this.f85095a = g0Var;
        }
    }

    b(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        this.f85094g = new t10.k().e(c0Var.g((int) b()), new a(this.f85115f)).get(0);
        this.f85114e = true;
    }

    public t10.h j() {
        return this.f85094g;
    }
}
