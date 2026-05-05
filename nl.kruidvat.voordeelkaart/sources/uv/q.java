package uv;

/* JADX INFO: compiled from: TargetChange.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.protobuf.i f76591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f76592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cv.e<pv.k> f76593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cv.e<pv.k> f76594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cv.e<pv.k> f76595e;

    public q(com.google.protobuf.i iVar, boolean z11, cv.e<pv.k> eVar, cv.e<pv.k> eVar2, cv.e<pv.k> eVar3) {
        this.f76591a = iVar;
        this.f76592b = z11;
        this.f76593c = eVar;
        this.f76594d = eVar2;
        this.f76595e = eVar3;
    }

    public cv.e<pv.k> a() {
        return this.f76593c;
    }

    public cv.e<pv.k> b() {
        return this.f76594d;
    }

    public cv.e<pv.k> c() {
        return this.f76595e;
    }

    public com.google.protobuf.i d() {
        return this.f76591a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f76592b == qVar.f76592b && this.f76591a.equals(qVar.f76591a) && this.f76593c.equals(qVar.f76593c) && this.f76594d.equals(qVar.f76594d)) {
            return this.f76595e.equals(qVar.f76595e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.f76591a.hashCode() * 31) + (this.f76592b ? 1 : 0)) * 31) + this.f76593c.hashCode()) * 31) + this.f76594d.hashCode()) * 31) + this.f76595e.hashCode();
    }
}
