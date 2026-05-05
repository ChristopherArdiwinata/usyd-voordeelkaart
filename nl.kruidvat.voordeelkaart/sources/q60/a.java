package q60;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f62531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f62532b;

    public a(T t11, T t12) {
        this.f62531a = t11;
        this.f62532b = t12;
    }

    public final T a() {
        return this.f62531a;
    }

    public final T b() {
        return this.f62532b;
    }

    public final T c() {
        return this.f62531a;
    }

    public final T d() {
        return this.f62532b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return s.e(this.f62531a, aVar.f62531a) && s.e(this.f62532b, aVar.f62532b);
    }

    public int hashCode() {
        T t11 = this.f62531a;
        int iHashCode = (t11 == null ? 0 : t11.hashCode()) * 31;
        T t12 = this.f62532b;
        return iHashCode + (t12 != null ? t12.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f62531a + ", upper=" + this.f62532b + ')';
    }
}
