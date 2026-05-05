package hg0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class d implements cg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f35211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f35212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f35213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f35214d;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, e eVar) {
        this.f35211a = bigInteger3;
        this.f35213c = bigInteger;
        this.f35212b = bigInteger2;
        this.f35214d = eVar;
    }

    public BigInteger a() {
        return this.f35211a;
    }

    public BigInteger b() {
        return this.f35213c;
    }

    public BigInteger c() {
        return this.f35212b;
    }

    public e d() {
        return this.f35214d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.b().equals(this.f35213c) && dVar.c().equals(this.f35212b) && dVar.a().equals(this.f35211a);
    }

    public int hashCode() {
        return (b().hashCode() ^ c().hashCode()) ^ a().hashCode();
    }
}
