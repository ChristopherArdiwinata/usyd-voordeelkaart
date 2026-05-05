package m1;

/* JADX INFO: compiled from: AutoValue_ImmutableZoomState.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f48953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f48954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f48955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f48956d;

    a(float f11, float f12, float f13, float f14) {
        this.f48953a = f11;
        this.f48954b = f12;
        this.f48955c = f13;
        this.f48956d = f14;
    }

    @Override // m1.f, b1.c2
    public float a() {
        return this.f48954b;
    }

    @Override // m1.f, b1.c2
    public float b() {
        return this.f48956d;
    }

    @Override // m1.f, b1.c2
    public float c() {
        return this.f48955c;
    }

    @Override // m1.f, b1.c2
    public float d() {
        return this.f48953a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Float.floatToIntBits(this.f48953a) == Float.floatToIntBits(fVar.d()) && Float.floatToIntBits(this.f48954b) == Float.floatToIntBits(fVar.a()) && Float.floatToIntBits(this.f48955c) == Float.floatToIntBits(fVar.c()) && Float.floatToIntBits(this.f48956d) == Float.floatToIntBits(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f48953a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f48954b)) * 1000003) ^ Float.floatToIntBits(this.f48955c)) * 1000003) ^ Float.floatToIntBits(this.f48956d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f48953a + ", maxZoomRatio=" + this.f48954b + ", minZoomRatio=" + this.f48955c + ", linearZoom=" + this.f48956d + "}";
    }
}
