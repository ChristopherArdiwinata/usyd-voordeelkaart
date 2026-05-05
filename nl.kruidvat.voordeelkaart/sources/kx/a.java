package kx;

/* JADX INFO: compiled from: Bounds.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f45632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f45633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f45634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f45635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f45636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f45637f;

    public a(double d11, double d12, double d13, double d14) {
        this.f45632a = d11;
        this.f45633b = d13;
        this.f45634c = d12;
        this.f45635d = d14;
        this.f45636e = (d11 + d12) / 2.0d;
        this.f45637f = (d13 + d14) / 2.0d;
    }

    public boolean a(double d11, double d12) {
        return this.f45632a <= d11 && d11 <= this.f45634c && this.f45633b <= d12 && d12 <= this.f45635d;
    }

    public boolean b(a aVar) {
        return aVar.f45632a >= this.f45632a && aVar.f45634c <= this.f45634c && aVar.f45633b >= this.f45633b && aVar.f45635d <= this.f45635d;
    }

    public boolean c(b bVar) {
        return a(bVar.f45638a, bVar.f45639b);
    }

    public boolean d(double d11, double d12, double d13, double d14) {
        return d11 < this.f45634c && this.f45632a < d12 && d13 < this.f45635d && this.f45633b < d14;
    }

    public boolean e(a aVar) {
        return d(aVar.f45632a, aVar.f45634c, aVar.f45633b, aVar.f45635d);
    }
}
