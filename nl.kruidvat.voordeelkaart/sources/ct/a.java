package ct;

/* JADX INFO: compiled from: Absent.java */
/* JADX INFO: loaded from: classes4.dex */
final class a<T> extends l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a<Object> f22713a = new a<>();

    private a() {
    }

    static <T> l<T> e() {
        return f22713a;
    }

    @Override // ct.l
    public T b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // ct.l
    public boolean c() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
