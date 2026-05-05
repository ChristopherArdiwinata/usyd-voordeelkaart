package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u6 extends za implements kc {
    private u6() {
        throw null;
    }

    public final u6 B(Iterable iterable) {
        o();
        ((x6) this.f15783b).P(iterable);
        return this;
    }

    public final u6 C() {
        o();
        ((x6) this.f15783b).Q();
        return this;
    }

    public final String D() {
        return ((x6) this.f15783b).I();
    }

    public final u6 E(String str) {
        o();
        ((x6) this.f15783b).R(str);
        return this;
    }

    public final u6 F(String str) {
        o();
        ((x6) this.f15783b).S(str);
        return this;
    }

    public final List v() {
        return Collections.unmodifiableList(((x6) this.f15783b).E());
    }

    public final int w() {
        return ((x6) this.f15783b).F();
    }

    public final z6 x(int i11) {
        return ((x6) this.f15783b).G(i11);
    }

    public final u6 y(int i11, y6 y6Var) {
        o();
        ((x6) this.f15783b).N(i11, (z6) y6Var.s());
        return this;
    }

    public final u6 z(y6 y6Var) {
        o();
        ((x6) this.f15783b).O((z6) y6Var.s());
        return this;
    }

    /* synthetic */ u6(byte[] bArr) {
        super(x6.zzh);
    }
}
