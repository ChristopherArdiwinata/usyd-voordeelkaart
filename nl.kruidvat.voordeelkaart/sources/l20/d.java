package l20;

/* JADX INFO: compiled from: PDDictionaryWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f45761a;

    public d() {
        this.f45761a = new g20.d();
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f45761a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return this.f45761a.equals(((d) obj).f45761a);
        }
        return false;
    }

    public int hashCode() {
        return this.f45761a.hashCode();
    }

    public d(g20.d dVar) {
        this.f45761a = dVar;
    }
}
