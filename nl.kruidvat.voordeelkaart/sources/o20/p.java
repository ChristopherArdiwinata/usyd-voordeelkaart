package o20;

/* JADX INFO: compiled from: PDCIDSystemInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f55623a;

    p(g20.d dVar) {
        this.f55623a = dVar;
    }

    public String a() {
        return this.f55623a.i2(g20.i.f30909c8);
    }

    public String b() {
        return this.f55623a.i2(g20.i.f30955g9);
    }

    public int c() {
        return this.f55623a.b2(g20.i.f30989ja);
    }

    @Override // l20.c
    public g20.b d0() {
        return this.f55623a;
    }

    public String toString() {
        return b() + "-" + a() + "-" + c();
    }
}
