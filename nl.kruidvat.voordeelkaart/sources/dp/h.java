package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: DoubleNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final double f24410a;

    public h(double d11) {
        this.f24410a = d11;
    }

    public static h l(double d11) {
        return new h(d11);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.W1(this.f24410a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            if (Double.compare(this.f24410a, ((h) obj).f24410a) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f24410a);
        return ((int) (jDoubleToLongBits >> 32)) ^ ((int) jDoubleToLongBits);
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT;
    }
}
