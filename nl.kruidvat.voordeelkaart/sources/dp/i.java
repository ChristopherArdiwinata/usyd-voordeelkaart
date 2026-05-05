package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: FloatNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final float f24411a;

    public i(float f11) {
        this.f24411a = f11;
    }

    public static i l(float f11) {
        return new i(f11);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.X1(this.f24411a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof i)) {
            if (Float.compare(this.f24411a, ((i) obj).f24411a) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f24411a);
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT;
    }
}
