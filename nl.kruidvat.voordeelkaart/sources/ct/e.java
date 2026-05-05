package ct;

import java.io.Serializable;

/* JADX INFO: compiled from: Equivalence.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<T> {

    /* JADX INFO: compiled from: Equivalence.java */
    static final class a extends e<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f22725a = new a();

        a() {
        }

        @Override // ct.e
        protected boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // ct.e
        protected int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    static final class b extends e<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f22726a = new b();

        b() {
        }

        @Override // ct.e
        protected boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // ct.e
        protected int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected e() {
    }

    public static e<Object> c() {
        return a.f22725a;
    }

    public static e<Object> f() {
        return b.f22726a;
    }

    protected abstract boolean a(T t11, T t12);

    protected abstract int b(T t11);

    public final boolean d(T t11, T t12) {
        if (t11 == t12) {
            return true;
        }
        if (t11 == null || t12 == null) {
            return false;
        }
        return a(t11, t12);
    }

    public final int e(T t11) {
        if (t11 == null) {
            return 0;
        }
        return b(t11);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
