package b30;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a<T> implements c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f9615c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c<T> f9616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f9617b = f9615c;

    private a(c<T> cVar) {
        this.f9616a = cVar;
    }

    public static <P extends c<T>, T> c<T> a(P p11) {
        b.b(p11);
        return p11 instanceof a ? p11 : new a(p11);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f9615c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t11;
        T t12 = (T) this.f9617b;
        Object obj = f9615c;
        if (t12 != obj) {
            return t12;
        }
        synchronized (this) {
            try {
                t11 = (T) this.f9617b;
                if (t11 == obj) {
                    t11 = this.f9616a.get();
                    this.f9617b = b(this.f9617b, t11);
                    this.f9616a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }
}
