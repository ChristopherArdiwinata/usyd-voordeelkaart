package wm;

/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f84344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f84345b;

    public d(float f11, float f12) {
        this.f84344a = f11;
        this.f84345b = f12;
    }

    public boolean a(float f11, float f12) {
        return this.f84344a == f11 && this.f84345b == f12;
    }

    public float b() {
        return this.f84344a;
    }

    public float c() {
        return this.f84345b;
    }

    public void d(float f11, float f12) {
        this.f84344a = f11;
        this.f84345b = f12;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
