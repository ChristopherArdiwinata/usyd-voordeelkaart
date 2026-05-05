package pv;

import pv.p;

/* JADX INFO: compiled from: AutoValue_FieldIndex_IndexOffset.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends p.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f61941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f61942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f61943e;

    b(v vVar, k kVar, int i11) {
        if (vVar == null) {
            throw new NullPointerException("Null readTime");
        }
        this.f61941c = vVar;
        if (kVar == null) {
            throw new NullPointerException("Null documentKey");
        }
        this.f61942d = kVar;
        this.f61943e = i11;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p.a) {
            p.a aVar = (p.a) obj;
            if (this.f61941c.equals(aVar.j()) && this.f61942d.equals(aVar.h()) && this.f61943e == aVar.i()) {
                return true;
            }
        }
        return false;
    }

    @Override // pv.p.a
    public k h() {
        return this.f61942d;
    }

    public int hashCode() {
        return ((((this.f61941c.hashCode() ^ 1000003) * 1000003) ^ this.f61942d.hashCode()) * 1000003) ^ this.f61943e;
    }

    @Override // pv.p.a
    public int i() {
        return this.f61943e;
    }

    @Override // pv.p.a
    public v j() {
        return this.f61941c;
    }

    public String toString() {
        return "IndexOffset{readTime=" + this.f61941c + ", documentKey=" + this.f61942d + ", largestBatchId=" + this.f61943e + "}";
    }
}
