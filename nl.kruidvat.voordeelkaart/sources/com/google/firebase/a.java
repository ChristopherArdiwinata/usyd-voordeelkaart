package com.google.firebase;

/* JADX INFO: compiled from: AutoValue_StartupTime.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18949c;

    a(long j11, long j12, long j13) {
        this.f18947a = j11;
        this.f18948b = j12;
        this.f18949c = j13;
    }

    @Override // com.google.firebase.n
    public long b() {
        return this.f18948b;
    }

    @Override // com.google.firebase.n
    public long c() {
        return this.f18947a;
    }

    @Override // com.google.firebase.n
    public long d() {
        return this.f18949c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f18947a == nVar.c() && this.f18948b == nVar.b() && this.f18949c == nVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f18947a;
        long j12 = this.f18948b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f18949c;
        return i11 ^ ((int) ((j13 >>> 32) ^ j13));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f18947a + ", elapsedRealtime=" + this.f18948b + ", uptimeMillis=" + this.f18949c + "}";
    }
}
