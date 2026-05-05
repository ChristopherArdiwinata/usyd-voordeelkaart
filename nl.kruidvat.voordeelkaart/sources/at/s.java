package at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9108b;

    s(int i11, long j11) {
        this.f9107a = i11;
        this.f9108b = j11;
    }

    @Override // at.t
    public final int a() {
        return this.f9107a;
    }

    @Override // at.t
    public final long b() {
        return this.f9108b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f9107a == tVar.a() && this.f9108b == tVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f9108b;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((this.f9107a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f9107a + ", eventTimestamp=" + this.f9108b + "}";
    }
}
