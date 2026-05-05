package y40;

/* JADX INFO: compiled from: Contracts.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f89835a;

    public h(Object obj) {
        this.f89835a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.s.e(this.f89835a, ((h) obj).f89835a);
    }

    public int hashCode() {
        Object obj = this.f89835a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "KmConstantValue(value=" + this.f89835a + ')';
    }
}
