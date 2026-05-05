package u0;

/* JADX INFO: compiled from: ExposureStateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f74686a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0.b0 f74687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74688c;

    s3(v0.b0 b0Var, int i11) {
        this.f74687b = b0Var;
        this.f74688c = i11;
    }

    public int a() {
        int i11;
        synchronized (this.f74686a) {
            i11 = this.f74688c;
        }
        return i11;
    }

    void b(int i11) {
        synchronized (this.f74686a) {
            this.f74688c = i11;
        }
    }
}
