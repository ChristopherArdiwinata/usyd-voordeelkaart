package h1;

import h1.b0;

/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1.b0<androidx.camera.core.o> f33444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33445b;

    d(r1.b0<androidx.camera.core.o> b0Var, int i11) {
        if (b0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f33444a = b0Var;
        this.f33445b = i11;
    }

    @Override // h1.b0.a
    int a() {
        return this.f33445b;
    }

    @Override // h1.b0.a
    r1.b0<androidx.camera.core.o> b() {
        return this.f33444a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0.a) {
            b0.a aVar = (b0.a) obj;
            if (this.f33444a.equals(aVar.b()) && this.f33445b == aVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33444a.hashCode() ^ 1000003) * 1000003) ^ this.f33445b;
    }

    public String toString() {
        return "In{packet=" + this.f33444a + ", jpegQuality=" + this.f33445b + "}";
    }
}
