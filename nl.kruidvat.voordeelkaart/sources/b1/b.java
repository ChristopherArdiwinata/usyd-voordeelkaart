package b1;

import b1.t;

/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.b f9347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.a f9348b;

    b(t.b bVar, t.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f9347a = bVar;
        this.f9348b = aVar;
    }

    @Override // b1.t
    public t.a c() {
        return this.f9348b;
    }

    @Override // b1.t
    public t.b d() {
        return this.f9347a;
    }

    public boolean equals(Object obj) {
        t.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f9347a.equals(tVar.d()) && ((aVar = this.f9348b) != null ? aVar.equals(tVar.c()) : tVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f9347a.hashCode() ^ 1000003) * 1000003;
        t.a aVar = this.f9348b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f9347a + ", error=" + this.f9348b + "}";
    }
}
