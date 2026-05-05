package dp;

import ip.x;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: JsonNodeFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class l implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f24423b = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    private final boolean f24424a;

    public l(boolean z11) {
        this.f24424a = z11;
    }

    public a a() {
        return new a(this);
    }

    public d b(byte[] bArr) {
        return d.l(bArr);
    }

    public e c(boolean z11) {
        return z11 ? e.m() : e.l();
    }

    public o d() {
        return o.l();
    }

    public p e(double d11) {
        return h.l(d11);
    }

    public p f(float f11) {
        return i.l(f11);
    }

    public p g(int i11) {
        return j.l(i11);
    }

    public p h(long j11) {
        return n.l(j11);
    }

    public t i(BigDecimal bigDecimal) {
        return bigDecimal == null ? d() : g.m(bigDecimal);
    }

    public t j(BigInteger bigInteger) {
        return bigInteger == null ? d() : c.l(bigInteger);
    }

    public q k() {
        return new q(this);
    }

    public t l(Object obj) {
        return new r(obj);
    }

    public t m(x xVar) {
        return new r(xVar);
    }

    public s n(String str) {
        return s.l(str);
    }

    public boolean o() {
        return !this.f24424a;
    }

    protected l() {
        this(false);
    }
}
