package ct;

import java.io.Serializable;

/* JADX INFO: compiled from: Optional.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l<T> implements Serializable {
    l() {
    }

    public static <T> l<T> a() {
        return a.e();
    }

    public static <T> l<T> d(T t11) {
        return new p(o.n(t11));
    }

    public abstract T b();

    public abstract boolean c();
}
