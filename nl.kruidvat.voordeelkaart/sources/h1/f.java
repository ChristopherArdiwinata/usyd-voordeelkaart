package h1;

import android.util.Size;

/* JADX INFO: compiled from: AutoValue_PostviewSettings.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f33458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33459b;

    f(Size size, int i11) {
        if (size == null) {
            throw new NullPointerException("Null resolution");
        }
        this.f33458a = size;
        this.f33459b = i11;
    }

    @Override // h1.k0
    public int b() {
        return this.f33459b;
    }

    @Override // h1.k0
    public Size c() {
        return this.f33458a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (this.f33458a.equals(k0Var.c()) && this.f33459b == k0Var.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33458a.hashCode() ^ 1000003) * 1000003) ^ this.f33459b;
    }

    public String toString() {
        return "PostviewSettings{resolution=" + this.f33458a + ", inputFormat=" + this.f33459b + "}";
    }
}
