package dt;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: ByFunctionOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
final class c<F, T> extends v<F> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ct.g<F, ? extends T> f24458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final v<T> f24459b;

    c(ct.g<F, ? extends T> gVar, v<T> vVar) {
        this.f24458a = (ct.g) ct.o.n(gVar);
        this.f24459b = (v) ct.o.n(vVar);
    }

    @Override // dt.v, java.util.Comparator
    public int compare(F f11, F f12) {
        return this.f24459b.compare(this.f24458a.apply(f11), this.f24458a.apply(f12));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f24458a.equals(cVar.f24458a) && this.f24459b.equals(cVar.f24459b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f24458a, this.f24459b);
    }

    public String toString() {
        return this.f24459b + ".onResultOf(" + this.f24458a + ")";
    }
}
