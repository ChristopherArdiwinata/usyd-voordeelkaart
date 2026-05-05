package b1;

import android.view.Surface;
import b1.z1;

/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends z1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f9420b;

    g(int i11, Surface surface) {
        this.f9419a = i11;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f9420b = surface;
    }

    @Override // b1.z1.g
    public int a() {
        return this.f9419a;
    }

    @Override // b1.z1.g
    public Surface b() {
        return this.f9420b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z1.g) {
            z1.g gVar = (z1.g) obj;
            if (this.f9419a == gVar.a() && this.f9420b.equals(gVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9419a ^ 1000003) * 1000003) ^ this.f9420b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f9419a + ", surface=" + this.f9420b + "}";
    }
}
