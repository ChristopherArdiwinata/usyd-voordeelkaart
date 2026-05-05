package s1;

/* JADX INFO: compiled from: AutoValue_DualOutConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1.f f66904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t1.f f66905b;

    a(t1.f fVar, t1.f fVar2) {
        if (fVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f66904a = fVar;
        if (fVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f66905b = fVar2;
    }

    @Override // s1.d
    public t1.f a() {
        return this.f66904a;
    }

    @Override // s1.d
    public t1.f b() {
        return this.f66905b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f66904a.equals(dVar.a()) && this.f66905b.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f66904a.hashCode() ^ 1000003) * 1000003) ^ this.f66905b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f66904a + ", secondaryOutConfig=" + this.f66905b + "}";
    }
}
