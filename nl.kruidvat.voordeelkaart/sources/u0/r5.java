package u0;

/* JADX INFO: compiled from: ZoomStateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class r5 implements b1.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f74674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f74675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f74676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f74677d;

    r5(float f11, float f12) {
        this.f74675b = f11;
        this.f74676c = f12;
    }

    @Override // b1.c2
    public float a() {
        return this.f74675b;
    }

    @Override // b1.c2
    public float b() {
        return this.f74677d;
    }

    @Override // b1.c2
    public float c() {
        return this.f74676c;
    }

    @Override // b1.c2
    public float d() {
        return this.f74674a;
    }

    void e(float f11) throws IllegalArgumentException {
        float f12 = this.f74675b;
        if (f11 <= f12) {
            float f13 = this.f74676c;
            if (f11 >= f13) {
                this.f74674a = f11;
                this.f74677d = i1.d.t(f11, f13, f12);
                return;
            }
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f11 + " is not within valid range [" + this.f74676c + " , " + this.f74675b + "]");
    }
}
