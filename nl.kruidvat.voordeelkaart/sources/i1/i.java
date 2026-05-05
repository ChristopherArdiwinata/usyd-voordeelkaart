package i1;

/* JADX INFO: compiled from: AutoValue_OutputSurfaceConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1 f35875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x1 f35876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x1 f35877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x1 f35878d;

    i(x1 x1Var, x1 x1Var2, x1 x1Var3, x1 x1Var4) {
        if (x1Var == null) {
            throw new NullPointerException("Null previewOutputSurface");
        }
        this.f35875a = x1Var;
        if (x1Var2 == null) {
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        this.f35876b = x1Var2;
        this.f35877c = x1Var3;
        this.f35878d = x1Var4;
    }

    @Override // i1.y1
    public x1 b() {
        return this.f35877c;
    }

    @Override // i1.y1
    public x1 c() {
        return this.f35876b;
    }

    @Override // i1.y1
    public x1 d() {
        return this.f35878d;
    }

    @Override // i1.y1
    public x1 e() {
        return this.f35875a;
    }

    public boolean equals(Object obj) {
        x1 x1Var;
        x1 x1Var2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof y1) {
            y1 y1Var = (y1) obj;
            if (this.f35875a.equals(y1Var.e()) && this.f35876b.equals(y1Var.c()) && ((x1Var = this.f35877c) != null ? x1Var.equals(y1Var.b()) : y1Var.b() == null) && ((x1Var2 = this.f35878d) != null ? x1Var2.equals(y1Var.d()) : y1Var.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f35875a.hashCode() ^ 1000003) * 1000003) ^ this.f35876b.hashCode()) * 1000003;
        x1 x1Var = this.f35877c;
        int iHashCode2 = (iHashCode ^ (x1Var == null ? 0 : x1Var.hashCode())) * 1000003;
        x1 x1Var2 = this.f35878d;
        return iHashCode2 ^ (x1Var2 != null ? x1Var2.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f35875a + ", imageCaptureOutputSurface=" + this.f35876b + ", imageAnalysisOutputSurface=" + this.f35877c + ", postviewOutputSurface=" + this.f35878d + "}";
    }
}
