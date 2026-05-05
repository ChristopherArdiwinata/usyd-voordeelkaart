package j1;

/* JADX INFO: compiled from: LongRational.java */
/* JADX INFO: loaded from: classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f40927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f40928b;

    k(long j11, long j12) {
        this.f40927a = j11;
        this.f40928b = j12;
    }

    long a() {
        return this.f40928b;
    }

    long b() {
        return this.f40927a;
    }

    public String toString() {
        return this.f40927a + "/" + this.f40928b;
    }

    k(double d11) {
        this((long) (d11 * 10000.0d), 10000L);
    }
}
