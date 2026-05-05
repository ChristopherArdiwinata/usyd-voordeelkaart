package g60;

/* JADX INFO: compiled from: IncompatibleVersionErrorData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f31459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f31460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f31461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T f31462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f31463e;

    public y(T t11, T t12, T t13, T t14, String filePath) {
        kotlin.jvm.internal.s.i(filePath, "filePath");
        this.f31459a = t11;
        this.f31460b = t12;
        this.f31461c = t13;
        this.f31462d = t14;
        this.f31463e = filePath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.s.e(this.f31459a, yVar.f31459a) && kotlin.jvm.internal.s.e(this.f31460b, yVar.f31460b) && kotlin.jvm.internal.s.e(this.f31461c, yVar.f31461c) && kotlin.jvm.internal.s.e(this.f31462d, yVar.f31462d) && kotlin.jvm.internal.s.e(this.f31463e, yVar.f31463e);
    }

    public int hashCode() {
        T t11 = this.f31459a;
        int iHashCode = (t11 == null ? 0 : t11.hashCode()) * 31;
        T t12 = this.f31460b;
        int iHashCode2 = (iHashCode + (t12 == null ? 0 : t12.hashCode())) * 31;
        T t13 = this.f31461c;
        int iHashCode3 = (iHashCode2 + (t13 == null ? 0 : t13.hashCode())) * 31;
        T t14 = this.f31462d;
        return ((iHashCode3 + (t14 != null ? t14.hashCode() : 0)) * 31) + this.f31463e.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f31459a + ", compilerVersion=" + this.f31460b + ", languageVersion=" + this.f31461c + ", expectedVersion=" + this.f31462d + ", filePath=" + this.f31463e + ')';
    }
}
