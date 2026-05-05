package d50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23097d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c0 f23098e = new c0(p0.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f23099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l30.k f23100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0 f23101c;

    /* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c0 a() {
            return c0.f23098e;
        }

        private a() {
        }
    }

    public c0(p0 reportLevelBefore, l30.k kVar, p0 reportLevelAfter) {
        kotlin.jvm.internal.s.i(reportLevelBefore, "reportLevelBefore");
        kotlin.jvm.internal.s.i(reportLevelAfter, "reportLevelAfter");
        this.f23099a = reportLevelBefore;
        this.f23100b = kVar;
        this.f23101c = reportLevelAfter;
    }

    public final p0 b() {
        return this.f23101c;
    }

    public final p0 c() {
        return this.f23099a;
    }

    public final l30.k d() {
        return this.f23100b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f23099a == c0Var.f23099a && kotlin.jvm.internal.s.e(this.f23100b, c0Var.f23100b) && this.f23101c == c0Var.f23101c;
    }

    public int hashCode() {
        int iHashCode = this.f23099a.hashCode() * 31;
        l30.k kVar = this.f23100b;
        return ((iHashCode + (kVar == null ? 0 : kVar.getVersion())) * 31) + this.f23101c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f23099a + ", sinceVersion=" + this.f23100b + ", reportLevelAfter=" + this.f23101c + ')';
    }

    public /* synthetic */ c0(p0 p0Var, l30.k kVar, p0 p0Var2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(p0Var, (i11 & 2) != 0 ? new l30.k(1, 0) : kVar, (i11 & 4) != 0 ? p0Var : p0Var2);
    }
}
