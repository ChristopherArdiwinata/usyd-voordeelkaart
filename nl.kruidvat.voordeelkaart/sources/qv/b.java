package qv;

/* JADX INFO: compiled from: AutoValue_Overlay.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f63788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f63789b;

    b(int i11, f fVar) {
        this.f63788a = i11;
        if (fVar == null) {
            throw new NullPointerException("Null mutation");
        }
        this.f63789b = fVar;
    }

    @Override // qv.k
    public int c() {
        return this.f63788a;
    }

    @Override // qv.k
    public f d() {
        return this.f63789b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f63788a == kVar.c() && this.f63789b.equals(kVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f63788a ^ 1000003) * 1000003) ^ this.f63789b.hashCode();
    }

    public String toString() {
        return "Overlay{largestBatchId=" + this.f63788a + ", mutation=" + this.f63789b + "}";
    }
}
