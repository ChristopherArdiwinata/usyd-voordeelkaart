package a30;

/* JADX INFO: compiled from: Vector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f578b;

    public e(float f11, float f12) {
        this.f577a = f11;
        this.f578b = f12;
    }

    public float a() {
        return this.f577a;
    }

    public float b() {
        return this.f578b;
    }

    public e c(float f11) {
        return new e(this.f577a * f11, this.f578b * f11);
    }

    public String toString() {
        return "(" + this.f577a + ", " + this.f578b + ")";
    }
}
