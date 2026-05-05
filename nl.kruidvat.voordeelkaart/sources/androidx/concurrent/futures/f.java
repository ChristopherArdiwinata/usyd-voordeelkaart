package androidx.concurrent.futures;

/* JADX INFO: compiled from: ResolvableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class f<V> extends a<V> {
    private f() {
    }

    public static <V> f<V> w() {
        return new f<>();
    }

    @Override // androidx.concurrent.futures.a
    public boolean s(V v11) {
        return super.s(v11);
    }

    @Override // androidx.concurrent.futures.a
    public boolean t(Throwable th2) {
        return super.t(th2);
    }
}
