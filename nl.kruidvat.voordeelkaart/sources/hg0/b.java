package hg0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class b implements cg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f35202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f35203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f35204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f35205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f35208g;

    public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i11, int i12, BigInteger bigInteger4, c cVar) {
        if (i12 != 0) {
            if (i12 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i12 < i11) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i11 > bigInteger.bitLength() && !ti0.h.c("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f35202a = bigInteger2;
        this.f35203b = bigInteger;
        this.f35204c = bigInteger3;
        this.f35206e = i11;
        this.f35207f = i12;
        this.f35205d = bigInteger4;
        this.f35208g = cVar;
    }

    public BigInteger a() {
        return this.f35202a;
    }

    public BigInteger b() {
        return this.f35203b;
    }

    public BigInteger c() {
        return this.f35204c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (c() != null) {
            if (!c().equals(bVar.c())) {
                return false;
            }
        } else if (bVar.c() != null) {
            return false;
        }
        return bVar.b().equals(this.f35203b) && bVar.a().equals(this.f35202a);
    }

    public int hashCode() {
        return (b().hashCode() ^ a().hashCode()) ^ (c() != null ? c().hashCode() : 0);
    }
}
