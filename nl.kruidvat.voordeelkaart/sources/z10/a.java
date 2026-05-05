package z10;

import java.util.List;

/* JADX INFO: compiled from: BoundingBox.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f91330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f91331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f91332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f91333d;

    public a() {
    }

    public float a() {
        return e() - c();
    }

    public float b() {
        return this.f91330a;
    }

    public float c() {
        return this.f91331b;
    }

    public float d() {
        return this.f91332c;
    }

    public float e() {
        return this.f91333d;
    }

    public void f(float f11) {
        this.f91330a = f11;
    }

    public void g(float f11) {
        this.f91331b = f11;
    }

    public void h(float f11) {
        this.f91332c = f11;
    }

    public void i(float f11) {
        this.f91333d = f11;
    }

    public String toString() {
        return "[" + b() + "," + c() + "," + d() + "," + e() + "]";
    }

    public a(float f11, float f12, float f13, float f14) {
        this.f91330a = f11;
        this.f91331b = f12;
        this.f91332c = f13;
        this.f91333d = f14;
    }

    public a(List<Number> list) {
        this.f91330a = list.get(0).floatValue();
        this.f91331b = list.get(1).floatValue();
        this.f91332c = list.get(2).floatValue();
        this.f91333d = list.get(3).floatValue();
    }
}
