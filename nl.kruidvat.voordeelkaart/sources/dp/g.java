package dp;

import java.io.IOException;
import java.math.BigDecimal;
import ro.a0;

/* JADX INFO: compiled from: DecimalNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class g extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f24404b = new g(BigDecimal.ZERO);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigDecimal f24405c = BigDecimal.valueOf(-2147483648L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigDecimal f24406d = BigDecimal.valueOf(2147483647L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigDecimal f24407e = BigDecimal.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigDecimal f24408f = BigDecimal.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BigDecimal f24409a;

    public g(BigDecimal bigDecimal) {
        this.f24409a = bigDecimal;
    }

    public static g m(BigDecimal bigDecimal) {
        return new g(bigDecimal);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.b2(this.f24409a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof g) && ((g) obj).f24409a.compareTo(this.f24409a) == 0;
    }

    public int hashCode() {
        return Double.valueOf(l()).hashCode();
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_FLOAT;
    }

    public double l() {
        return this.f24409a.doubleValue();
    }
}
