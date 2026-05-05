package ar;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e0 extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9016c;

    /* synthetic */ e0(String str, boolean z11, int i11, d0 d0Var) {
        this.f9014a = str;
        this.f9015b = z11;
        this.f9016c = i11;
    }

    @Override // ar.i0
    public final int a() {
        return this.f9016c;
    }

    @Override // ar.i0
    public final String b() {
        return this.f9014a;
    }

    @Override // ar.i0
    public final boolean c() {
        return this.f9015b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            if (this.f9014a.equals(i0Var.b()) && this.f9015b == i0Var.c() && this.f9016c == i0Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f9014a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f9015b ? 1237 : 1231)) * 1000003) ^ this.f9016c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f9014a + ", enableFirelog=" + this.f9015b + ", firelogEventType=" + this.f9016c + "}";
    }
}
