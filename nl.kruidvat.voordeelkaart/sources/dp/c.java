package dp;

import java.io.IOException;
import java.math.BigInteger;
import ro.a0;

/* JADX INFO: compiled from: BigIntegerNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigInteger f24393b = BigInteger.valueOf(-2147483648L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f24394c = BigInteger.valueOf(2147483647L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f24395d = BigInteger.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f24396e = BigInteger.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BigInteger f24397a;

    public c(BigInteger bigInteger) {
        this.f24397a = bigInteger;
    }

    public static c l(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.c2(this.f24397a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof c)) {
            return ((c) obj).f24397a.equals(this.f24397a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24397a.hashCode();
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_INT;
    }
}
