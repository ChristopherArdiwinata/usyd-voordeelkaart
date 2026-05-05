package b1;

import android.graphics.Matrix;
import android.graphics.Rect;
import b1.z1;

/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends z1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f9433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Matrix f9437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9438f;

    h(Rect rect, int i11, int i12, boolean z11, Matrix matrix, boolean z12) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f9433a = rect;
        this.f9434b = i11;
        this.f9435c = i12;
        this.f9436d = z11;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f9437e = matrix;
        this.f9438f = z12;
    }

    @Override // b1.z1.h
    public Rect a() {
        return this.f9433a;
    }

    @Override // b1.z1.h
    public int b() {
        return this.f9434b;
    }

    @Override // b1.z1.h
    public Matrix c() {
        return this.f9437e;
    }

    @Override // b1.z1.h
    public int d() {
        return this.f9435c;
    }

    @Override // b1.z1.h
    public boolean e() {
        return this.f9436d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z1.h) {
            z1.h hVar = (z1.h) obj;
            if (this.f9433a.equals(hVar.a()) && this.f9434b == hVar.b() && this.f9435c == hVar.d() && this.f9436d == hVar.e() && this.f9437e.equals(hVar.c()) && this.f9438f == hVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // b1.z1.h
    public boolean f() {
        return this.f9438f;
    }

    public int hashCode() {
        return ((((((((((this.f9433a.hashCode() ^ 1000003) * 1000003) ^ this.f9434b) * 1000003) ^ this.f9435c) * 1000003) ^ (this.f9436d ? 1231 : 1237)) * 1000003) ^ this.f9437e.hashCode()) * 1000003) ^ (this.f9438f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f9433a + ", getRotationDegrees=" + this.f9434b + ", getTargetRotation=" + this.f9435c + ", hasCameraTransform=" + this.f9436d + ", getSensorToBufferTransform=" + this.f9437e + ", isMirroring=" + this.f9438f + "}";
    }
}
