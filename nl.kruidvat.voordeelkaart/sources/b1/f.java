package b1;

import b1.n1;

/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends n1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n1 f9407b;

    f(int i11, n1 n1Var) {
        this.f9406a = i11;
        if (n1Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f9407b = n1Var;
    }

    @Override // b1.n1.b
    public int a() {
        return this.f9406a;
    }

    @Override // b1.n1.b
    public n1 b() {
        return this.f9407b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n1.b) {
            n1.b bVar = (n1.b) obj;
            if (this.f9406a == bVar.a() && this.f9407b.equals(bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9406a ^ 1000003) * 1000003) ^ this.f9407b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f9406a + ", surfaceOutput=" + this.f9407b + "}";
    }
}
