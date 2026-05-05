package pv;

import pv.p;

/* JADX INFO: compiled from: AutoValue_FieldIndex_Segment.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends p.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f61946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.c.a f61947b;

    d(q qVar, p.c.a aVar) {
        if (qVar == null) {
            throw new NullPointerException("Null fieldPath");
        }
        this.f61946a = qVar;
        if (aVar == null) {
            throw new NullPointerException("Null kind");
        }
        this.f61947b = aVar;
    }

    @Override // pv.p.c
    public q c() {
        return this.f61946a;
    }

    @Override // pv.p.c
    public p.c.a d() {
        return this.f61947b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p.c) {
            p.c cVar = (p.c) obj;
            if (this.f61946a.equals(cVar.c()) && this.f61947b.equals(cVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f61946a.hashCode() ^ 1000003) * 1000003) ^ this.f61947b.hashCode();
    }

    public String toString() {
        return "Segment{fieldPath=" + this.f61946a + ", kind=" + this.f61947b + "}";
    }
}
