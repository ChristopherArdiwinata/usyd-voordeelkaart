package mu;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: classes4.dex */
public class t<T> implements yv.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f50089c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f50090a = f50089c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile yv.b<T> f50091b;

    public t(yv.b<T> bVar) {
        this.f50091b = bVar;
    }

    @Override // yv.b
    public T get() {
        T t11;
        T t12 = (T) this.f50090a;
        Object obj = f50089c;
        if (t12 != obj) {
            return t12;
        }
        synchronized (this) {
            try {
                t11 = (T) this.f50090a;
                if (t11 == obj) {
                    t11 = this.f50091b.get();
                    this.f50090a = t11;
                    this.f50091b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }
}
