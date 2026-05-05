package op;

/* JADX INFO: compiled from: AutoValue_LogResponse.java */
/* JADX INFO: loaded from: classes4.dex */
final class l extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f58474a;

    l(long j11) {
        this.f58474a = j11;
    }

    @Override // op.v
    public long c() {
        return this.f58474a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && this.f58474a == ((v) obj).c();
    }

    public int hashCode() {
        long j11 = this.f58474a;
        return ((int) (j11 ^ (j11 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f58474a + "}";
    }
}
