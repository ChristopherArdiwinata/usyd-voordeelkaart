package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: LongNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class n extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final long f24425a;

    public n(long j11) {
        this.f24425a = j11;
    }

    public static n l(long j11) {
        return new n(j11);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.Z1(this.f24425a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof n) && ((n) obj).f24425a == this.f24425a;
    }

    public int hashCode() {
        long j11 = this.f24425a;
        return ((int) (j11 >> 32)) ^ ((int) j11);
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_INT;
    }
}
