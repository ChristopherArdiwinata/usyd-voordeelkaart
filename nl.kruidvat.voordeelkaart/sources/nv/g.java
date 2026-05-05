package nv;

/* JADX INFO: compiled from: DocumentViewChange.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f55277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pv.h f55278b;

    /* JADX INFO: compiled from: DocumentViewChange.java */
    public enum a {
        REMOVED,
        ADDED,
        MODIFIED,
        METADATA
    }

    private g(a aVar, pv.h hVar) {
        this.f55277a = aVar;
        this.f55278b = hVar;
    }

    public static g a(a aVar, pv.h hVar) {
        return new g(aVar, hVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f55277a.equals(gVar.f55277a) && this.f55278b.equals(gVar.f55278b);
    }

    public int hashCode() {
        return ((((1891 + this.f55277a.hashCode()) * 31) + this.f55278b.getKey().hashCode()) * 31) + this.f55278b.getData().hashCode();
    }

    public String toString() {
        return "DocumentViewChange(" + this.f55278b + "," + this.f55277a + ")";
    }
}
