package y50;

import k60.t0;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f90021a;

    public g(T t11) {
        this.f90021a = t11;
    }

    public abstract t0 a(h0 h0Var);

    public T b() {
        return this.f90021a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        T tB = b();
        g gVar = obj instanceof g ? (g) obj : null;
        return kotlin.jvm.internal.s.e(tB, gVar != null ? gVar.b() : null);
    }

    public int hashCode() {
        T tB = b();
        if (tB != null) {
            return tB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
