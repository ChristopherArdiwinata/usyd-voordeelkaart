package n7;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: classes.dex */
public class c<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f51498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f51499b;

    public c(F f11, S s11) {
        this.f51498a = f11;
        this.f51499b = s11;
    }

    public static <A, B> c<A, B> a(A a11, B b11) {
        return new c<>(a11, b11);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f51498a, this.f51498a) && b.a(cVar.f51499b, this.f51499b);
    }

    public int hashCode() {
        F f11 = this.f51498a;
        int iHashCode = f11 == null ? 0 : f11.hashCode();
        S s11 = this.f51499b;
        return iHashCode ^ (s11 != null ? s11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f51498a + " " + this.f51499b + "}";
    }
}
