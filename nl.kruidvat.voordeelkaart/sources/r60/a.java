package r60;

import java.util.Iterator;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a<K, V> implements Iterable<V>, a40.a {

    /* JADX INFO: renamed from: r60.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class AbstractC1015a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64726a;

        public AbstractC1015a(int i11) {
            this.f64726a = i11;
        }

        protected final T b(a<K, V> thisRef) {
            kotlin.jvm.internal.s.i(thisRef, "thisRef");
            return thisRef.b().get(this.f64726a);
        }
    }

    protected abstract c<V> b();

    protected abstract z<K, V> c();

    protected final void d(g40.d<? extends K> tClass, V value) {
        kotlin.jvm.internal.s.i(tClass, "tClass");
        kotlin.jvm.internal.s.i(value, "value");
        String strT = tClass.t();
        kotlin.jvm.internal.s.f(strT);
        f(strT, value);
    }

    protected abstract void f(String str, V v11);

    public final boolean isEmpty() {
        return b().b() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return b().iterator();
    }
}
