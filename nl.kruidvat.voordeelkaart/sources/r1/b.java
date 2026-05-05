package r1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: classes.dex */
final class b<T> extends b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f64276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j1.f f64277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f64278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f64279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f64280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f64281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f64282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i1.v f64283h;

    b(T t11, j1.f fVar, int i11, Size size, Rect rect, int i12, Matrix matrix, i1.v vVar) {
        if (t11 == null) {
            throw new NullPointerException("Null data");
        }
        this.f64276a = t11;
        this.f64277b = fVar;
        this.f64278c = i11;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f64279d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f64280e = rect;
        this.f64281f = i12;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f64282g = matrix;
        if (vVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f64283h = vVar;
    }

    @Override // r1.b0
    public i1.v a() {
        return this.f64283h;
    }

    @Override // r1.b0
    public Rect b() {
        return this.f64280e;
    }

    @Override // r1.b0
    public T c() {
        return this.f64276a;
    }

    @Override // r1.b0
    public j1.f d() {
        return this.f64277b;
    }

    @Override // r1.b0
    public int e() {
        return this.f64278c;
    }

    public boolean equals(Object obj) {
        j1.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f64276a.equals(b0Var.c()) && ((fVar = this.f64277b) != null ? fVar.equals(b0Var.d()) : b0Var.d() == null) && this.f64278c == b0Var.e() && this.f64279d.equals(b0Var.h()) && this.f64280e.equals(b0Var.b()) && this.f64281f == b0Var.f() && this.f64282g.equals(b0Var.g()) && this.f64283h.equals(b0Var.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // r1.b0
    public int f() {
        return this.f64281f;
    }

    @Override // r1.b0
    public Matrix g() {
        return this.f64282g;
    }

    @Override // r1.b0
    public Size h() {
        return this.f64279d;
    }

    public int hashCode() {
        int iHashCode = (this.f64276a.hashCode() ^ 1000003) * 1000003;
        j1.f fVar = this.f64277b;
        return ((((((((((((iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003) ^ this.f64278c) * 1000003) ^ this.f64279d.hashCode()) * 1000003) ^ this.f64280e.hashCode()) * 1000003) ^ this.f64281f) * 1000003) ^ this.f64282g.hashCode()) * 1000003) ^ this.f64283h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f64276a + ", exif=" + this.f64277b + ", format=" + this.f64278c + ", size=" + this.f64279d + ", cropRect=" + this.f64280e + ", rotationDegrees=" + this.f64281f + ", sensorToBufferTransform=" + this.f64282g + ", cameraCaptureResult=" + this.f64283h + "}";
    }
}
