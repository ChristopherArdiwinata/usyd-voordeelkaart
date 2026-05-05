package pv;

import pv.p;

/* JADX INFO: compiled from: AutoValue_FieldIndex_IndexState.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends p.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.a f61945b;

    c(long j11, p.a aVar) {
        this.f61944a = j11;
        if (aVar == null) {
            throw new NullPointerException("Null offset");
        }
        this.f61945b = aVar;
    }

    @Override // pv.p.b
    public p.a c() {
        return this.f61945b;
    }

    @Override // pv.p.b
    public long d() {
        return this.f61944a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p.b) {
            p.b bVar = (p.b) obj;
            if (this.f61944a == bVar.d() && this.f61945b.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f61944a;
        return ((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f61945b.hashCode();
    }

    public String toString() {
        return "IndexState{sequenceNumber=" + this.f61944a + ", offset=" + this.f61945b + "}";
    }
}
