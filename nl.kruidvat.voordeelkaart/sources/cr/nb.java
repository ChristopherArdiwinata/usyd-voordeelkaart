package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class nb extends rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22279c;

    /* synthetic */ nb(String str, boolean z11, int i11, lb lbVar) {
        this.f22277a = str;
        this.f22278b = z11;
        this.f22279c = i11;
    }

    @Override // cr.rb
    public final int a() {
        return this.f22279c;
    }

    @Override // cr.rb
    public final String b() {
        return this.f22277a;
    }

    @Override // cr.rb
    public final boolean c() {
        return this.f22278b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rb) {
            rb rbVar = (rb) obj;
            if (this.f22277a.equals(rbVar.b()) && this.f22278b == rbVar.c() && this.f22279c == rbVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f22277a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f22278b ? 1237 : 1231)) * 1000003) ^ this.f22279c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f22277a + ", enableFirelog=" + this.f22278b + ", firelogEventType=" + this.f22279c + "}";
    }
}
