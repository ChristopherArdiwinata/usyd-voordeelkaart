package om;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes3.dex */
public class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f58288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f58289b;

    private static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void b(T t11, T t12) {
        this.f58288a = t11;
        this.f58289b = t12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n7.c)) {
            return false;
        }
        n7.c cVar = (n7.c) obj;
        return a(cVar.f51498a, this.f58288a) && a(cVar.f51499b, this.f58289b);
    }

    public int hashCode() {
        T t11 = this.f58288a;
        int iHashCode = t11 == null ? 0 : t11.hashCode();
        T t12 = this.f58289b;
        return iHashCode ^ (t12 != null ? t12.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f58288a + " " + this.f58289b + "}";
    }
}
