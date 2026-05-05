package qp;

import qp.g;

/* JADX INFO: compiled from: AutoValue_BackendResponse.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f63569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f63570b;

    b(g.a aVar, long j11) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f63569a = aVar;
        this.f63570b = j11;
    }

    @Override // qp.g
    public long b() {
        return this.f63570b;
    }

    @Override // qp.g
    public g.a c() {
        return this.f63569a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f63569a.equals(gVar.c()) && this.f63570b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f63569a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f63570b;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f63569a + ", nextRequestWaitMillis=" + this.f63570b + "}";
    }
}
