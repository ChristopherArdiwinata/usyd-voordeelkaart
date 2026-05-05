package b1;

import android.graphics.Matrix;
import i1.p2;

/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p2 f9384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f9387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9388e;

    d(p2 p2Var, long j11, int i11, Matrix matrix, int i12) {
        if (p2Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f9384a = p2Var;
        this.f9385b = j11;
        this.f9386c = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f9387d = matrix;
        this.f9388e = i12;
    }

    @Override // b1.w0, b1.r0
    public int a() {
        return this.f9388e;
    }

    @Override // b1.w0, b1.r0
    public p2 c() {
        return this.f9384a;
    }

    @Override // b1.w0, b1.r0
    public long d() {
        return this.f9385b;
    }

    @Override // b1.w0, b1.r0
    public int e() {
        return this.f9386c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            if (this.f9384a.equals(w0Var.c()) && this.f9385b == w0Var.d() && this.f9386c == w0Var.e() && this.f9387d.equals(w0Var.g()) && this.f9388e == w0Var.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // b1.w0
    public Matrix g() {
        return this.f9387d;
    }

    public int hashCode() {
        int iHashCode = (this.f9384a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f9385b;
        return ((((((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f9386c) * 1000003) ^ this.f9387d.hashCode()) * 1000003) ^ this.f9388e;
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f9384a + ", timestamp=" + this.f9385b + ", rotationDegrees=" + this.f9386c + ", sensorToBufferTransformMatrix=" + this.f9387d + ", flashState=" + this.f9388e + "}";
    }
}
