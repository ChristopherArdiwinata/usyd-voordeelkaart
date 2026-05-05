package qv;

/* JADX INFO: compiled from: FieldTransform.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.q f63792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f63793b;

    public e(pv.q qVar, p pVar) {
        this.f63792a = qVar;
        this.f63793b = pVar;
    }

    public pv.q a() {
        return this.f63792a;
    }

    public p b() {
        return this.f63793b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f63792a.equals(eVar.f63792a)) {
            return this.f63793b.equals(eVar.f63793b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f63792a.hashCode() * 31) + this.f63793b.hashCode();
    }
}
