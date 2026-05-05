package yw;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f91225c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile e<T> f91226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f91227b = f91225c;

    private a(e<T> eVar) {
        this.f91226a = eVar;
    }

    public static <P extends e<T>, T> e<T> a(P p11) {
        d.b(p11);
        return p11 instanceof a ? p11 : new a(p11);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f91225c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t11;
        T t12 = (T) this.f91227b;
        Object obj = f91225c;
        if (t12 != obj) {
            return t12;
        }
        synchronized (this) {
            try {
                t11 = (T) this.f91227b;
                if (t11 == obj) {
                    t11 = this.f91226a.get();
                    this.f91227b = b(this.f91227b, t11);
                    this.f91226a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }
}
