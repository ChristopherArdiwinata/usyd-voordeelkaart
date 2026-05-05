package b1;

/* JADX INFO: compiled from: CompositionSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f9397d = new b().b(1.0f).c(0.0f, 0.0f).d(1.0f, 1.0f).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n7.c<Float, Float> f9399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n7.c<Float, Float> f9400c;

    /* JADX INFO: compiled from: CompositionSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f9401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n7.c<Float, Float> f9402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n7.c<Float, Float> f9403c;

        public b() {
            Float fValueOf = Float.valueOf(1.0f);
            this.f9401a = 1.0f;
            Float fValueOf2 = Float.valueOf(0.0f);
            this.f9402b = n7.c.a(fValueOf2, fValueOf2);
            this.f9403c = n7.c.a(fValueOf, fValueOf);
        }

        public e0 a() {
            return new e0(this.f9401a, this.f9402b, this.f9403c);
        }

        public b b(float f11) {
            this.f9401a = f11;
            return this;
        }

        public b c(float f11, float f12) {
            this.f9402b = n7.c.a(Float.valueOf(f11), Float.valueOf(f12));
            return this;
        }

        public b d(float f11, float f12) {
            this.f9403c = n7.c.a(Float.valueOf(f11), Float.valueOf(f12));
            return this;
        }
    }

    public float a() {
        return this.f9398a;
    }

    public n7.c<Float, Float> b() {
        return this.f9399b;
    }

    public n7.c<Float, Float> c() {
        return this.f9400c;
    }

    private e0(float f11, n7.c<Float, Float> cVar, n7.c<Float, Float> cVar2) {
        this.f9398a = f11;
        this.f9399b = cVar;
        this.f9400c = cVar2;
    }
}
