package ip;

/* JADX INFO: compiled from: LinkedNode.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f39949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q<T> f39950b;

    public q(T t11, q<T> qVar) {
        this.f39949a = t11;
        this.f39950b = qVar;
    }

    public void a(q<T> qVar) {
        if (this.f39950b != null) {
            throw new IllegalStateException();
        }
        this.f39950b = qVar;
    }

    public q<T> b() {
        return this.f39950b;
    }

    public T c() {
        return this.f39949a;
    }
}
