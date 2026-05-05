package j60;

/* JADX INFO: compiled from: SingleThreadValue.java */
/* JADX INFO: loaded from: classes5.dex */
class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f41455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f41456b = Thread.currentThread();

    l(T t11) {
        this.f41455a = t11;
    }

    public T a() {
        if (b()) {
            return this.f41455a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f41456b == Thread.currentThread();
    }
}
