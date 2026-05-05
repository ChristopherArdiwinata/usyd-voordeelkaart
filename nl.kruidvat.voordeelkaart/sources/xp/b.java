package xp;

/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f87726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pp.p f87727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pp.i f87728c;

    b(long j11, pp.p pVar, pp.i iVar) {
        this.f87726a = j11;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f87727b = pVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f87728c = iVar;
    }

    @Override // xp.k
    public pp.i b() {
        return this.f87728c;
    }

    @Override // xp.k
    public long c() {
        return this.f87726a;
    }

    @Override // xp.k
    public pp.p d() {
        return this.f87727b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f87726a == kVar.c() && this.f87727b.equals(kVar.d()) && this.f87728c.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f87726a;
        return ((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f87727b.hashCode()) * 1000003) ^ this.f87728c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f87726a + ", transportContext=" + this.f87727b + ", event=" + this.f87728c + "}";
    }
}
