package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e5 extends za implements kc {
    private e5() {
        throw null;
    }

    public final e5 B() {
        o();
        ((f5) this.f15783b).Y();
        return this;
    }

    public final List C() {
        return Collections.unmodifiableList(((f5) this.f15783b).O());
    }

    public final String D() {
        return ((f5) this.f15783b).P();
    }

    public final int v() {
        return ((f5) this.f15783b).J();
    }

    public final d5 w(int i11) {
        return ((f5) this.f15783b).K(i11);
    }

    public final e5 x(int i11, c5 c5Var) {
        o();
        ((f5) this.f15783b).W(i11, (d5) c5Var.s());
        return this;
    }

    public final List y() {
        return Collections.unmodifiableList(((f5) this.f15783b).L());
    }

    public final e5 z() {
        o();
        ((f5) this.f15783b).X();
        return this;
    }

    /* synthetic */ e5(byte[] bArr) {
        super(f5.zzu);
    }
}
