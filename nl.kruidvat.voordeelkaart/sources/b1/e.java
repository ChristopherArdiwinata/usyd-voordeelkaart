package b1;

import android.graphics.Rect;
import android.util.Size;
import b1.n1;

/* JADX INFO: compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends n1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f9392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f9393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i1.e0 f9394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9396e;

    e(Size size, Rect rect, i1.e0 e0Var, int i11, boolean z11) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f9392a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f9393b = rect;
        this.f9394c = e0Var;
        this.f9395d = i11;
        this.f9396e = z11;
    }

    @Override // b1.n1.a
    public i1.e0 a() {
        return this.f9394c;
    }

    @Override // b1.n1.a
    public Rect b() {
        return this.f9393b;
    }

    @Override // b1.n1.a
    public Size c() {
        return this.f9392a;
    }

    @Override // b1.n1.a
    public boolean d() {
        return this.f9396e;
    }

    @Override // b1.n1.a
    public int e() {
        return this.f9395d;
    }

    public boolean equals(Object obj) {
        i1.e0 e0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof n1.a) {
            n1.a aVar = (n1.a) obj;
            if (this.f9392a.equals(aVar.c()) && this.f9393b.equals(aVar.b()) && ((e0Var = this.f9394c) != null ? e0Var.equals(aVar.a()) : aVar.a() == null) && this.f9395d == aVar.e() && this.f9396e == aVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f9392a.hashCode() ^ 1000003) * 1000003) ^ this.f9393b.hashCode()) * 1000003;
        i1.e0 e0Var = this.f9394c;
        return ((((iHashCode ^ (e0Var == null ? 0 : e0Var.hashCode())) * 1000003) ^ this.f9395d) * 1000003) ^ (this.f9396e ? 1231 : 1237);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f9392a + ", inputCropRect=" + this.f9393b + ", cameraInternal=" + this.f9394c + ", rotationDegrees=" + this.f9395d + ", mirroring=" + this.f9396e + "}";
    }
}
